package band.kessokuteatime.edgerunner.fabric;

import band.kessokuteatime.edgerunner.Edgerunner;
import band.kessokuteatime.edgerunner.RulePayload;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;

public final class EdgerunnerClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		ClientPlayNetworking.registerGlobalReceiver(RulePayload.TYPE,
				(packet, context) -> Edgerunner.clientEnabled = packet.enabled());
		ClientPlayConnectionEvents.DISCONNECT.register((handler, client) -> Edgerunner.clientEnabled = false);
	}
}
