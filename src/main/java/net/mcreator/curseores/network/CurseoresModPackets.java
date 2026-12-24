package net.mcreator.curseores.network;

import net.mcreator.curseores.CurseoresMod;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.network.NetworkDirection;
import net.minecraftforge.network.NetworkRegistry;
import net.minecraftforge.network.simple.SimpleChannel;

public class CurseoresModPackets {
	private static final String PROTOCOL_VERSION = "1";
	public static final SimpleChannel CHANNEL = NetworkRegistry.newSimpleChannel(
			ResourceLocation.fromNamespaceAndPath(CurseoresMod.MODID, "main_channel"),
			() -> PROTOCOL_VERSION,
			PROTOCOL_VERSION::equals,
			PROTOCOL_VERSION::equals
	);

	private static int packetId = 0;
	private static boolean registered = false;

	private static int id() {
		return packetId++;
	}

	public static void register() {
		if (registered) {
			return;
		}
		registered = true;

		CHANNEL.messageBuilder(EngineeringWorktableTransferPacket.class, id(), NetworkDirection.PLAY_TO_SERVER)
				.encoder(EngineeringWorktableTransferPacket::encode)
				.decoder(EngineeringWorktableTransferPacket::decode)
				.consumerMainThread(EngineeringWorktableTransferPacket::handle)
				.add();

		// Ez hiányzott: enélkül a Cursed Table csomagot a szerver nem ismeri, és sosem fut le.
		CHANNEL.messageBuilder(CursedTableAutoCraftPacket.class, id(), NetworkDirection.PLAY_TO_SERVER)
				.encoder(CursedTableAutoCraftPacket::encode)
				.decoder(CursedTableAutoCraftPacket::decode)
				.consumerMainThread(CursedTableAutoCraftPacket::handle)
				.add();
	}
}
