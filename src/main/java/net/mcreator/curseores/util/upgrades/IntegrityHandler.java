package net.mcreator.curseores.util.upgrades;

import net.mcreator.curseores.util.NBTHelpers;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.living.LivingDropsEvent;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.event.entity.player.AttackEntityEvent;
import net.minecraftforge.event.entity.player.ItemTooltipEvent;
import net.minecraftforge.event.entity.player.PlayerDestroyItemEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.event.level.BlockEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.List;

@Mod.EventBusSubscriber(modid = "curseores")
public final class IntegrityHandler {
    private IntegrityHandler() {}

    private static final String INTEGRITY_UPG_ID = "curseores:integrity";
    // broken ütésből származó kill esetén: ezen a ticken ne legyen mob-loot
    private static final String TAG_NO_LOOT_TICK = "curseores_no_loot_tick";

    /* ==================== segédek ==================== */

    private static boolean hasIntegrity(ItemStack stack) {
        return !stack.isEmpty() && NBTHelpers.hasUpgrade(stack, INTEGRITY_UPG_ID);
    }

    private static boolean isBrokenByDurability(ItemStack stack) {
        return stack.isDamageableItem() && stack.getDamageValue() >= stack.getMaxDamage() - 1;
    }

    private static boolean isBroken(ItemStack stack) {
        return isBrokenByDurability(stack) || NBTHelpers.isBroken(stack);
    }

    /** clamp + Broken flag be/ki + üres root takarítás */
    private static void clampToOneAndFlag(ItemStack st) {
        if (st.isEmpty() || !st.isDamageableItem() || !hasIntegrity(st)) return;
        int max = st.getMaxDamage();
        if (max <= 0) return;

        if (st.getDamageValue() >= max - 1) {
            st.setDamageValue(max - 1);
            if (!NBTHelpers.isBroken(st)) NBTHelpers.setBroken(st, true);
        } else {
            if (NBTHelpers.isBroken(st)) {
                NBTHelpers.setBroken(st, false);
                NBTHelpers.stripEmptyRoot(st);
            }
        }
    }

    private static void clampAll(Player p) {
        // fő inventory
        for (int i = 0; i < p.getInventory().items.size(); i++) clampToOneAndFlag(p.getInventory().items.get(i));
        // páncél
        for (int i = 0; i < p.getInventory().armor.size(); i++) clampToOneAndFlag(p.getInventory().armor.get(i));
        // kezek
        clampToOneAndFlag(p.getMainHandItem());
        clampToOneAndFlag(p.getOffhandItem());
    }

    /** Binding/respawn furcsaság ellen: ha 2-re „ugrana”, vissza 1-re és flag */
    private static void normalizeBrokenAfterEquip(ItemStack st) {
        if (st.isEmpty() || !st.isDamageableItem() || !hasIntegrity(st)) return;
        int max = st.getMaxDamage();
        if (max <= 0) return;

        if (st.getDamageValue() >= max - 2) { // ha 2 durabilityn állna meg valami miatt
            st.setDamageValue(max - 1);
            NBTHelpers.setBroken(st, true);
        } else {
            if (NBTHelpers.isBroken(st)) {
                NBTHelpers.setBroken(st, false);
                NBTHelpers.stripEmptyRoot(st);
            }
        }
    }

    /* ==================== tick végén: clamp mindenre ==================== */

    @SubscribeEvent
    public static void onPlayerTick(TickEvent.PlayerTickEvent e) {
        if (e.phase != TickEvent.Phase.END) return;
        Player p = e.player;
        if (p == null || p.level().isClientSide) return;
        clampAll(p);
    }

    /* ==================== ütés: broken esetben kéznyi sebzés + cancel ==================== */

    @SubscribeEvent
    public static void onAttackEntity(AttackEntityEvent e) {
        Player player = e.getEntity();
        if (player.level().isClientSide) return;

        ItemStack held = player.getMainHandItem();
        if (held.isEmpty() || !hasIntegrity(held)) return;

        if (isBroken(held)) {
            Entity target = e.getTarget();
            if (target instanceof LivingEntity living) {
                player.getPersistentData().putInt(TAG_NO_LOOT_TICK, player.tickCount);
                living.hurt(living.damageSources().playerAttack(player), 1.0F); // kéznyi sebzés
            }
            clampToOneAndFlag(held);
            e.setCanceled(true); // ne fusson a vanilla ütés (nincs plusz dura/hatás)
        } else {
            clampToOneAndFlag(held); // prevenció
        }
    }

    /* ==================== blokktörés: kéz-loot + csendes eltávolítás ==================== */

    @SubscribeEvent
    public static void onBlockBreak(BlockEvent.BreakEvent e) {
        Player p = e.getPlayer();
        if (p == null || p.level().isClientSide || e.isCanceled()) return;

        ItemStack held = p.getMainHandItem();
        if (held.isEmpty() || !hasIntegrity(held) || !isBroken(held)) return; // csak broken eszközre

        ServerLevel level = (ServerLevel) p.level();
        BlockPos pos = e.getPos();
        BlockState state = level.getBlockState(pos);
        if (state.isAir()) return;

        // 1) vanilla törés leállítása (ne legyen tool-loot/hang)
        e.setCanceled(true);

        // 2) kéz-loot spawn
        BlockEntity be = level.getBlockEntity(pos);
        Block.dropResources(state, level, pos, be, p, ItemStack.EMPTY);

        // 3) blokk csendes eltávolítása
        level.setBlock(pos, Blocks.AIR.defaultBlockState(), 35);

        // 4) clamp & flag
        clampToOneAndFlag(held);
    }

    /* ==================== loot tiltás, ha broken ütésből halt meg ==================== */

    @SubscribeEvent
    public static void onLivingDrops(LivingDropsEvent e) {
        Entity src = e.getSource().getEntity();
        if (!(src instanceof Player p)) return;

        int flagTick = p.getPersistentData().getInt(TAG_NO_LOOT_TICK);
        if (flagTick != 0 && flagTick == p.tickCount) {
            e.getDrops().clear();
        }
    }

    /* ==================== páncél: előzetes clamp (ne törjön el) ==================== */

    @SubscribeEvent
    public static void onLivingHurt(LivingHurtEvent e) {
        if (!(e.getEntity() instanceof Player p)) return;
        if (p.level().isClientSide) return;

        for (ItemStack armor : p.getInventory().armor) {
            if (armor.isEmpty() || !armor.isDamageableItem() || !hasIntegrity(armor)) continue;
            int max = armor.getMaxDamage();
            int preMin = Math.max(0, (max - 1) - 1); // hagyjunk 1 „puffer” pontot
            if (armor.getDamageValue() > preMin) armor.setDamageValue(preMin);
        }
    }

    /* ==================== ha tényleg eltörné a vanilla: visszatöltés + flag ==================== */

    @SubscribeEvent
    public static void onPlayerDestroyItem(PlayerDestroyItemEvent e) {
        ItemStack orig = e.getOriginal();
        if (orig == null || orig.isEmpty() || !orig.isDamageableItem() || !hasIntegrity(orig)) return;

        Player p = e.getEntity();
        if (p == null || p.level().isClientSide) return;

        ItemStack restored = orig.copy();
        restored.setDamageValue(Math.max(0, restored.getMaxDamage() - 1));
        NBTHelpers.setBroken(restored, true);

        if (e.getHand() == InteractionHand.MAIN_HAND) {
            p.setItemInHand(InteractionHand.MAIN_HAND, restored);
        } else if (e.getHand() == InteractionHand.OFF_HAND) {
            p.setItemInHand(InteractionHand.OFF_HAND, restored);
        } else {
            if (p.getMainHandItem().isEmpty()) p.setItemInHand(InteractionHand.MAIN_HAND, restored);
            else p.getInventory().placeItemBackInInventory(restored);
        }
    }

    /* ==================== respawn/clone: Binding 2-durability bug fix ==================== */

    @SubscribeEvent
    public static void onPlayerRespawn(PlayerEvent.PlayerRespawnEvent e) {
        Player p = e.getEntity();
        if (p.level().isClientSide) return;
        clampAll(p); // respawn után normalizálunk (Binding sisak se maradjon 2-n)
    }

    @SubscribeEvent
    public static void onPlayerClone(PlayerEvent.Clone e) {
        Player newP = e.getEntity();
        if (newP.level().isClientSide) return;
        clampAll(newP);
    }

    /* ==================== tooltip ==================== */

    @SubscribeEvent
    public static void onTooltip(ItemTooltipEvent e) {
        ItemStack stack = e.getItemStack();
        if (stack.isEmpty() || !hasIntegrity(stack)) return;

        if (NBTHelpers.isBroken(stack) || isBrokenByDurability(stack)) {
            List<Component> tip = e.getToolTip();
            boolean already = tip.stream().anyMatch(c -> "Broken".equals(c.getString()));
            if (!already) tip.add(Component.literal("Broken").withStyle(ChatFormatting.DARK_RED));
        }
    }
}
