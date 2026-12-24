package net.mcreator.curseores.crafting;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSyntaxException;

import net.minecraft.core.NonNullList;
import net.minecraft.core.RegistryAccess;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.util.GsonHelper;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.item.crafting.ShapedRecipe;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.Fluids;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.registries.ForgeRegistries;

import javax.annotation.Nullable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Data-driven recipe for the Cursed Table / Engineering Worktable.
 *
 * JSON:
 * {
 *   "type": "curseores:fluid_crafting",
 *   "station": "cursed_table" | "engineering_worktable" | "any",       (optional, default any)
 *   "pattern": ["ABA", " C "], "key": { "A": {"item": "..."} },         (shaped)   -- OR --
 *   "ingredients": [ {"item": "..."}, {"tag": "..."} ],                 (shapeless)
 *   "extras": { "0": {"item": "..."}, "2": {"tag": "..."} },            (side slots)
 *   "fluid": { "fluid": "modid:name" | "tag": "modid:tag", "amount": 1000 },  (optional, mB)
 *   "result": { "item": "...", "count": 1 }
 * }
 *
 * Every ingredient (in pattern keys, ingredients list and extras) may also have:
 *   "consume": false   -> the item is NOT used up after crafting (e.g. fixed items)
 *   "damage": N        -> the item loses N durability instead of being used up
 *                         (if it has no durability it is used up like normal)
 * Default: consume = true, damage = 0.
 */
public class FluidCraftingRecipe implements Recipe<FluidCraftingInput> {

    /** Required fluid: either one fluid id or a fluid tag, plus an amount in mB. */
    public record FluidRequirement(@Nullable ResourceLocation fluidId, @Nullable ResourceLocation tagId, int amount) {
        public boolean test(FluidStack stack) {
            if (stack.isEmpty() || stack.getAmount() < amount)
                return false;
            if (tagId != null)
                return stack.getFluid().is(TagKey.create(Registries.FLUID, tagId));
            if (fluidId != null) {
                Fluid wanted = ForgeRegistries.FLUIDS.getValue(fluidId);
                return wanted != null && wanted != Fluids.EMPTY && wanted.isSame(stack.getFluid());
            }
            return false;
        }
    }

    /** What happens to the item in one ingredient slot after crafting. */
    public record SlotRule(boolean consume, int damage) {
        public static final SlotRule CONSUME = new SlotRule(true, 0);

        /** true = the item loses durability and stays in the slot. */
        public boolean isDurability() {
            return damage > 0;
        }
    }

    private final ResourceLocation id;
    private final FluidStation station;
    private final boolean shapeless;
    private final int width;
    private final int height;
    private final NonNullList<Ingredient> grid;
    private final List<SlotRule> gridRules;
    private final NonNullList<Ingredient> extras;
    private final List<SlotRule> extraRules;
    @Nullable
    private final FluidRequirement fluid;
    private final ItemStack result;

    public FluidCraftingRecipe(ResourceLocation id, FluidStation station, boolean shapeless, int width, int height,
            NonNullList<Ingredient> grid, List<SlotRule> gridRules,
            NonNullList<Ingredient> extras, List<SlotRule> extraRules,
            @Nullable FluidRequirement fluid, ItemStack result) {
        this.id = id;
        this.station = station;
        this.shapeless = shapeless;
        this.width = width;
        this.height = height;
        this.grid = grid;
        this.gridRules = gridRules;
        this.extras = extras;
        this.extraRules = extraRules;
        this.fluid = fluid;
        this.result = result;
    }

    // ------------------------------------------------------------------ matching

    @Override
    public boolean matches(FluidCraftingInput input, Level level) {
        return placement(input) != null;
    }

    /**
     * Checks the whole recipe against the input.
     * @return for each of the 9 grid cells the index of the recipe ingredient it satisfies
     *         (-1 = the cell is not part of the recipe), or null if the recipe does not match.
     */
    @Nullable
    public int[] placement(FluidCraftingInput input) {
        if (!station.accepts(input.getStation()))
            return null;
        if (fluid != null && !fluid.test(input.getFluid()))
            return null;
        for (int i = 0; i < FluidCraftingInput.MAX_EXTRAS; i++)
            if (!extras.get(i).test(input.getExtraItem(i)))
                return null;
        return shapeless ? placeShapeless(input) : placeShaped(input);
    }

    @Nullable
    private int[] placeShaped(FluidCraftingInput input) {
        for (int ox = 0; ox <= 3 - width; ox++) {
            for (int oy = 0; oy <= 3 - height; oy++) {
                int[] p = placeShapedAt(input, ox, oy, false);
                if (p != null)
                    return p;
                p = placeShapedAt(input, ox, oy, true);
                if (p != null)
                    return p;
            }
        }
        return null;
    }

    @Nullable
    private int[] placeShapedAt(FluidCraftingInput input, int offX, int offY, boolean mirror) {
        int[] placement = new int[FluidCraftingInput.GRID_SIZE];
        for (int cx = 0; cx < 3; cx++) {
            for (int cy = 0; cy < 3; cy++) {
                int cell = cx + cy * 3;
                int px = cx - offX;
                int py = cy - offY;
                int local = -1;
                Ingredient wanted = Ingredient.EMPTY;
                if (px >= 0 && py >= 0 && px < width && py < height) {
                    local = mirror ? (width - px - 1 + py * width) : (px + py * width);
                    wanted = grid.get(local);
                }
                if (!wanted.test(input.getGridItem(cell)))
                    return null;
                placement[cell] = local;
            }
        }
        return placement;
    }

    @Nullable
    private int[] placeShapeless(FluidCraftingInput input) {
        int[] placement = new int[FluidCraftingInput.GRID_SIZE];
        Arrays.fill(placement, -1);
        boolean[] used = new boolean[grid.size()];
        int needed = 0;
        for (int cell = 0; cell < FluidCraftingInput.GRID_SIZE; cell++) {
            ItemStack stack = input.getGridItem(cell);
            if (stack.isEmpty())
                continue;
            needed++;
            int found = -1;
            for (int j = 0; j < grid.size(); j++) {
                if (!used[j] && !grid.get(j).isEmpty() && grid.get(j).test(stack)) {
                    found = j;
                    break;
                }
            }
            if (found < 0)
                return null;
            used[found] = true;
            placement[cell] = found;
        }
        return needed == grid.size() ? placement : null;
    }

    // ------------------------------------------------------------------ rules (used by the menu)

    /** Rule of the grid ingredient with this index (index as in placement()). */
    public SlotRule gridRule(int index) {
        return index >= 0 && index < gridRules.size() ? gridRules.get(index) : SlotRule.CONSUME;
    }

    /** Rule of the side slot ingredient with this index (0 = first side slot listed in the JSON). */
    public SlotRule extraRule(int index) {
        return index >= 0 && index < extraRules.size() ? extraRules.get(index) : SlotRule.CONSUME;
    }

    // ------------------------------------------------------------------ Recipe API

    @Override
    public ItemStack assemble(FluidCraftingInput input, RegistryAccess access) {
        return result.copy();
    }

    @Override
    public boolean canCraftInDimensions(int w, int h) {
        return true;
    }

    @Override
    public ItemStack getResultItem(RegistryAccess access) {
        return result;
    }

    @Override
    public NonNullList<Ingredient> getIngredients() {
        NonNullList<Ingredient> all = NonNullList.create();
        for (Ingredient i : grid)
            if (!i.isEmpty())
                all.add(i);
        for (Ingredient i : extras)
            if (!i.isEmpty())
                all.add(i);
        return all;
    }

    /** Keeps the vanilla recipe book from trying to display this recipe. */
    @Override
    public boolean isSpecial() {
        return true;
    }

    @Override
    public ResourceLocation getId() {
        return id;
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return FluidCraftingRegistry.SERIALIZER;
    }

    @Override
    public RecipeType<?> getType() {
        return FluidCraftingRegistry.RECIPE_TYPE;
    }

    public FluidStation getStation() {
        return station;
    }

    @Nullable
    public FluidRequirement getFluid() {
        return fluid;
    }

    public boolean isShapeless() {
        return shapeless;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public NonNullList<Ingredient> getGridIngredients() {
        return grid;
    }

    public NonNullList<Ingredient> getExtraIngredients() {
        return extras;
    }

    // ------------------------------------------------------------------ serializer

    public static class Serializer implements RecipeSerializer<FluidCraftingRecipe> {

        /** An ingredient together with its consume/damage rule. */
        private record Parsed(Ingredient ingredient, SlotRule rule) {
        }

        @Override
        public FluidCraftingRecipe fromJson(ResourceLocation id, JsonObject json) {
            FluidStation station = FluidStation.ANY;
            if (json.has("station")) {
                String name = GsonHelper.getAsString(json, "station");
                station = FluidStation.byId(name);
                if (station == null)
                    throw new JsonSyntaxException("Unknown station '" + name + "' (use any, cursed_table or engineering_worktable)");
            }

            boolean hasPattern = json.has("pattern");
            boolean hasIngredients = json.has("ingredients");
            if (hasPattern == hasIngredients)
                throw new JsonSyntaxException("Specify exactly one of 'pattern' (+ 'key') or 'ingredients'");

            int width = 0;
            int height = 0;
            NonNullList<Ingredient> grid;
            List<SlotRule> gridRules = new ArrayList<>();
            if (hasPattern) {
                String[] rows = readPattern(GsonHelper.getAsJsonArray(json, "pattern"));
                Map<Character, Parsed> key = readKey(GsonHelper.getAsJsonObject(json, "key"));
                width = rows[0].length();
                height = rows.length;
                grid = NonNullList.withSize(width * height, Ingredient.EMPTY);
                gridRules.addAll(Collections.nCopies(width * height, SlotRule.CONSUME));
                for (int y = 0; y < height; y++) {
                    for (int x = 0; x < width; x++) {
                        char c = rows[y].charAt(x);
                        if (c == ' ')
                            continue;
                        Parsed p = key.get(c);
                        if (p == null)
                            throw new JsonSyntaxException("Pattern uses symbol '" + c + "' which is not defined in 'key'");
                        grid.set(x + y * width, p.ingredient());
                        gridRules.set(x + y * width, p.rule());
                    }
                }
            } else {
                JsonArray array = GsonHelper.getAsJsonArray(json, "ingredients");
                if (array.size() == 0 || array.size() > FluidCraftingInput.GRID_SIZE)
                    throw new JsonSyntaxException("'ingredients' needs 1 to 9 entries");
                grid = NonNullList.create();
                for (JsonElement e : array) {
                    Parsed p = parseIngredient(e);
                    grid.add(p.ingredient());
                    gridRules.add(p.rule());
                }
            }

            NonNullList<Ingredient> extras = NonNullList.withSize(FluidCraftingInput.MAX_EXTRAS, Ingredient.EMPTY);
            List<SlotRule> extraRules = new ArrayList<>(Collections.nCopies(FluidCraftingInput.MAX_EXTRAS, SlotRule.CONSUME));
            if (json.has("extras")) {
                for (Map.Entry<String, JsonElement> e : GsonHelper.getAsJsonObject(json, "extras").entrySet()) {
                    int index;
                    try {
                        index = Integer.parseInt(e.getKey());
                    } catch (NumberFormatException ex) {
                        throw new JsonSyntaxException("'extras' keys must be slot numbers, got '" + e.getKey() + "'");
                    }
                    if (index < 0 || index >= station.getExtraSlots())
                        throw new JsonSyntaxException("Extra slot " + index + " does not exist for station '" + station.getId() + "'");
                    Parsed p = parseIngredient(e.getValue());
                    extras.set(index, p.ingredient());
                    extraRules.set(index, p.rule());
                }
            }

            FluidRequirement fluid = null;
            if (json.has("fluid")) {
                JsonObject fj = GsonHelper.getAsJsonObject(json, "fluid");
                int amount = GsonHelper.getAsInt(fj, "amount");
                if (amount <= 0)
                    throw new JsonSyntaxException("Fluid 'amount' must be positive (mB)");
                if (fj.has("tag")) {
                    fluid = new FluidRequirement(null, readId(GsonHelper.getAsString(fj, "tag"), "fluid tag"), amount);
                } else if (fj.has("fluid")) {
                    ResourceLocation fid = readId(GsonHelper.getAsString(fj, "fluid"), "fluid");
                    if (!ForgeRegistries.FLUIDS.containsKey(fid))
                        throw new JsonSyntaxException("Unknown fluid '" + fid + "'");
                    fluid = new FluidRequirement(fid, null, amount);
                } else {
                    throw new JsonSyntaxException("'fluid' needs either a 'fluid' id or a 'tag'");
                }
            }

            ItemStack result = ShapedRecipe.itemStackFromJson(GsonHelper.getAsJsonObject(json, "result"));
            if (result.isEmpty())
                throw new JsonSyntaxException("Recipe result must not be empty");

            return new FluidCraftingRecipe(id, station, !hasPattern, width, height,
                    grid, gridRules, extras, extraRules, fluid, result);
        }

        @Nullable
        @Override
        public FluidCraftingRecipe fromNetwork(ResourceLocation id, FriendlyByteBuf buf) {
            FluidStation station = buf.readEnum(FluidStation.class);
            boolean shapeless = buf.readBoolean();
            int width = buf.readVarInt();
            int height = buf.readVarInt();
            int size = buf.readVarInt();
            NonNullList<Ingredient> grid = NonNullList.withSize(size, Ingredient.EMPTY);
            List<SlotRule> gridRules = new ArrayList<>();
            for (int i = 0; i < size; i++) {
                grid.set(i, Ingredient.fromNetwork(buf));
                gridRules.add(readRule(buf));
            }
            NonNullList<Ingredient> extras = NonNullList.withSize(FluidCraftingInput.MAX_EXTRAS, Ingredient.EMPTY);
            List<SlotRule> extraRules = new ArrayList<>();
            for (int i = 0; i < FluidCraftingInput.MAX_EXTRAS; i++) {
                extras.set(i, Ingredient.fromNetwork(buf));
                extraRules.add(readRule(buf));
            }
            FluidRequirement fluid = null;
            if (buf.readBoolean()) {
                boolean isTag = buf.readBoolean();
                ResourceLocation rl = buf.readResourceLocation();
                int amount = buf.readVarInt();
                fluid = isTag ? new FluidRequirement(null, rl, amount) : new FluidRequirement(rl, null, amount);
            }
            ItemStack result = buf.readItem();
            return new FluidCraftingRecipe(id, station, shapeless, width, height,
                    grid, gridRules, extras, extraRules, fluid, result);
        }

        @Override
        public void toNetwork(FriendlyByteBuf buf, FluidCraftingRecipe r) {
            buf.writeEnum(r.station);
            buf.writeBoolean(r.shapeless);
            buf.writeVarInt(r.width);
            buf.writeVarInt(r.height);
            buf.writeVarInt(r.grid.size());
            for (int i = 0; i < r.grid.size(); i++) {
                r.grid.get(i).toNetwork(buf);
                writeRule(buf, r.gridRules.get(i));
            }
            for (int i = 0; i < r.extras.size(); i++) {
                r.extras.get(i).toNetwork(buf);
                writeRule(buf, r.extraRules.get(i));
            }
            buf.writeBoolean(r.fluid != null);
            if (r.fluid != null) {
                boolean isTag = r.fluid.tagId() != null;
                buf.writeBoolean(isTag);
                buf.writeResourceLocation(isTag ? r.fluid.tagId() : r.fluid.fluidId());
                buf.writeVarInt(r.fluid.amount());
            }
            buf.writeItem(r.result);
        }

        // ---- helpers

        /** Reads an ingredient; an object may carry the extra "consume" and "damage" keys. */
        private static Parsed parseIngredient(JsonElement el) {
            if (!el.isJsonObject())
                return new Parsed(Ingredient.fromJson(el), SlotRule.CONSUME);
            JsonObject obj = el.getAsJsonObject();
            boolean consume = !obj.has("consume") || GsonHelper.getAsBoolean(obj, "consume");
            int damage = obj.has("damage") ? GsonHelper.getAsInt(obj, "damage") : 0;
            if (damage < 0)
                throw new JsonSyntaxException("'damage' must not be negative");
            JsonObject clean = new JsonObject();
            for (Map.Entry<String, JsonElement> e : obj.entrySet())
                if (!e.getKey().equals("consume") && !e.getKey().equals("damage"))
                    clean.add(e.getKey(), e.getValue());
            return new Parsed(Ingredient.fromJson(clean), new SlotRule(consume, damage));
        }

        private static void writeRule(FriendlyByteBuf buf, SlotRule rule) {
            buf.writeBoolean(rule.consume());
            buf.writeVarInt(rule.damage());
        }

        private static SlotRule readRule(FriendlyByteBuf buf) {
            boolean consume = buf.readBoolean();
            int damage = buf.readVarInt();
            return new SlotRule(consume, damage);
        }

        private static ResourceLocation readId(String value, String what) {
            ResourceLocation rl = ResourceLocation.tryParse(value);
            if (rl == null)
                throw new JsonSyntaxException("Invalid " + what + " id '" + value + "'");
            return rl;
        }

        private static String[] readPattern(JsonArray array) {
            if (array.size() == 0 || array.size() > 3)
                throw new JsonSyntaxException("'pattern' needs 1 to 3 rows");
            String[] rows = new String[array.size()];
            for (int i = 0; i < rows.length; i++) {
                String row = GsonHelper.convertToString(array.get(i), "pattern[" + i + "]");
                if (row.length() == 0 || row.length() > 3)
                    throw new JsonSyntaxException("Each 'pattern' row needs 1 to 3 characters");
                if (i > 0 && row.length() != rows[0].length())
                    throw new JsonSyntaxException("All 'pattern' rows must have the same length");
                rows[i] = row;
            }
            return shrink(rows);
        }

        /** Removes empty outer rows/columns so the pattern can be placed anywhere in the grid. */
        private static String[] shrink(String[] rows) {
            int minCol = Integer.MAX_VALUE;
            int maxCol = -1;
            int minRow = Integer.MAX_VALUE;
            int maxRow = -1;
            for (int r = 0; r < rows.length; r++) {
                for (int c = 0; c < rows[r].length(); c++) {
                    if (rows[r].charAt(c) != ' ') {
                        minCol = Math.min(minCol, c);
                        maxCol = Math.max(maxCol, c);
                        minRow = Math.min(minRow, r);
                        maxRow = Math.max(maxRow, r);
                    }
                }
            }
            if (maxRow < 0)
                throw new JsonSyntaxException("'pattern' must contain at least one ingredient");
            String[] out = new String[maxRow - minRow + 1];
            for (int i = 0; i < out.length; i++)
                out[i] = rows[minRow + i].substring(minCol, maxCol + 1);
            return out;
        }

        private static Map<Character, Parsed> readKey(JsonObject key) {
            Map<Character, Parsed> map = new HashMap<>();
            for (Map.Entry<String, JsonElement> e : key.entrySet()) {
                if (e.getKey().length() != 1)
                    throw new JsonSyntaxException("Invalid key '" + e.getKey() + "': keys must be a single character");
                if (" ".equals(e.getKey()))
                    throw new JsonSyntaxException("The space character cannot be used as a key");
                map.put(e.getKey().charAt(0), parseIngredient(e.getValue()));
            }
            return map;
        }
    }
}
