package susen36.dragonlands.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.world.entity.EntityType;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Slice;

@Mixin(EntityType.class)
public abstract class MixinEntityType {
	@WrapOperation(method = "<clinit>",
			slice = @Slice(from = @At(value = "CONSTANT", args = "stringValue=ender_dragon"),
					to = @At(value = "FIELD", target = "Lnet/minecraft/world/entity/EntityType;ENDER_DRAGON:Lnet/minecraft/world/entity/EntityType;", opcode = Opcodes.PUTSTATIC)),
			at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/EntityType$Builder;sized(FF)Lnet/minecraft/world/entity/EntityType$Builder;"),
			require = 1, allow = 1)
	private static EntityType.Builder<?> sizeDragonBody(EntityType.Builder<?> builder, float width, float height, Operation<EntityType.Builder<?>> original) {
		return original.call(builder, 3.0F, 2.75F);
	}
}