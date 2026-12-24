package net.mcreator.curseores.item;

import java.util.function.Consumer;

import net.minecraftforge.client.extensions.common.IClientItemExtensions;
import net.minecraftforge.registries.ForgeRegistries;

import net.minecraft.client.Minecraft;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;

import net.mcreator.curseores.client.armor.KoroitBootsModel;
import net.mcreator.curseores.client.armor.KoroitLeggingsModel;
import net.mcreator.curseores.init.CurseoresModItems;

public abstract class KoroitArmorItem extends ArmorItem {
	public KoroitArmorItem(ArmorItem.Type type, Item.Properties properties) {
		super(new ArmorMaterial() {
			@Override
			public int getDurabilityForType(ArmorItem.Type type) {
				return new int[]{13, 15, 16, 11}[type.getSlot().getIndex()] * 40;
			}

			@Override
			public int getDefenseForType(ArmorItem.Type type) {
				return new int[]{4, 8, 10, 5}[type.getSlot().getIndex()];
			}

			@Override
			public int getEnchantmentValue() {
				return 12;
			}

			@Override
			public SoundEvent getEquipSound() {
				return ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("item.armor.equip_diamond"));
			}

			@Override
			public Ingredient getRepairIngredient() {
				return Ingredient.of(new ItemStack(CurseoresModItems.KYANITE.get()));
			}

			@Override
			public String getName() {
				return "koroit";
			}

			@Override
			public float getToughness() {
				return 5f;
			}

			@Override
			public float getKnockbackResistance() {
				return 0.2f;
			}
		}, type, properties);
	}

	public static class Helmet extends KoroitArmorItem {
		public Helmet() {
			super(ArmorItem.Type.HELMET, new Item.Properties());
		}

		@Override
		public String getArmorTexture(ItemStack stack, Entity entity, EquipmentSlot slot, String type) {
			return "curseores:textures/models/armor/koroit_layer_1.png";
		}
	}

	public static class Chestplate extends KoroitArmorItem {
		public Chestplate() {
			super(ArmorItem.Type.CHESTPLATE, new Item.Properties());
		}

		@Override
		public String getArmorTexture(ItemStack stack, Entity entity, EquipmentSlot slot, String type) {
			return "curseores:textures/models/armor/koroit_layer_1.png";
		}
	}

	public static class Leggings extends KoroitArmorItem {
		public Leggings() {
			super(ArmorItem.Type.LEGGINGS, new Item.Properties());
		}

		@Override
		public String getArmorTexture(ItemStack stack, Entity entity, EquipmentSlot slot, String type) {
			return "curseores:textures/models/armor/koroit_layer_2.png";
		}

		@Override
		public void initializeClient(Consumer<IClientItemExtensions> consumer) {
			consumer.accept(new IClientItemExtensions() {
				@Override
				public HumanoidModel<?> getHumanoidArmorModel(LivingEntity livingEntity,
						ItemStack itemStack,
						EquipmentSlot equipmentSlot,
						HumanoidModel<?> original) {
					ModelPart root = Minecraft.getInstance()
							.getEntityModels()
							.bakeLayer(KoroitLeggingsModel.LAYER_LOCATION);
					return new KoroitLeggingsModel<>(root);
				}
			});
		}
	}

	public static class Boots extends KoroitArmorItem {
		public Boots() {
			super(ArmorItem.Type.BOOTS, new Item.Properties());
		}

		@Override
		public String getArmorTexture(ItemStack stack, Entity entity, EquipmentSlot slot, String type) {
			return "curseores:textures/models/armor/koroit_layer_2.png";
		}

		@Override
		public void initializeClient(Consumer<IClientItemExtensions> consumer) {
			consumer.accept(new IClientItemExtensions() {
				@Override
				public HumanoidModel<?> getHumanoidArmorModel(LivingEntity livingEntity,
						ItemStack itemStack,
						EquipmentSlot equipmentSlot,
						HumanoidModel<?> original) {
					ModelPart root = Minecraft.getInstance()
							.getEntityModels()
							.bakeLayer(KoroitBootsModel.LAYER_LOCATION);
					return new KoroitBootsModel<>(root);
				}
			});
		}
	}
}