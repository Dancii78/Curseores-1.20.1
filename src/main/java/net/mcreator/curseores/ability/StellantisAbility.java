package net.mcreator.curseores.ability;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.event.level.BlockEvent;
import net.minecraftforge.event.ItemAttributeModifierEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.common.ForgeMod;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;

import net.mcreator.curseores.init.CurseoresModItems;

import java.util.*;

/** Stellantis tool abilities and the full set shield. */
@Mod.EventBusSubscriber(modid = "curseores")
public class StellantisAbility {
	public static final int DURATION = 30 * 20;
	public static final int COOLDOWN = 60 * 20;
	public static final int SHIELD_COOLDOWN = 10 * 20;
	/** Hits weaker than this (2 hearts, before armor) do not use up the shield. */
	public static final float SHIELD_MIN_DAMAGE = 4f;
	/** Added attack speed that removes the sword's attack recharge, like before 1.9. */
	public static final double NO_COOLDOWN_SPEED = 1020;
	public static final double EXTRA_REACH = 3.0;
	private static final int MAX_TREE = 128;

	public static final String TAG_ACTIVE = "curseores_active";
	public static final String TAG_CD_UNTIL = "curseores_cd_until";
	public static final String TAG_ACTIVE_UNTIL = "curseores_active_until";

	private static final UUID ENTITY_REACH_ID = UUID.fromString("6f0a3b52-8d8e-4a3c-9a55-2d0b8f6f1a11");
	private static final UUID BLOCK_REACH_ID = UUID.fromString("6f0a3b52-8d8e-4a3c-9a55-2d0b8f6f1a12");
	private static final UUID ATTACK_SPEED_ID = UUID.fromString("6f0a3b52-8d8e-4a3c-9a55-2d0b8f6f1a13");
	private static final Set<UUID> BREAKING = new HashSet<>();

	/** "sword", "pickaxe", "axe", "shovel" or null. */
	public static String toolType(ItemStack stack) {
		Item item = stack.getItem();
		if (item == CurseoresModItems.STELLANTIS_SWORD.get())
			return "sword";
		if (item == CurseoresModItems.STELLANTIS_PICKAXE.get())
			return "pickaxe";
		if (item == CurseoresModItems.STELLANTIS_AXE.get())
			return "axe";
		if (item == CurseoresModItems.STELLANTIS_SHOVEL.get())
			return "shovel";
		return null;
	}

	private static CompoundTag data(Player player) {
		CompoundTag root = player.getPersistentData();
		CompoundTag persisted = root.getCompound(Player.PERSISTED_NBT_TAG);
		root.put(Player.PERSISTED_NBT_TAG, persisted);
		return persisted;
	}

	/** The state lives on the tool itself, so a new tool is ready at once and time passes wherever it is. */
	private static boolean isActive(ItemStack stack, Level level) {
		return stack.hasTag() && level.getGameTime() < stack.getTag().getLong(TAG_ACTIVE_UNTIL);
	}

	@SubscribeEvent
	public static void onRightClick(PlayerInteractEvent.RightClickItem event) {
		if (event.getHand() != InteractionHand.MAIN_HAND || !(event.getEntity() instanceof ServerPlayer player))
			return;
		String type = toolType(event.getItemStack());
		if (type == null || player.pick(player.getBlockReach(), 0f, false).getType() != HitResult.Type.MISS)
			return;
		long now = player.level().getGameTime();
		ItemStack tool = event.getItemStack();
		if (tool.hasTag() && now < tool.getTag().getLong(TAG_CD_UNTIL))
			return;
		CompoundTag tag = tool.getOrCreateTag();
		tag.putBoolean(TAG_ACTIVE, true);
		tag.putLong(TAG_ACTIVE_UNTIL, now + DURATION);
		tag.putLong(TAG_CD_UNTIL, now + DURATION + COOLDOWN);
		player.level().playSound(null, player.blockPosition(), SoundEvents.BEACON_ACTIVATE, SoundSource.PLAYERS, 0.8f, 1.4f);
		event.setCancellationResult(InteractionResult.SUCCESS);
		event.setCanceled(true);
	}

	/** Removes the state of abilities and cooldowns that have run out. */
	private static void sync(ServerPlayer player) {
		long now = player.level().getGameTime();
		List<ItemStack> stacks = new ArrayList<>(player.getInventory().items);
		stacks.addAll(player.getInventory().offhand);
		stacks.add(player.containerMenu.getCarried());
		for (ItemStack stack : stacks) {
			if (toolType(stack) == null || !stack.hasTag())
				continue;
			if (!isActive(stack, player.level())) {
				stack.removeTagKey(TAG_ACTIVE);
				stack.removeTagKey(TAG_ACTIVE_UNTIL);
			}
			if (stack.hasTag() && now >= stack.getTag().getLong(TAG_CD_UNTIL))
				stack.removeTagKey(TAG_CD_UNTIL);
		}
	}

	@SubscribeEvent
	public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
		if (event.phase == TickEvent.Phase.END && event.player instanceof ServerPlayer player) {
			attackSpeed(player);
			if (player.tickCount % 5 == 0)
				sync(player);
		}
	}

	/** A player modifier and not an item one, so the huge number does not show up in the tooltip. */
	private static void attackSpeed(ServerPlayer player) {
		AttributeInstance speed = player.getAttribute(Attributes.ATTACK_SPEED);
		if (speed == null)
			return;
		ItemStack held = player.getMainHandItem();
		boolean wanted = "sword".equals(toolType(held)) && isActive(held, player.level());
		boolean present = speed.getModifier(ATTACK_SPEED_ID) != null;
		if (wanted && !present)
			speed.addTransientModifier(new AttributeModifier(ATTACK_SPEED_ID, "Stellantis attack speed", NO_COOLDOWN_SPEED, AttributeModifier.Operation.ADDITION));
		else if (!wanted && present)
			speed.removeModifier(ATTACK_SPEED_ID);
	}

	@SubscribeEvent
	public static void onAttributes(ItemAttributeModifierEvent event) {
		ItemStack stack = event.getItemStack();
		if (event.getSlotType() != EquipmentSlot.MAINHAND || !"sword".equals(toolType(stack)) || !stack.hasTag() || !stack.getTag().getBoolean(TAG_ACTIVE))
			return;
		event.addModifier(ForgeMod.ENTITY_REACH.get(), new AttributeModifier(ENTITY_REACH_ID, "Stellantis reach", EXTRA_REACH, AttributeModifier.Operation.ADDITION));
		event.addModifier(ForgeMod.BLOCK_REACH.get(), new AttributeModifier(BLOCK_REACH_ID, "Stellantis reach", EXTRA_REACH, AttributeModifier.Operation.ADDITION));
	}

	@SubscribeEvent
	public static void onHurt(LivingHurtEvent event) {
		LivingEntity target = event.getEntity();
		if (target.level().isClientSide())
			return;
		// Full set shield
		if (target instanceof ServerPlayer player && hasFullSet(player) && event.getAmount() >= SHIELD_MIN_DAMAGE && !event.getSource().is(DamageTypeTags.BYPASSES_INVULNERABILITY)) {
			long now = player.level().getGameTime();
			if (now >= data(player).getLong("stellantis_shield_ready")) {
				data(player).putLong("stellantis_shield_ready", now + SHIELD_COOLDOWN);
				event.setCanceled(true);
				player.displayClientMessage(Component.literal("\u00a7bStellantis pajzs!"), true);
				player.level().playSound(null, player.blockPosition(), SoundEvents.SHIELD_BLOCK, SoundSource.PLAYERS, 1f, 1f);
				return;
			}
		}
	}

	private static boolean hasFullSet(Player player) {
		return player.getItemBySlot(EquipmentSlot.HEAD).getItem() == CurseoresModItems.STELLANTIS_HELMET.get()
				&& player.getItemBySlot(EquipmentSlot.CHEST).getItem() == CurseoresModItems.STELLANTIS_CHESTPLATE.get()
				&& player.getItemBySlot(EquipmentSlot.LEGS).getItem() == CurseoresModItems.STELLANTIS_LEGGINGS.get()
				&& player.getItemBySlot(EquipmentSlot.FEET).getItem() == CurseoresModItems.STELLANTIS_BOOTS.get();
	}

	@SubscribeEvent
	public static void onBreakSpeed(PlayerEvent.BreakSpeed event) {
		ItemStack stack = event.getEntity().getMainHandItem();
		// the client has no ability data, so read the synced stack tag
		if ("shovel".equals(toolType(stack)) && stack.hasTag() && stack.getTag().getBoolean(TAG_ACTIVE))
			event.setNewSpeed(event.getNewSpeed() * 1.5f);
	}

	@SubscribeEvent
	public static void onBreak(BlockEvent.BreakEvent event) {
		if (!(event.getPlayer() instanceof ServerPlayer player) || BREAKING.contains(player.getUUID()))
			return;
		String type = toolType(player.getMainHandItem());
		if (type == null || type.equals("sword") || !isActive(player.getMainHandItem(), player.level()))
			return;
		List<BlockPos> extra;
		if (type.equals("axe"))
			extra = tree(player, event.getPos(), event.getState());
		else
			extra = square(player, event.getPos(), event.getState(), type.equals("pickaxe"));
		BREAKING.add(player.getUUID());
		try {
			for (BlockPos pos : extra) {
				if (!type.equals(toolType(player.getMainHandItem())))
					break;
				player.gameMode.destroyBlock(pos);
			}
		} finally {
			BREAKING.remove(player.getUUID());
		}
	}

	private static boolean mineable(ServerPlayer player, BlockPos pos, boolean pickaxe) {
		BlockState state = player.level().getBlockState(pos);
		return state.is(pickaxe ? BlockTags.MINEABLE_WITH_PICKAXE : BlockTags.MINEABLE_WITH_SHOVEL) && state.getDestroySpeed(player.level(), pos) >= 0 && !state.hasBlockEntity();
	}

	/** 3x3 around the broken block, in the plane of the face the player is looking at. */
	private static List<BlockPos> square(ServerPlayer player, BlockPos center, BlockState state, boolean pickaxe) {
		List<BlockPos> result = new ArrayList<>();
		if (!mineable(player, center, pickaxe))
			return result;
		HitResult hit = player.pick(player.getBlockReach(), 0f, false);
		Direction.Axis axis = hit instanceof BlockHitResult block && hit.getType() == HitResult.Type.BLOCK ? block.getDirection().getAxis() : Direction.Axis.Y;
		for (int a = -1; a <= 1; a++) {
			for (int b = -1; b <= 1; b++) {
				if (a == 0 && b == 0)
					continue;
				BlockPos pos = axis == Direction.Axis.Y ? center.offset(a, 0, b) : axis == Direction.Axis.X ? center.offset(0, a, b) : center.offset(a, b, 0);
				if (mineable(player, pos, pickaxe))
					result.add(pos);
			}
		}
		return result;
	}

	/** All connected logs, but only for natural trees (with non player placed leaves). */
	private static List<BlockPos> tree(ServerPlayer player, BlockPos start, BlockState state) {
		List<BlockPos> logs = new ArrayList<>();
		if (!state.is(BlockTags.LOGS))
			return logs;
		boolean natural = false;
		Deque<BlockPos> queue = new ArrayDeque<>();
		Set<BlockPos> seen = new HashSet<>();
		queue.add(start);
		seen.add(start);
		while (!queue.isEmpty() && logs.size() < MAX_TREE) {
			BlockPos current = queue.poll();
			for (BlockPos near : BlockPos.betweenClosed(current.offset(-1, 0, -1), current.offset(1, 1, 1))) {
				BlockState s = player.level().getBlockState(near);
				if (s.is(BlockTags.LEAVES) && s.hasProperty(LeavesBlock.PERSISTENT) && !s.getValue(LeavesBlock.PERSISTENT))
					natural = true;
				if (s.is(state.getBlock()) && !seen.contains(near)) {
					BlockPos copy = near.immutable();
					seen.add(copy);
					queue.add(copy);
					logs.add(copy);
				}
			}
		}
		return natural ? logs : new ArrayList<>();
	}
}
