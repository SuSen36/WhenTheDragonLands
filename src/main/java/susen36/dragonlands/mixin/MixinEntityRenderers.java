package susen36.dragonlands.mixin;

import com.google.common.collect.ImmutableMap;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.world.entity.EntityType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import susen36.dragonlands.client.renderer.EnderDragonRenderer;

import java.util.LinkedHashMap;
import java.util.Map;

@Mixin(EntityRenderers.class)
public abstract class MixinEntityRenderers {
	// Registration order must not drop the dragon model on resource reload. Keep compatible subclasses and other entries.
	@ModifyReturnValue(method = "createEntityRenderers", at = @At("RETURN"), require = 1)
	private static Map<EntityType<?>, EntityRenderer<?>> ensureDragonRenderer(Map<EntityType<?>, EntityRenderer<?>> renderers, EntityRendererProvider.Context context) {
		if (!(renderers.get(EntityType.ENDER_DRAGON) instanceof EnderDragonRenderer)) {
			Map<EntityType<?>, EntityRenderer<?>> patched = new LinkedHashMap<>(renderers);
			patched.put(EntityType.ENDER_DRAGON, new EnderDragonRenderer(context));
			renderers = ImmutableMap.copyOf(patched);
		}
		return renderers;
	}
}