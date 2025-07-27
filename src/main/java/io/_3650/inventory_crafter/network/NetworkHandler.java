package io._3650.inventory_crafter.network;

import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.neoforged.neoforge.client.network.ClientPacketDistributor;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;

public class NetworkHandler {

	public static void register(RegisterPayloadHandlersEvent event) {
		System.out.println("InventoryCrafter: Registering network packets");
		PayloadRegistrar registrar = event.registrar("1");
		registrar.playToServer(
			InventoryCrafterPacket.TYPE,
			InventoryCrafterPacket.STREAM_CODEC,
			InventoryCrafterPacket::handle
		);
		System.out.println("InventoryCrafter: Network packets registered successfully");
	}
	
	public static void sendToServer(CustomPacketPayload payload) {
		ClientPacketDistributor.sendToServer(payload);
	}
	
}