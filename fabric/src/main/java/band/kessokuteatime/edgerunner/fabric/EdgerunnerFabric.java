package band.kessokuteatime.edgerunner.fabric;

import band.kessokuteatime.edgerunner.Edgerunner;
import band.kessokuteatime.edgerunner.RulePayload;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;

public final class EdgerunnerFabric implements ModInitializer {
	@Override
	public void onInitialize() {
		Registry.register(BuiltInRegistries.GAME_RULE, Edgerunner.ID, Edgerunner.RULE);
		PayloadTypeRegistry.clientboundPlay().register(RulePayload.TYPE, RulePayload.CODEC);
		Edgerunner.send = (player, packet) -> {
			if (ServerPlayNetworking.canSend(player, RulePayload.TYPE)) {
				ServerPlayNetworking.send(player, packet);
			}
		};
	}
}
