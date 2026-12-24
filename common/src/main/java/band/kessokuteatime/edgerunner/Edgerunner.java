package band.kessokuteatime.edgerunner;

import com.mojang.brigadier.arguments.BoolArgumentType;
import com.mojang.serialization.Codec;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.flag.FeatureFlagSet;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.gamerules.GameRule;
import net.minecraft.world.level.gamerules.GameRuleCategory;
import net.minecraft.world.level.gamerules.GameRuleType;
import net.minecraft.world.level.gamerules.GameRuleTypeVisitor;

import java.util.function.BiConsumer;

public final class Edgerunner {
	public static final Identifier ID = Identifier.fromNamespaceAndPath("edgerunner", "enabled");
	public static final GameRule<Boolean> RULE = new GameRule<>(
			GameRuleCategory.PLAYER, GameRuleType.BOOL, BoolArgumentType.bool(),
			GameRuleTypeVisitor::visitBoolean, Codec.BOOL, value -> value ? 1 : 0,
			false, FeatureFlagSet.of()
	);
	public static BiConsumer<ServerPlayer, RulePayload> send;
	public static boolean clientEnabled;

	private Edgerunner() {
	}

	public static boolean enabled(Level level) {
		return level instanceof ServerLevel server ? server.getGameRules().get(RULE) : clientEnabled;
	}
}
