package net.mcreator.curseores.recipe;

import net.mcreator.curseores.init.CurseoresModRecipes;
import net.mcreator.curseores.util.NBTHelpers;
import net.minecraft.core.NonNullList;
import net.minecraft.core.RegistryAccess;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.Level;
import net.minecraftforge.fluids.FluidStack;

import javax.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;

public class CurseTableRecipe implements Recipe<SimpleContainer> {
    private static final String IMMUTABLE_UPG_ID = "curseores:immutable_integrity";
    private static final String INTEGRITY_UPG_ID  = "curseores:integrity";

    private final ResourceLocation id;
    private final NonNullList<Ingredient> ingredients;
    private final ItemStack result;            // legacy fix result
    private final FluidStack fluid;            // opcionális (EMPTY, ha nincs)

    // dinamikus (mode) mezők
    @Nullable private final String mode;       // null = legacy
    private final boolean dynamicBaseResult;   // result.dynamic == "base"
    private final int baseIndex;               // ingredients-ben a "base" indexe, -1 ha nincs
    private final int upgradeIndex;            // ingredients-ben az "upgrade" indexe, -1 ha nincs
    private final boolean shapeless;           // ÚJ név: true → sorrendfüggetlen; false → pozícióalapú (alapértelmezett)

    // Legacy konstruktor (fluiddal)
    public CurseTableRecipe(ResourceLocation id, NonNullList<Ingredient> ingredients, ItemStack result, FluidStack fluid) {
        this(id, ingredients, result, fluid, null, false, -1, -1, false);
    }
    // Legacy konstruktor (fluid nélkül)
    public CurseTableRecipe(ResourceLocation id, NonNullList<Ingredient> ingredients, ItemStack result) {
        this(id, ingredients, result, FluidStack.EMPTY, null, false, -1, -1, false);
    }

    // Mode-os konstruktor
    public CurseTableRecipe(ResourceLocation id,
                            NonNullList<Ingredient> ingredients,
                            ItemStack result,
                            FluidStack fluid,
                            @Nullable String mode,
                            boolean dynamicBaseResult,
                            int baseIndex,
                            int upgradeIndex,
                            boolean shapeless) {
        this.id = id;
        this.ingredients = ingredients;
        this.result = result == null ? ItemStack.EMPTY : result;
        this.fluid = fluid == null ? FluidStack.EMPTY : fluid;
        this.mode = mode;
        this.dynamicBaseResult = dynamicBaseResult;
        this.baseIndex = baseIndex;
        this.upgradeIndex = upgradeIndex;
        this.shapeless = shapeless;
    }

    @Override
    public boolean matches(SimpleContainer container, Level level) {
        // Legacy: pozícióalapú (régi viselkedés)
        if (mode == null) {
            if (container.getContainerSize() < 13) return false;
            for (int i = 0; i < ingredients.size() && i < 13; i++) {
                if (!ingredients.get(i).test(container.getItem(i))) return false;
            }
            return true;
        }

        if (container.getContainerSize() < 13) return false;
        if (baseIndex < 0 || upgradeIndex < 0) return false;

        if (!shapeless) {
            // POZÍCIÓALAPÚ: minden i. hozzávaló az i. slotban
            for (int i = 0; i < ingredients.size() && i < 13; i++) {
                if (!ingredients.get(i).test(container.getItem(i))) return false;
            }
            // base/upgrade speciális korlátok
            ItemStack base = container.getItem(baseIndex);
            switch (mode) {
                case "add_slot" -> {
                    if (NBTHelpers.getSlotsTotal(base) >= 3) return false;
                }
                case "apply_immutable" -> {
                    if (NBTHelpers.getSlotsUsed(base) >= NBTHelpers.getSlotsTotal(base)) return false;
                    if (NBTHelpers.hasUpgrade(base, IMMUTABLE_UPG_ID)) return false;
                    if (NBTHelpers.hasUpgrade(base, INTEGRITY_UPG_ID)) return false;
                }
                case "apply_integrity" -> {
                    if (NBTHelpers.getSlotsUsed(base) >= NBTHelpers.getSlotsTotal(base)) return false;
                    if (NBTHelpers.hasUpgrade(base, INTEGRITY_UPG_ID)) return false;
                    if (NBTHelpers.hasUpgrade(base, IMMUTABLE_UPG_ID)) return false;
                }
                default -> { return false; }
            }
            return true;
        }

        // SORREND FÜGGETLEN (ha shapeless == true)
        List<Ingredient> normals = new ArrayList<>();
        Ingredient baseIng = ingredients.get(baseIndex);
        Ingredient upgIng  = ingredients.get(upgradeIndex);
        for (int i = 0; i < ingredients.size(); i++) {
            if (i != baseIndex && i != upgradeIndex) normals.add(ingredients.get(i));
        }

        List<Integer> nonEmptySlots = new ArrayList<>();
        for (int i = 0; i < Math.min(13, container.getContainerSize()); i++) {
            if (!container.getItem(i).isEmpty()) nonEmptySlots.add(i);
        }
        if (nonEmptySlots.size() != ingredients.size()) return false;

        List<Integer> baseCandidates = new ArrayList<>();
        List<Integer> upgCandidates  = new ArrayList<>();
        for (int slot : nonEmptySlots) {
            ItemStack st = container.getItem(slot);
            if (baseIng.test(st)) baseCandidates.add(slot);
            if (upgIng.test(st))  upgCandidates.add(slot);
        }
        if (baseCandidates.isEmpty() || upgCandidates.isEmpty()) return false;

        for (int bSlot : baseCandidates) {
            ItemStack base = container.getItem(bSlot);
            switch (mode) {
                case "add_slot" -> { if (NBTHelpers.getSlotsTotal(base) >= 3) continue; }
                case "apply_immutable" -> {
                    if (NBTHelpers.getSlotsUsed(base) >= NBTHelpers.getSlotsTotal(base)) continue;
                    if (NBTHelpers.hasUpgrade(base, IMMUTABLE_UPG_ID)) continue;
                    if (NBTHelpers.hasUpgrade(base, INTEGRITY_UPG_ID)) continue;
                }
                case "apply_integrity" -> {
                    if (NBTHelpers.getSlotsUsed(base) >= NBTHelpers.getSlotsTotal(base)) continue;
                    if (NBTHelpers.hasUpgrade(base, INTEGRITY_UPG_ID)) continue;
                    if (NBTHelpers.hasUpgrade(base, IMMUTABLE_UPG_ID)) continue;
                }
                default -> { return false; }
            }
            for (int uSlot : upgCandidates) {
                if (uSlot == bSlot) continue;
                boolean[] used = new boolean[container.getContainerSize()];
                used[bSlot] = true; used[uSlot] = true;

                boolean ok = true;
                for (Ingredient ing : normals) {
                    boolean matched = false;
                    for (int slot : nonEmptySlots) {
                        if (used[slot]) continue;
                        if (ing.test(container.getItem(slot))) {
                            used[slot] = true;
                            matched = true;
                            break;
                        }
                    }
                    if (!matched) { ok = false; break; }
                }
                if (!ok) continue;

                boolean extra = false;
                for (int slot : nonEmptySlots) if (!used[slot]) { extra = true; break; }
                if (extra) continue;

                return true;
            }
        }

        return false;
    }

    @Override
    public ItemStack assemble(SimpleContainer container, RegistryAccess registryAccess) {
        // Legacy: fix result
        if (mode == null || !dynamicBaseResult) {
            return result.copy();
        }

        if (baseIndex < 0 || upgradeIndex < 0) return ItemStack.EMPTY;

        if (!shapeless) {
            // pozícióalapú
            ItemStack base = container.getItem(baseIndex);
            if (base.isEmpty()) return ItemStack.EMPTY;
            ItemStack out = base.copy();
            switch (mode) {
                case "add_slot" -> {
                    int t = NBTHelpers.getSlotsTotal(out);
                    NBTHelpers.setSlotsTotal(out, Math.min(3, t + 1));
                    return out;
                }
                case "apply_immutable" -> {
                    NBTHelpers.addUpgradeId(out, IMMUTABLE_UPG_ID);
                    NBTHelpers.setUnbreakable(out, true);
                    NBTHelpers.setSlotsUsed(out, NBTHelpers.getSlotsUsed(out) + 1);
                    return out;
                }
                case "apply_integrity" -> {
                    NBTHelpers.addUpgradeId(out, INTEGRITY_UPG_ID);
                    NBTHelpers.setSlotsUsed(out, NBTHelpers.getSlotsUsed(out) + 1);
                    return out;
                }
                default -> { return ItemStack.EMPTY; }
            }
        }

        // sorrendfüggetlen (shapeless == true)
        List<Integer> nonEmpty = new ArrayList<>();
        for (int i = 0; i < Math.min(13, container.getContainerSize()); i++) {
            if (!container.getItem(i).isEmpty()) nonEmpty.add(i);
        }
        Ingredient baseIng = ingredients.get(baseIndex);
        Ingredient upgIng  = ingredients.get(upgradeIndex);

        for (int bSlot : nonEmpty) {
            ItemStack base = container.getItem(bSlot);
            if (!baseIng.test(base)) continue;
            for (int uSlot : nonEmpty) {
                if (uSlot == bSlot) continue;
                if (!upgIng.test(container.getItem(uSlot))) continue;

                ItemStack out = base.copy();
                switch (mode) {
                    case "add_slot" -> {
                        int t = NBTHelpers.getSlotsTotal(out);
                        NBTHelpers.setSlotsTotal(out, Math.min(3, t + 1));
                        return out;
                    }
                    case "apply_immutable" -> {
                        NBTHelpers.addUpgradeId(out, IMMUTABLE_UPG_ID);
                        NBTHelpers.setUnbreakable(out, true);
                        NBTHelpers.setSlotsUsed(out, NBTHelpers.getSlotsUsed(out) + 1);
                        return out;
                    }
                    case "apply_integrity" -> {
                        NBTHelpers.addUpgradeId(out, INTEGRITY_UPG_ID);
                        NBTHelpers.setBroken(out, false);
                        NBTHelpers.setSlotsUsed(out, NBTHelpers.getSlotsUsed(out) + 1);
                        return out;
                    }
                    default -> { return ItemStack.EMPTY; }
                }
            }
        }
        return ItemStack.EMPTY;
    }

    @Override public boolean canCraftInDimensions(int width, int height) { return true; }
    @Override public ItemStack getResultItem(RegistryAccess registryAccess) { return result; }
    @Override public ResourceLocation getId() { return id; }
    @Override public RecipeType<?> getType() { return CurseoresModRecipes.CURSE_TABLE_TYPE.get(); }
    @Override public RecipeSerializer<?> getSerializer() { return CurseoresModRecipes.CURSE_TABLE_SERIALIZER.get(); }
    @Override public NonNullList<Ingredient> getIngredients() { return ingredients; }

    public FluidStack getFluid() { return fluid; }

    @Nullable public String getMode() { return mode; }
    public boolean isDynamicBaseResult() { return dynamicBaseResult; }
    public int getBaseIndex() { return baseIndex; }
    public int getUpgradeIndex() { return upgradeIndex; }
    public boolean isShapeless() { return shapeless; }
}

