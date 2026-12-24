package net.mcreator.curseores.recipe.upgrades;

import net.mcreator.curseores.init.CurseoresModItems;
import net.mcreator.curseores.init.CurseoresModRecipeSerializers;
import net.mcreator.curseores.util.NBTHelpers;
import net.minecraft.core.RegistryAccess;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.inventory.CraftingContainer;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.CraftingBookCategory;
import net.minecraft.world.item.crafting.CustomRecipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.level.Level;

public class AddSlotRecipe extends CustomRecipe {
    // KÖZVETLEN vanilla tagek
    private static final TagKey<Item> VANILLA_TOOLS =
            TagKey.create(Registries.ITEM, new ResourceLocation("minecraft", "tools"));
    private static final TagKey<Item> VANILLA_ARMOR =
            TagKey.create(Registries.ITEM, new ResourceLocation("minecraft", "armor"));

    public AddSlotRecipe(ResourceLocation id, CraftingBookCategory cat) { super(id, cat); }

    @Override
    public boolean matches(CraftingContainer inv, Level level) {
        ItemStack base = ItemStack.EMPTY;
        ItemStack slotToken = ItemStack.EMPTY;
        int nonEmpty = 0;

        for (int i = 0; i < inv.getContainerSize(); i++) {
            ItemStack st = inv.getItem(i);
            if (st.isEmpty()) continue;
            nonEmpty++;

            if (st.is(CurseoresModItems.UPGRADE_SLOT.get())) {
                if (!slotToken.isEmpty()) return false;
                slotToken = st;
                continue;
            }
            if (base.isEmpty() && isUpgradable(st, level)) base = st;
            else return false;
        }

        if (nonEmpty != 2 || base.isEmpty() || slotToken.isEmpty()) return false;
        return NBTHelpers.getSlotsTotal(base) < 3;
    }

    @Override
    public ItemStack assemble(CraftingContainer inv, RegistryAccess access) {
        ItemStack base = ItemStack.EMPTY;
        for (int i = 0; i < inv.getContainerSize(); i++) {
            ItemStack st = inv.getItem(i);
            if (!st.isEmpty() && !st.is(CurseoresModItems.UPGRADE_SLOT.get())) { base = st; break; }
        }
        if (base.isEmpty()) return ItemStack.EMPTY;

        ItemStack out = base.copy();
        NBTHelpers.setSlotsTotal(out, Math.min(3, NBTHelpers.getSlotsTotal(out) + 1));
        return out;
    }

    @Override public boolean canCraftInDimensions(int w, int h){ return w*h >= 2; }
    @Override public RecipeSerializer<?> getSerializer(){ return CurseoresModRecipeSerializers.ADD_SLOT.get(); }

    private boolean isUpgradable(ItemStack st, Level level){
        var items = level.registryAccess().registryOrThrow(Registries.ITEM);
        var holder = items.wrapAsHolder(st.getItem());
        if (holder.is(VANILLA_TOOLS) || holder.is(VANILLA_ARMOR)) return true;
        // extra biztosíték: bármely armor/damageable item
        return st.getItem() instanceof ArmorItem || st.isDamageableItem();
    }
}
