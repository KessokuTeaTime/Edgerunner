package band.kessokuteatime.edgerunner.mixin;

import band.kessokuteatime.edgerunner.Edgerunner;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import java.util.Optional;

@Mixin(Entity.class)
public abstract class EntityMixin {
	@WrapOperation(method = "checkSupportingBlock", at = @At(value = "INVOKE",
			target = "Lnet/minecraft/world/level/Level;findSupportingBlock(Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/phys/AABB;)Ljava/util/Optional;"))
	private Optional<BlockPos> edgerunner$support(Level level, Entity entity, AABB box,
			Operation<Optional<BlockPos>> original) {
		return Edgerunner.enabled(level)
				? Optional.of(BlockPos.containing(entity.getX(), box.minY, entity.getZ()))
				: original.call(level, entity, box);
	}
}
