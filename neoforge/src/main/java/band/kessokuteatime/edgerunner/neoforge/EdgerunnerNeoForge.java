package band.kessokuteatime.edgerunner.neoforge;

import band.kessokuteatime.edgerunner.Edgerunner;
import band.kessokuteatime.edgerunner.RulePayload;
import net.minecraft.core.registries.Registries;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.registries.RegisterEvent;

@Mod("edgerunner")
public final class EdgerunnerNeoForge {
	public EdgerunnerNeoForge(IEventBus bus) {
		bus.addListener(EdgerunnerNeoForge::register);
		bus.addListener(EdgerunnerNeoForge::registerPayload);
		Edgerunner.send = PacketDistributor::sendToPlayer;
	}

	private static void register(RegisterEvent event) {
		event.register(Registries.GAME_RULE, Edgerunner.ID, () -> Edgerunner.RULE);
	}

	private static void registerPayload(RegisterPayloadHandlersEvent event) {
		event.registrar("1").playToClient(RulePayload.TYPE, RulePayload.CODEC,
				(packet, context) -> Edgerunner.clientEnabled = packet.enabled());
	}
}
