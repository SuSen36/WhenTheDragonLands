package susen36.dragonlands.client.renderer.layer;

import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.EyesLayer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.boss.enderdragon.EnderDragon;
import susen36.dragonlands.client.model.EnderDragonModel;

public final class DragonEyesLayer extends EyesLayer<EnderDragon, EnderDragonModel> {
	private static final RenderType EYES = RenderType.eyes(new ResourceLocation("textures/entity/enderdragon/dragon_eyes.png"));

	public DragonEyesLayer(RenderLayerParent<EnderDragon, EnderDragonModel> renderer) {
		super(renderer);
	}

	@Override
	public RenderType renderType() {
		return EYES;
	}
}
