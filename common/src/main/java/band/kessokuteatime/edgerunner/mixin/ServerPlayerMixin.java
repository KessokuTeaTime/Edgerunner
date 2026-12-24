package band.kessokuteatime.edgerunner.mixin;

import band.kessokuteatime.edgerunner.Edgerunner;
import band.kessokuteatime.edgerunner.RulePayload;
import net.minecraft.server.level.ServerPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ServerPlayer.class)
public abstract class ServerPlayerMixin {
	@Unique
	private Boolean edgerunner$lastSent;

	@Inject(method = "tick", at = @At("HEAD"))
	private void edgerunner$syncRule(CallbackInfo callback) {
		ServerPlayer player = (ServerPlayer) (Object) this;
		boolean enabled = Edgerunner.enabled(player.level());
		if (this.edgerunner$lastSent == null || this.edgerunner$lastSent != enabled) {
			Edgerunner.send.accept(player, new RulePayload(enabled));
			this.edgerunner$lastSent = enabled;
		}
	}
}
