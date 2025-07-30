/*
 *	MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.curseores.init;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;

import net.minecraft.world.effect.MobEffect;

import net.mcreator.curseores.potion.InstabilityMobEffect;
import net.mcreator.curseores.potion.ImmunityEffectMobEffect;
import net.mcreator.curseores.CurseoresMod;

public class CurseoresModMobEffects {
	public static final DeferredRegister<MobEffect> REGISTRY = DeferredRegister.create(ForgeRegistries.MOB_EFFECTS, CurseoresMod.MODID);
	public static final RegistryObject<MobEffect> IMMUNITY_EFFECT = REGISTRY.register("immunity_effect", () -> new ImmunityEffectMobEffect());
	public static final RegistryObject<MobEffect> INSTABILITY = REGISTRY.register("instability", () -> new InstabilityMobEffect());
}