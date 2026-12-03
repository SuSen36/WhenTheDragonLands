package susen36.dragonlands.client.renderer.layer;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.boss.enderdragon.EnderDragon;
import susen36.dragonlands.client.model.EnderDragonModel;

public final class DragonDissolveLayer extends RenderLayer<EnderDragon, EnderDragonModel> {
	private static final RenderType EXPLODING = RenderType.dragonExplosionAlpha(new ResourceLocation("textures/entity/enderdragon/dragon_exploding.png"));

	public DragonDissolveLayer(RenderLayerParent<EnderDragon, EnderDragonModel> renderer) {
		super(renderer);
	}

	@Override
	public void render(PoseStack poseStack, MultiBufferSource buffer, int packedLight, EnderDragon dragon, float limbSwing, float limbAmount,
			float partialTicks, float ageInTicks, float headYaw, float headPitch) {
		if (dragon.dragonDeathTime > 0) {
			EnderDragonModel model = this.getParentModel();
			model.renderToBuffer(poseStack, buffer.getBuffer(EXPLODING), packedLight, OverlayTexture.NO_OVERLAY, 1, 1, 1, dragon.dragonDeathTime / 200.0F);
		}
	}
}
