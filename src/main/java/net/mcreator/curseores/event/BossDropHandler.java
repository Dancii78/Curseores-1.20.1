package net.mcreator.curseores.event;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraftforge.event.entity.living.LivingDropsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.mcreator.curseores.init.CurseoresModItems;

@Mod.EventBusSubscriber(modid = "curseores")
public class BossDropHandler {

    @SubscribeEvent
    public static void onLivingDrops(LivingDropsEvent event) {
        if (event.getEntity() == null) return;

        EntityType<?> type = event.getEntity().getType();
        ResourceLocation id = EntityType.getKey(type);
        if (id == null) return;

        Level level = event.getEntity().level();
        if (level.isClientSide) return;

        switch (id.toString()) {
    case "minecraft:ender_dragon":
        if (level.random.nextFloat() < 0.6f) {
            dropItem(level, event, new ItemStack(CurseoresModItems.ETHERNIUM_CATALYST.get()));
        }
        if (level.random.nextFloat() < 0.3f) {
            dropItem(level, event, new ItemStack(CurseoresModItems.DRAGON_HEART.get()));
        }
        if (level.random.nextFloat() < 0.2f) {
            dropItem(level, event, new ItemStack(CurseoresModItems.ENDER_DRAGON_WING.get()));
        }
        break;

    case "minecraft:wither":
        if (level.random.nextFloat() < 0.4f) {
            dropItem(level, event, new ItemStack(CurseoresModItems.AWAKENED_CATALYST.get()));
        }
        if (level.random.nextFloat() < 0.3f) {
            dropItem(level, event, new ItemStack(CurseoresModItems.WITHER_SCALE.get()));
        }
        if (level.random.nextFloat() < 0.1f) {
            dropItem(level, event, new ItemStack(CurseoresModItems.NETHER_STAR_DUST.get()));
        }
        break;

    case "minecraft:warden":
        if (level.random.nextFloat() < 0.4f) {
            dropItem(level, event, new ItemStack(CurseoresModItems.AWAKENED_CATALYST.get()));
        }
        if (level.random.nextFloat() < 0.3f) {
            dropItem(level, event, new ItemStack(CurseoresModItems.WARDEN_TENDRIL.get()));
        }
        if (level.random.nextFloat() < 0.2f) {
            dropItem(level, event, new ItemStack(CurseoresModItems.WARDEN_BACK_BONE.get()));
        }
        break;

    case "minecraft:elder_guardian":
        if (level.random.nextFloat() < 0.6f) {
            dropItem(level, event, new ItemStack(CurseoresModItems.ETHERNIUM_CATALYST.get()));
        }
        if (level.random.nextFloat() < 0.3f) {
            dropItem(level, event, new ItemStack(CurseoresModItems.ELDEN_GUARDIAN_EYE.get()));
        }
        break;

            case "alexsmobs:void_worm":
                if (level.random.nextFloat() < 0.7f) {
                    dropItem(level, event, new ItemStack(CurseoresModItems.CELESTIAL_CATALYST.get()));
                }
                break;
            case "alexscaves:tremorsaurus":
                if (level.random.nextFloat() < 0.7f) {
                    dropItem(level, event, new ItemStack(CurseoresModItems.CELESTIAL_CATALYST.get()));
                }
                break;
            case "alexscaves:watcher":
                if (level.random.nextFloat() < 0.7f) {
                    dropItem(level, event, new ItemStack(CurseoresModItems.AWAKENED_CATALYST.get()));
                }
                break;
            case "alexscaves:licowitch":
                if (level.random.nextFloat() < 0.5f) {
                    dropItem(level, event, new ItemStack(CurseoresModItems.ETHERNIUM_CATALYST.get()));
                }
                break;
            case "draconicevolution:draconic_guardian":
                if (level.random.nextFloat() < 0.9f) {
                    dropItem(level, event, new ItemStack(CurseoresModItems.CELESTIAL_CATALYST.get()));
                }
                break;
            case "aquamirae:captain_cornelia":
                if (level.random.nextFloat() < 0.6f) {
                    dropItem(level, event, new ItemStack(CurseoresModItems.CHAOTIC_CATALYST.get()));
                }
                break;
            case "bosses_of_mass_destruction:gauntlet":
                if (level.random.nextFloat() < 0.5f) {
                    dropItem(level, event, new ItemStack(CurseoresModItems.ETHERNIUM_CATALYST.get()));
                }
                break;
            case "bosses_of_mass_destruction:LICH":
                if (level.random.nextFloat() < 0.5f) {
                    dropItem(level, event, new ItemStack(CurseoresModItems.AWAKENED_CATALYST.get()));
                }
                break;
            case "bosses_of_mass_destruction:void_blossom":
                if (level.random.nextFloat() < 0.6f) {
                    dropItem(level, event, new ItemStack(CurseoresModItems.IMMORTAL_CATALYST.get()));
                }
                break;
            case "cataclysm:ancient_remnant":
                if (level.random.nextFloat() < 0.5f) {
                    dropItem(level, event, new ItemStack(CurseoresModItems.IMMORTAL_CATALYST.get()));
                }
                break;
            case "cataclysm:ender_guardian":
                if (level.random.nextFloat() < 0.6f) {
                    dropItem(level, event, new ItemStack(CurseoresModItems.ETHERNIUM_CATALYST.get()));
                }
                break;
            case "cataclysm:ignis":
                if (level.random.nextFloat() < 0.6f) {
                    dropItem(level, event, new ItemStack(CurseoresModItems.CHAOTIC_CATALYST.get()));
                }
                break;
            case "cataclysm:netherite_monstrosity":
                if (level.random.nextFloat() < 0.7f) {
                    dropItem(level, event, new ItemStack(CurseoresModItems.AWAKENED_CATALYST.get()));
                }
                break;
            case "cataclysm:the_harbinger":
                if (level.random.nextFloat() < 0.5f) {
                    dropItem(level, event, new ItemStack(CurseoresModItems.IMMORTAL_CATALYST.get()));
                }
                break;
            case "cataclysm:the_leviathan":
                if (level.random.nextFloat() < 0.7f) {
                    dropItem(level, event, new ItemStack(CurseoresModItems.AWAKENED_CATALYST.get()));
                }
                break;
            case "cataclysm:maledictus":
                if (level.random.nextFloat() < 0.7f) {
                    dropItem(level, event, new ItemStack(CurseoresModItems.IMMORTAL_CATALYST.get()));
                }
                break;
            case "cataclysm:aptrgangr":
                if (level.random.nextFloat() < 0.3f) {
                    dropItem(level, event, new ItemStack(CurseoresModItems.ETHERNIUM_CATALYST.get()));
                }
                break;
            case "cataclysm:ender_golem":
                if (level.random.nextFloat() < 0.2f) {
                    dropItem(level, event, new ItemStack(CurseoresModItems.ETHERNIUM_CATALYST.get()));
                }
                break;
            case "cataclysm:kobolediator":
                if (level.random.nextFloat() < 0.3f) {
                    dropItem(level, event, new ItemStack(CurseoresModItems.ETHERNIUM_CATALYST.get()));
                }
                break;
            case "cataclysm:wadjet":
                if (level.random.nextFloat() < 0.3f) {
                    dropItem(level, event, new ItemStack(CurseoresModItems.ETHERNIUM_CATALYST.get()));
                }
                break;
            case "mofus_better_end_:endermite_queen":
                if (level.random.nextFloat() < 0.7f) {
                    dropItem(level, event, new ItemStack(CurseoresModItems.IMMORTAL_CATALYST.get()));
                }
                break;
            case "mofus_better_end_:eye_guardian":
                if (level.random.nextFloat() < 0.7f) {
                    dropItem(level, event, new ItemStack(CurseoresModItems.CHAOTIC_CATALYST.get()));
                }
                break;
            case "dungeonnowloading:chaos_spawner":
                if (level.random.nextFloat() < 0.6f) {
                    dropItem(level, event, new ItemStack(CurseoresModItems.AWAKENED_CATALYST.get()));
                }
                break;
            case "eeeabsmobs:nameless_guardian":
                if (level.random.nextFloat() < 0.7f) {
                    dropItem(level, event, new ItemStack(CurseoresModItems.IMMORTAL_CATALYST.get()));
                }
                break;
            case "eeeabsmobs:immortal":
                if (level.random.nextFloat() < 0.7f) {
                    dropItem(level, event, new ItemStack(CurseoresModItems.CHAOTIC_CATALYST.get()));
                }
                break;
            case "mowziesmobs:frostmaw":
                if (level.random.nextFloat() < 0.5f) {
                    dropItem(level, event, new ItemStack(CurseoresModItems.ETHERNIUM_CATALYST.get()));
                }
                break;
            case "mowziesmobs:ferrous_wroughtnaut":
                if (level.random.nextFloat() < 0.5f) {
                    dropItem(level, event, new ItemStack(CurseoresModItems.ETHERNIUM_CATALYST.get()));
                }
                break;
            case "mowziesmobs:umvuthi":
                if (level.random.nextFloat() < 0.7f) {
                    dropItem(level, event, new ItemStack(CurseoresModItems.IMMORTAL_CATALYST.get()));
                }
                break;
            case "mowziesmobs:sculptor":
                if (level.random.nextFloat() < 0.7f) {
                    dropItem(level, event, new ItemStack(CurseoresModItems.CELESTIAL_CATALYST.get()));
                }
                break;
            case "iceandfire:cyclops":
                if (level.random.nextFloat() < 0.4f) {
                    dropItem(level, event, new ItemStack(CurseoresModItems.ETHERNIUM_CATALYST.get()));
                }
                break;
            case "iceandfire:sea_serpent":
                if (level.random.nextFloat() < 0.3f) {
                    dropItem(level, event, new ItemStack(CurseoresModItems.ETHERNIUM_CATALYST.get()));
                }
                break;
            case "iceandfire:hydra":
                if (level.random.nextFloat() < 0.7f) {
                    dropItem(level, event, new ItemStack(CurseoresModItems.IMMORTAL_CATALYST.get()));
                }
                break;
            case "iceandfire:gorgon":
                if (level.random.nextFloat() < 0.7f) {
                    dropItem(level, event, new ItemStack(CurseoresModItems.AWAKENED_CATALYST.get()));
                }
                break;
            case "iceandfire:myrmex_queen":
                if (level.random.nextFloat() < 0.7f) {
                    dropItem(level, event, new ItemStack(CurseoresModItems.CHAOTIC_CATALYST.get()));
                }
                break;
            case "born_in_chaos_v1:lord_pumpkinhead_head":
                if (level.random.nextFloat() < 0.7f) {
                    dropItem(level, event, new ItemStack(CurseoresModItems.CELESTIAL_CATALYST.get()));
                }
                break;
            case "born_in_chaos_v1:pumpkinhead":
                if (level.random.nextFloat() < 0.7f) {
                    dropItem(level, event, new ItemStack(CurseoresModItems.CHAOTIC_CATALYST.get()));
                }
                break;
            case "born_in_chaos_v1:nightmare_stalker":
                if (level.random.nextFloat() < 0.6f) {
                    dropItem(level, event, new ItemStack(CurseoresModItems.AWAKENED_CATALYST.get()));
                }
                break;
            case "born_in_chaos_v1:lifestealer":
                if (level.random.nextFloat() < 0.7f) {
                    dropItem(level, event, new ItemStack(CurseoresModItems.ETHERNIUM_CATALYST.get()));
                }
                break;
            case "born_in_chaos_v1:missioner":
                if (level.random.nextFloat() < 0.5f) {
                    dropItem(level, event, new ItemStack(CurseoresModItems.AWAKENED_CATALYST.get()));
                }
                break;
            case "born_in_chaos_v1:dire_hound_leader":
                if (level.random.nextFloat() < 0.4f) {
                    dropItem(level, event, new ItemStack(CurseoresModItems.ETHERNIUM_CATALYST.get()));
                }
                break;
            case "born_in_chaos_v1:supreme_bonescaller_stage_2":
                if (level.random.nextFloat() < 0.7f) {
                    dropItem(level, event, new ItemStack(CurseoresModItems.AWAKENED_CATALYST.get()));
                }
                break;
            case "born_in_chaos_v1:skeleton_thrasher":
                if (level.random.nextFloat() < 0.5f) {
                    dropItem(level, event, new ItemStack(CurseoresModItems.ETHERNIUM_CATALYST.get()));
                }
                break;
            case "botania:doppleganger":
                if (level.random.nextFloat() < 0.6f) {
                    dropItem(level, event, new ItemStack(CurseoresModItems.CELESTIAL_CATALYST.get()));
                }
                break;
            case "twilightforest:ur_ghast":
                if (level.random.nextFloat() < 0.7f) {
                    dropItem(level, event, new ItemStack(CurseoresModItems.CHAOTIC_CATALYST.get()));
                }
                break;
            case "twilightforest:hydra":
                if (level.random.nextFloat() < 0.5f) {
                    dropItem(level, event, new ItemStack(CurseoresModItems.IMMORTAL_CATALYST.get()));
                }
                break;
            case "twilightforest:snow_queen":
                if (level.random.nextFloat() < 0.5f) {
                    dropItem(level, event, new ItemStack(CurseoresModItems.AWAKENED_CATALYST.get()));
                }
                break;
            case "twilightforest:lich":
                if (level.random.nextFloat() < 0.3f) {
                    dropItem(level, event, new ItemStack(CurseoresModItems.ETHERNIUM_CATALYST.get()));
                }
                break;
            case "twilightforest:knight_phantom":
                if (level.random.nextFloat() < 0.7f) {
                    dropItem(level, event, new ItemStack(CurseoresModItems.ETHERNIUM_CATALYST.get()));
                }
                break;
            case "twilightforest:naga":
                if (level.random.nextFloat() < 0.2f) {
                    dropItem(level, event, new ItemStack(CurseoresModItems.ETHERNIUM_CATALYST.get()));
                }
                break;
            case "twilightforest:minoshroom":
                if (level.random.nextFloat() < 0.7f) {
                    dropItem(level, event, new ItemStack(CurseoresModItems.ETHERNIUM_CATALYST.get()));
                }
                break;
            case "twilightforest:alpha_yeti":
                if (level.random.nextFloat() < 0.2f) {
                    dropItem(level, event, new ItemStack(CurseoresModItems.ETHERNIUM_CATALYST.get()));
                }
                break;
        }
    }

    private static void dropItem(Level level, LivingDropsEvent event, ItemStack item) {
        ItemEntity drop = new ItemEntity(
                level,
                event.getEntity().getX(),
                event.getEntity().getY(),
                event.getEntity().getZ(),
                item
        );
        event.getDrops().add(drop);
    }
}
