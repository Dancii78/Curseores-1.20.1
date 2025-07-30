/*
 * MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.curseores.init;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.api.distmarker.Dist;

import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.ItemBlockRenderTypes;

import net.mcreator.curseores.fluid.VintershadeExtractFluid;
import net.mcreator.curseores.fluid.SulfuricAcidFluid;
import net.mcreator.curseores.fluid.SolshadeEssenceFluid;
import net.mcreator.curseores.fluid.SolpyraEssenceFluid;
import net.mcreator.curseores.fluid.SolarisExtractFluid;
import net.mcreator.curseores.fluid.RefinedBoostingMixtureFluid;
import net.mcreator.curseores.fluid.PyrellaExtractFluid;
import net.mcreator.curseores.fluid.MysticalWaterFluid;
import net.mcreator.curseores.fluid.KoroideumFluid;
import net.mcreator.curseores.fluid.CaustisolvFluid;
import net.mcreator.curseores.fluid.BoostingMixtureFluid;
import net.mcreator.curseores.CurseoresMod;

public class CurseoresModFluids {
	public static final DeferredRegister<Fluid> REGISTRY = DeferredRegister.create(ForgeRegistries.FLUIDS, CurseoresMod.MODID);
	public static final RegistryObject<FlowingFluid> BOOSTING_MIXTURE = REGISTRY.register("boosting_mixture", () -> new BoostingMixtureFluid.Source());
	public static final RegistryObject<FlowingFluid> FLOWING_BOOSTING_MIXTURE = REGISTRY.register("flowing_boosting_mixture", () -> new BoostingMixtureFluid.Flowing());
	public static final RegistryObject<FlowingFluid> SULFURIC_ACID = REGISTRY.register("sulfuric_acid", () -> new SulfuricAcidFluid.Source());
	public static final RegistryObject<FlowingFluid> FLOWING_SULFURIC_ACID = REGISTRY.register("flowing_sulfuric_acid", () -> new SulfuricAcidFluid.Flowing());
	public static final RegistryObject<FlowingFluid> SOLARIS_EXTRACT = REGISTRY.register("solaris_extract", () -> new SolarisExtractFluid.Source());
	public static final RegistryObject<FlowingFluid> FLOWING_SOLARIS_EXTRACT = REGISTRY.register("flowing_solaris_extract", () -> new SolarisExtractFluid.Flowing());
	public static final RegistryObject<FlowingFluid> PYRELLA_EXTRACT = REGISTRY.register("pyrella_extract", () -> new PyrellaExtractFluid.Source());
	public static final RegistryObject<FlowingFluid> FLOWING_PYRELLA_EXTRACT = REGISTRY.register("flowing_pyrella_extract", () -> new PyrellaExtractFluid.Flowing());
	public static final RegistryObject<FlowingFluid> VINTERSHADE_EXTRACT = REGISTRY.register("vintershade_extract", () -> new VintershadeExtractFluid.Source());
	public static final RegistryObject<FlowingFluid> FLOWING_VINTERSHADE_EXTRACT = REGISTRY.register("flowing_vintershade_extract", () -> new VintershadeExtractFluid.Flowing());
	public static final RegistryObject<FlowingFluid> SOLPYRA_ESSENCE = REGISTRY.register("solpyra_essence", () -> new SolpyraEssenceFluid.Source());
	public static final RegistryObject<FlowingFluid> FLOWING_SOLPYRA_ESSENCE = REGISTRY.register("flowing_solpyra_essence", () -> new SolpyraEssenceFluid.Flowing());
	public static final RegistryObject<FlowingFluid> SOLSHADE_ESSENCE = REGISTRY.register("solshade_essence", () -> new SolshadeEssenceFluid.Source());
	public static final RegistryObject<FlowingFluid> FLOWING_SOLSHADE_ESSENCE = REGISTRY.register("flowing_solshade_essence", () -> new SolshadeEssenceFluid.Flowing());
	public static final RegistryObject<FlowingFluid> MYSTICAL_WATER = REGISTRY.register("mystical_water", () -> new MysticalWaterFluid.Source());
	public static final RegistryObject<FlowingFluid> FLOWING_MYSTICAL_WATER = REGISTRY.register("flowing_mystical_water", () -> new MysticalWaterFluid.Flowing());
	public static final RegistryObject<FlowingFluid> KOROIDEUM = REGISTRY.register("koroideum", () -> new KoroideumFluid.Source());
	public static final RegistryObject<FlowingFluid> FLOWING_KOROIDEUM = REGISTRY.register("flowing_koroideum", () -> new KoroideumFluid.Flowing());
	public static final RegistryObject<FlowingFluid> CAUSTISOLV = REGISTRY.register("caustisolv", () -> new CaustisolvFluid.Source());
	public static final RegistryObject<FlowingFluid> FLOWING_CAUSTISOLV = REGISTRY.register("flowing_caustisolv", () -> new CaustisolvFluid.Flowing());
	public static final RegistryObject<FlowingFluid> REFINED_BOOSTING_MIXTURE = REGISTRY.register("refined_boosting_mixture", () -> new RefinedBoostingMixtureFluid.Source());
	public static final RegistryObject<FlowingFluid> FLOWING_REFINED_BOOSTING_MIXTURE = REGISTRY.register("flowing_refined_boosting_mixture", () -> new RefinedBoostingMixtureFluid.Flowing());

	@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
	public static class FluidsClientSideHandler {
		@SubscribeEvent
		public static void clientSetup(FMLClientSetupEvent event) {
			ItemBlockRenderTypes.setRenderLayer(BOOSTING_MIXTURE.get(), RenderType.translucent());
			ItemBlockRenderTypes.setRenderLayer(FLOWING_BOOSTING_MIXTURE.get(), RenderType.translucent());
			ItemBlockRenderTypes.setRenderLayer(SULFURIC_ACID.get(), RenderType.translucent());
			ItemBlockRenderTypes.setRenderLayer(FLOWING_SULFURIC_ACID.get(), RenderType.translucent());
			ItemBlockRenderTypes.setRenderLayer(SOLARIS_EXTRACT.get(), RenderType.translucent());
			ItemBlockRenderTypes.setRenderLayer(FLOWING_SOLARIS_EXTRACT.get(), RenderType.translucent());
			ItemBlockRenderTypes.setRenderLayer(PYRELLA_EXTRACT.get(), RenderType.translucent());
			ItemBlockRenderTypes.setRenderLayer(FLOWING_PYRELLA_EXTRACT.get(), RenderType.translucent());
			ItemBlockRenderTypes.setRenderLayer(VINTERSHADE_EXTRACT.get(), RenderType.translucent());
			ItemBlockRenderTypes.setRenderLayer(FLOWING_VINTERSHADE_EXTRACT.get(), RenderType.translucent());
			ItemBlockRenderTypes.setRenderLayer(SOLPYRA_ESSENCE.get(), RenderType.translucent());
			ItemBlockRenderTypes.setRenderLayer(FLOWING_SOLPYRA_ESSENCE.get(), RenderType.translucent());
			ItemBlockRenderTypes.setRenderLayer(SOLSHADE_ESSENCE.get(), RenderType.translucent());
			ItemBlockRenderTypes.setRenderLayer(FLOWING_SOLSHADE_ESSENCE.get(), RenderType.translucent());
			ItemBlockRenderTypes.setRenderLayer(MYSTICAL_WATER.get(), RenderType.translucent());
			ItemBlockRenderTypes.setRenderLayer(FLOWING_MYSTICAL_WATER.get(), RenderType.translucent());
			ItemBlockRenderTypes.setRenderLayer(KOROIDEUM.get(), RenderType.translucent());
			ItemBlockRenderTypes.setRenderLayer(FLOWING_KOROIDEUM.get(), RenderType.translucent());
			ItemBlockRenderTypes.setRenderLayer(CAUSTISOLV.get(), RenderType.translucent());
			ItemBlockRenderTypes.setRenderLayer(FLOWING_CAUSTISOLV.get(), RenderType.translucent());
			ItemBlockRenderTypes.setRenderLayer(REFINED_BOOSTING_MIXTURE.get(), RenderType.translucent());
			ItemBlockRenderTypes.setRenderLayer(FLOWING_REFINED_BOOSTING_MIXTURE.get(), RenderType.translucent());
		}
	}
}