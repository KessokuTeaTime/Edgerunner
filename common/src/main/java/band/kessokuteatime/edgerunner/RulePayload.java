package band.kessokuteatime.edgerunner;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;

public record RulePayload(boolean enabled) implements CustomPacketPayload {
	public static final Type<RulePayload> TYPE = new Type<>(Edgerunner.ID);
	public static final StreamCodec<RegistryFriendlyByteBuf, RulePayload> CODEC =
			StreamCodec.composite(ByteBufCodecs.BOOL, RulePayload::enabled, RulePayload::new);

	@Override
	public Type<RulePayload> type() {
		return TYPE;
	}
}
