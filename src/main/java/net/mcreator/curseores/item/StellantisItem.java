package net.mcreator.curseores.item;

import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.client.extensions.common.IClientItemExtensions;

import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.Minecraft;

import net.mcreator.curseores.init.CurseoresModItems;
import net.mcreator.curseores.client.armor.StellantisArmorModel;

import java.util.function.Consumer;
import java.util.Map;
import java.util.EnumMap;

public abstract class StellantisItem extends ArmorItem {
	public StellantisItem(ArmorItem.Type type, Item.Properties properties) {
		super(new ArmorMaterial() {
			@Override
			public int getDurabilityForType(ArmorItem.Type type) {
				return new int[]{13, 15, 16, 11}[type.getSlot().getIndex()] * 45;
			}

			@Override
			public int getDefenseForType(ArmorItem.Type type) {
				return new int[]{6, 10, 12, 7}[type.getSlot().getIndex()];
			}

			@Override
			public int getEnchantmentValue() {
				return 18;
			}

			@Override
			public SoundEvent getEquipSound() {
				return ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("item.armor.equip_netherite"));
			}

			@Override
			public Ingredient getRepairIngredient() {
				return Ingredient.of(new ItemStack(CurseoresModItems.STELLANTIS_ALLOY.get()));
			}

			@Override
			public String getName() {
				return "stellantis";
			}

			@Override
			public float getToughness() {
				return 6f;
			}

			@Override
			public float getKnockbackResistance() {
				return 0.2f;
			}
		}, type, properties);
	}

	@Override
	public void initializeClient(Consumer<IClientItemExtensions> consumer) {
		consumer.accept(new IClientItemExtensions() {
			private final Map<EquipmentSlot, StellantisArmorModel> models = new EnumMap<>(EquipmentSlot.class);

			@Override
			public HumanoidModel<?> getHumanoidArmorModel(LivingEntity entity, ItemStack stack, EquipmentSlot slot, HumanoidModel<?> original) {
				return models.computeIfAbsent(slot, s -> new StellantisArmorModel(Minecraft.getInstance().getEntityModels().bakeLayer(switch (s) {
					case HEAD -> StellantisArmorModel.HELMET;
					case CHEST -> StellantisArmorModel.CHESTPLATE;
					case LEGS -> StellantisArmorModel.LEGGINGS;
					default -> StellantisArmorModel.BOOTS;
				})));
			}
		});
	}

	public static class Helmet extends StellantisItem {
		public Helmet() {
			super(ArmorItem.Type.HELMET, new Item.Properties());
		}

		@Override
		public String getArmorTexture(ItemStack stack, Entity entity, EquipmentSlot slot, String type) {
			return "curseores:textures/models/armor/stellantis_armor.png";
		}
	}

	public static class Chestplate extends StellantisItem {
		public Chestplate() {
			super(ArmorItem.Type.CHESTPLATE, new Item.Properties());
		}

		@Override
		public String getArmorTexture(ItemStack stack, Entity entity, EquipmentSlot slot, String type) {
			return "curseores:textures/models/armor/stellantis_armor.png";
		}
	}

	public static class Leggings extends StellantisItem {
		public Leggings() {
			super(ArmorItem.Type.LEGGINGS, new Item.Properties());
		}

		@Override
		public String getArmorTexture(ItemStack stack, Entity entity, EquipmentSlot slot, String type) {
			return "curseores:textures/models/armor/stellantis_armor.png";
		}
	}

	public static class Boots extends StellantisItem {
		public Boots() {
			super(ArmorItem.Type.BOOTS, new Item.Properties());
		}

		@Override
		public String getArmorTexture(ItemStack stack, Entity entity, EquipmentSlot slot, String type) {
			return "curseores:textures/models/armor/stellantis_armor.png";
		}
	}
}