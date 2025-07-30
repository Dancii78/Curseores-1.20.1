package net.mcreator.curseores.procedures;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;
import net.minecraft.network.chat.Component;

public class InstabilityOnEffectActiveTickProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		entity.getPersistentData().putDouble("potionTimer", (entity.getPersistentData().getDouble("potionTimer") + 1));
		if (60 >= entity.getPersistentData().getDouble("potionTimer")) {
			if (entity instanceof Player _player && !_player.level().isClientSide())
				_player.displayClientMessage(Component.literal("5"), true);
		} else if (120 >= entity.getPersistentData().getDouble("potionTimer")) {
			if (entity instanceof Player _player && !_player.level().isClientSide())
				_player.displayClientMessage(Component.literal("4"), true);
		} else if (180 >= entity.getPersistentData().getDouble("potionTimer")) {
			if (entity instanceof Player _player && !_player.level().isClientSide())
				_player.displayClientMessage(Component.literal("3"), true);
		} else if (240 >= entity.getPersistentData().getDouble("potionTimer")) {
			if (entity instanceof Player _player && !_player.level().isClientSide())
				_player.displayClientMessage(Component.literal("2"), true);
		} else if (300 >= entity.getPersistentData().getDouble("potionTimer")) {
			if (entity instanceof Player _player && !_player.level().isClientSide())
				_player.displayClientMessage(Component.literal("1"), true);
		} else if (360 >= entity.getPersistentData().getDouble("potionTimer")) {
			entity.getPersistentData().putDouble("potionTimer", 0);
			if (entity instanceof Player _player && !_player.level().isClientSide())
				_player.displayClientMessage(Component.literal("0"), true);
		}
	}
}