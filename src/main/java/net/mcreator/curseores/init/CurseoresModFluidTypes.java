/*
 * MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.curseores.init;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.fluids.FluidType;

import net.mcreator.curseores.fluid.types.VintershadeExtractFluidType;
import net.mcreator.curseores.fluid.types.SulfuricAcidFluidType;
import net.mcreator.curseores.fluid.types.SolshadeEssenceFluidType;
import net.mcreator.curseores.fluid.types.SolpyraEssenceFluidType;
import net.mcreator.curseores.fluid.types.SolarisExtractFluidType;
import net.mcreator.curseores.fluid.types.RefinedBoostingMixtureFluidType;
import net.mcreator.curseores.fluid.types.PyrellaExtractFluidType;
import net.mcreator.curseores.fluid.types.MysticalWaterFluidType;
import net.mcreator.curseores.fluid.types.KoroideumFluidType;
import net.mcreator.curseores.fluid.types.CaustisolvFluidType;
import net.mcreator.curseores.fluid.types.BoostingMixtureFluidType;
import net.mcreator.curseores.CurseoresMod;

public class CurseoresModFluidTypes {
	public static final DeferredRegister<FluidType> REGISTRY = DeferredRegister.create(ForgeRegistries.Keys.FLUID_TYPES, CurseoresMod.MODID);
	public static final RegistryObject<FluidType> BOOSTING_MIXTURE_TYPE = REGISTRY.register("boosting_mixture", () -> new BoostingMixtureFluidType());
	public static final RegistryObject<FluidType> SULFURIC_ACID_TYPE = REGISTRY.register("sulfuric_acid", () -> new SulfuricAcidFluidType());
	public static final RegistryObject<FluidType> SOLARIS_EXTRACT_TYPE = REGISTRY.register("solaris_extract", () -> new SolarisExtractFluidType());
	public static final RegistryObject<FluidType> PYRELLA_EXTRACT_TYPE = REGISTRY.register("pyrella_extract", () -> new PyrellaExtractFluidType());
	public static final RegistryObject<FluidType> VINTERSHADE_EXTRACT_TYPE = REGISTRY.register("vintershade_extract", () -> new VintershadeExtractFluidType());
	public static final RegistryObject<FluidType> SOLPYRA_ESSENCE_TYPE = REGISTRY.register("solpyra_essence", () -> new SolpyraEssenceFluidType());
	public static final RegistryObject<FluidType> SOLSHADE_ESSENCE_TYPE = REGISTRY.register("solshade_essence", () -> new SolshadeEssenceFluidType());
	public static final RegistryObject<FluidType> MYSTICAL_WATER_TYPE = REGISTRY.register("mystical_water", () -> new MysticalWaterFluidType());
	public static final RegistryObject<FluidType> KOROIDEUM_TYPE = REGISTRY.register("koroideum", () -> new KoroideumFluidType());
	public static final RegistryObject<FluidType> CAUSTISOLV_TYPE = REGISTRY.register("caustisolv", () -> new CaustisolvFluidType());
	public static final RegistryObject<FluidType> REFINED_BOOSTING_MIXTURE_TYPE = REGISTRY.register("refined_boosting_mixture", () -> new RefinedBoostingMixtureFluidType());
}