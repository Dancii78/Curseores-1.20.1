package net.mcreator.curseores.util;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.StringTag;
import net.minecraft.nbt.Tag;
import net.minecraft.world.item.ItemStack;

import java.util.HashSet;
import java.util.Set;

/**
 * Upgrade slotok és upgrade ID-k kezelése a "curseores" root alatt:
 *  - slots_total  : int
 *  - slots_used   : int
 *  - upgrades     : ListTag<String>
 *  - unbreakable  : boolean
 *  - broken       : boolean
 *
 * Olvasó (RO) és író (RW) utak külön vannak, hogy feleslegesen ne írjunk NBT-t.
 */
public final class NBTHelpers {
    private NBTHelpers() {}

    private static final String ROOT            = "curseores";
    private static final String KEY_SLOTS_TOTAL = "slots_total";
    private static final String KEY_SLOTS_USED  = "slots_used";
    private static final String KEY_UPGRADES    = "upgrades";
    private static final String KEY_UNBREAKABLE = "unbreakable";
    private static final String KEY_BROKEN      = "broken";

    /* ===== belső segédek ===== */

    /** Read-only root (nem hoz létre taget; visszatérhet null-lal) */
    private static CompoundTag getRootRO(ItemStack stack) {
        CompoundTag tag = stack.getTag();
        if (tag == null) return null;
        if (!tag.contains(ROOT, Tag.TAG_COMPOUND)) return null;
        return tag.getCompound(ROOT);
    }

    /** Író root (létrehozza, ha hiányzik) */
    private static CompoundTag getOrCreateRoot(ItemStack stack) {
        CompoundTag tag = stack.getOrCreateTag();
        if (!tag.contains(ROOT, Tag.TAG_COMPOUND)) {
            tag.put(ROOT, new CompoundTag());
        }
        return tag.getCompound(ROOT);
    }

    private static ListTag getOrCreateUpgradesRW(CompoundTag root) {
        if (!root.contains(KEY_UPGRADES, Tag.TAG_LIST)) {
            root.put(KEY_UPGRADES, new ListTag());
        }
        return root.getList(KEY_UPGRADES, Tag.TAG_STRING);
    }

    /* ===== slotok ===== */

    public static int getSlotsTotal(ItemStack stack) {
        CompoundTag root = getRootRO(stack);
        return root != null ? root.getInt(KEY_SLOTS_TOTAL) : 0;
    }

    public static void setSlotsTotal(ItemStack stack, int val) {
        getOrCreateRoot(stack).putInt(KEY_SLOTS_TOTAL, Math.max(0, val));
    }

    public static int getSlotsUsed(ItemStack stack) {
        CompoundTag root = getRootRO(stack);
        return root != null ? root.getInt(KEY_SLOTS_USED) : 0;
    }

    public static void setSlotsUsed(ItemStack stack, int val) {
        getOrCreateRoot(stack).putInt(KEY_SLOTS_USED, Math.max(0, val));
    }

    /* ===== upgrade lista ===== */

    public static boolean hasUpgrade(ItemStack stack, String upgradeId) {
        if (upgradeId == null || upgradeId.isEmpty()) return false;
        CompoundTag root = getRootRO(stack);
        if (root == null || !root.contains(KEY_UPGRADES, Tag.TAG_LIST)) return false;
        ListTag list = root.getList(KEY_UPGRADES, Tag.TAG_STRING);
        for (int i = 0; i < list.size(); i++) {
            if (upgradeId.equals(list.getString(i))) return true;
        }
        return false;
    }

    public static void addUpgradeId(ItemStack stack, String upgradeId) {
        if (upgradeId == null || upgradeId.isEmpty()) return;
        CompoundTag root = getOrCreateRoot(stack);
        ListTag list = getOrCreateUpgradesRW(root);
        for (int i = 0; i < list.size(); i++) {
            if (upgradeId.equals(list.getString(i))) return; // ne duplikáljunk
        }
        list.add(StringTag.valueOf(upgradeId));
        root.put(KEY_UPGRADES, list);

        int used = root.getInt(KEY_SLOTS_USED);
        root.putInt(KEY_SLOTS_USED, Math.max(0, used + 1));
    }

    public static void removeUpgradeId(ItemStack stack, String upgradeId) {
        CompoundTag ro = getRootRO(stack);
        if (ro == null || !ro.contains(KEY_UPGRADES, Tag.TAG_LIST)) return;

        ListTag list = ro.getList(KEY_UPGRADES, Tag.TAG_STRING);
        ListTag out = new ListTag();
        boolean removed = false;
        for (int i = 0; i < list.size(); i++) {
            String s = list.getString(i);
            if (!removed && s.equals(upgradeId)) { removed = true; continue; }
            out.add(StringTag.valueOf(s));
        }

        CompoundTag rw = getOrCreateRoot(stack);
        rw.put(KEY_UPGRADES, out);
        if (removed) {
            int used = rw.getInt(KEY_SLOTS_USED);
            rw.putInt(KEY_SLOTS_USED, Math.max(0, used - 1));
        }
    }

    public static Set<String> getUpgradeIds(ItemStack stack) {
        CompoundTag root = getRootRO(stack);
        Set<String> ids = new HashSet<>();
        if (root == null || !root.contains(KEY_UPGRADES, Tag.TAG_LIST)) return ids;
        ListTag list = root.getList(KEY_UPGRADES, Tag.TAG_STRING);
        for (int i = 0; i < list.size(); i++) {
            ids.add(list.getString(i));
        }
        return ids;
    }

    /* ===== unbreakable flag ===== */

    public static boolean isUnbreakable(ItemStack stack) {
        CompoundTag root = getRootRO(stack);
        return root != null && root.getBoolean(KEY_UNBREAKABLE);
    }

    public static void setUnbreakable(ItemStack stack, boolean flag) {
        getOrCreateRoot(stack).putBoolean(KEY_UNBREAKABLE, flag);
    }

    /* ===== broken flag ===== */

    public static boolean isBroken(ItemStack stack) {
        CompoundTag root = getRootRO(stack);
        return root != null && root.getBoolean(KEY_BROKEN);
    }

    public static void setBroken(ItemStack stack, boolean broken) {
        getOrCreateRoot(stack).putBoolean(KEY_BROKEN, broken);
    }

    /* ===== üres root takarítás (stackelési gondok elkerülése) ===== */

    public static void stripEmptyRoot(ItemStack stack) {
        CompoundTag tag = stack.getTag();
        if (tag == null || !tag.contains(ROOT, Tag.TAG_COMPOUND)) return;

        CompoundTag root = tag.getCompound(ROOT);

        boolean hasSlots = (root.contains(KEY_SLOTS_TOTAL, Tag.TAG_INT) && root.getInt(KEY_SLOTS_TOTAL) > 0)
                        || (root.contains(KEY_SLOTS_USED,  Tag.TAG_INT) && root.getInt(KEY_SLOTS_USED)  > 0);

        boolean hasUpgrades = root.contains(KEY_UPGRADES, Tag.TAG_LIST)
                           && root.getList(KEY_UPGRADES, Tag.TAG_STRING).size() > 0;

        boolean hasFlags = (root.contains(KEY_UNBREAKABLE, Tag.TAG_BYTE) && root.getBoolean(KEY_UNBREAKABLE))
                        || (root.contains(KEY_BROKEN,      Tag.TAG_BYTE) && root.getBoolean(KEY_BROKEN));

        if (!hasSlots && !hasUpgrades && !hasFlags) {
            tag.remove(ROOT);
            if (tag.isEmpty()) stack.setTag(null);
        }
    }
}

