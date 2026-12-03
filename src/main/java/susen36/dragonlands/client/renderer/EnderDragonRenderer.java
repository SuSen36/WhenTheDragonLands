package susen36.dragonlands.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Matrix4f;
import com.mojang.math.Vector3f;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EndCrystalRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.entity.boss.enderdragon.EnderDragon;
import susen36.dragonlands.client.model.EnderDragonModel;
import susen36.dragonlands.client.renderer.layer.DragonDissolveLayer;
import susen36.dragonlands.client.renderer.layer.DragonEyesLayer;
import susen36.dragonlands.entitypatch.IDragonPatch;

public class EnderDragonRenderer extends LivingEntityRenderer<EnderDragon, EnderDragonModel> {
	private static final ResourceLocation DRAGON_LOCATION = new ResourceLocation("textures/entity/enderdragon/dragon.png");
	private static final RenderType DECAL = RenderType.entityDecal(DRAGON_LOCATION);
	private static final float HALF_SQRT_3 = Mth.sqrt(3.0F) / 2.0F;
	private final DragonDissolveLayer dissolveLayer;

	public EnderDragonRenderer(EntityRendererProvider.Context context) {
		super(context, new EnderDragonModel(context.bakeLayer(EnderDragonModel.DRAGON)), 1.0F);
		this.dissolveLayer = new DragonDissolveLayer(this);
		this.addLayer(new DragonEyesLayer(this));
	}

	@Override
	protected void setupRotations(EnderDragon dragon, PoseStack poseStack, float ageInTicks, float bodyYaw, float partialTicks) {
		float weight = dragon instanceof IDragonPatch patch ? patch.getFlightHistoryWeight(partialTicks) : 0.0F;
		if (weight > 0.0F) {
			float yaw = (float)dragon.getLatencyPos(7, partialTicks)[0];
			float rise = (float)(dragon.getLatencyPos(5, partialTicks)[1] - dragon.getLatencyPos(10, partialTicks)[1]);
			poseStack.mulPose(Vector3f.YP.rotationDegrees(180.0F - Mth.rotLerp(weight, bodyYaw, yaw)));
			// The baked root has a half-turn relative to vanilla, reversing the renderer's pitch axis.
			poseStack.mulPose(Vector3f.XP.rotationDegrees(-rise * 10.0F * weight));
		} else {
			poseStack.mulPose(Vector3f.YP.rotationDegrees(180.0F - bodyYaw));
		}
	}

	@Override
	public void render(EnderDragon dragon, float yaw, float partialTicks, PoseStack poseStack, MultiBufferSource buffer, int packedLight) {
		if (dragon.dragonDeathTime > 0) {
			this.renderDyingDragon(dragon, partialTicks, poseStack, buffer, packedLight);
		} else {
			super.render(dragon, yaw, partialTicks, poseStack, buffer, packedLight);
		}
		EndCrystal crystal = dragon.nearestCrystal;
		if (crystal != null) {
			float dx = (float)(crystal.getX() - Mth.lerp(partialTicks, dragon.xo, dragon.getX()));
			float dy = (float)(crystal.getY() - Mth.lerp(partialTicks, dragon.yo, dragon.getY()));
			float dz = (float)(crystal.getZ() - Mth.lerp(partialTicks, dragon.zo, dragon.getZ()));
			net.minecraft.client.renderer.entity.EnderDragonRenderer.renderCrystalBeams(dx, dy + EndCrystalRenderer.getY(crystal, partialTicks), dz,
					partialTicks, dragon.tickCount, poseStack, buffer, packedLight);
		}
	}

	private void renderDyingDragon(EnderDragon dragon, float partialTicks, PoseStack poseStack, MultiBufferSource buffer, int packedLight) {
		float age = dragon.tickCount + partialTicks;
		float bodyYaw = Mth.rotLerp(partialTicks, dragon.yBodyRotO, dragon.yBodyRot);
		poseStack.pushPose();
		this.setupRotations(dragon, poseStack, age, bodyYaw, partialTicks);
		poseStack.scale(-1.0F, -1.0F, 1.0F);
		poseStack.translate(0.0D, -1.501F, 0.0D);
		this.model.prepareMobModel(dragon, 0.0F, 0.0F, partialTicks);
		this.model.setupAnim(dragon, 0.0F, 0.0F, age, 0.0F, 0.0F);

		// The dissolve mask must write depth before the depth-matched body pass.
		this.dissolveLayer.render(poseStack, buffer, packedLight, dragon, 0.0F, 0.0F, partialTicks, age, 0.0F, 0.0F);
		this.model.renderToBuffer(poseStack, buffer.getBuffer(DECAL), packedLight, OverlayTexture.pack(0.0F, dragon.hurtTime > 0), 1, 1, 1, 1);
		for (RenderLayer<EnderDragon, EnderDragonModel> layer : this.layers) {
			layer.render(poseStack, buffer, packedLight, dragon, 0.0F, 0.0F, partialTicks, age, 0.0F, 0.0F);
		}
		renderDeathRays(dragon, partialTicks, poseStack, buffer);
		poseStack.popPose();
	}

	private static void renderDeathRays(EnderDragon dragon, float partialTicks, PoseStack poseStack, MultiBufferSource buffer) {
		float f5 = ((float)dragon.dragonDeathTime + partialTicks) / 200.0F;
		float f7 = Mth.clamp((f5 - 0.8F) / 0.2F, 0.0F, 1.0F);
		RandomSource random = RandomSource.create(432L);
		VertexConsumer vertexconsumer2 = buffer.getBuffer(RenderType.lightning());
		poseStack.pushPose();
		poseStack.translate(0.0F, -1.0F, -2.0F);

		for(int i = 0; (float)i < (f5 + f5 * f5) / 2.0F * 60.0F; ++i) {
			poseStack.mulPose(Vector3f.XP.rotationDegrees(random.nextFloat() * 360.0F));
			poseStack.mulPose(Vector3f.YP.rotationDegrees(random.nextFloat() * 360.0F));
			poseStack.mulPose(Vector3f.ZP.rotationDegrees(random.nextFloat() * 360.0F));
			poseStack.mulPose(Vector3f.XP.rotationDegrees(random.nextFloat() * 360.0F));
			poseStack.mulPose(Vector3f.YP.rotationDegrees(random.nextFloat() * 360.0F));
			poseStack.mulPose(Vector3f.ZP.rotationDegrees(random.nextFloat() * 360.0F + f5 * 90.0F));
			float f3 = random.nextFloat() * 20.0F + 5.0F + f7 * 10.0F;
			float f4 = random.nextFloat() * 2.0F + 1.0F + f7 * 2.0F;
			Matrix4f matrix4f = poseStack.last().pose();
			int j = (int)(255.0F * (1.0F - f7));
			vertex01(vertexconsumer2, matrix4f, j);
			vertex2(vertexconsumer2, matrix4f, f3, f4);
			vertex3(vertexconsumer2, matrix4f, f3, f4);
			vertex01(vertexconsumer2, matrix4f, j);
			vertex3(vertexconsumer2, matrix4f, f3, f4);
			vertex4(vertexconsumer2, matrix4f, f3, f4);
			vertex01(vertexconsumer2, matrix4f, j);
			vertex4(vertexconsumer2, matrix4f, f3, f4);
			vertex2(vertexconsumer2, matrix4f, f3, f4);
		}
		poseStack.popPose();
	}

	private static void vertex01(VertexConsumer vertexConsumer, Matrix4f matrix4f, int alpha) {
		vertexConsumer.vertex(matrix4f, 0.0F, 0.0F, 0.0F).color(255, 255, 255, alpha).endVertex();
	}

	private static void vertex2(VertexConsumer vertexConsumer, Matrix4f matrix4f, float height, float radius) {
		vertexConsumer.vertex(matrix4f, -HALF_SQRT_3 * radius, height, -0.5F * radius).color(255, 0, 255, 0).endVertex();
	}

	private static void vertex3(VertexConsumer vertexConsumer, Matrix4f matrix4f, float height, float radius) {
		vertexConsumer.vertex(matrix4f, HALF_SQRT_3 * radius, height, -0.5F * radius).color(255, 0, 255, 0).endVertex();
	}

	private static void vertex4(VertexConsumer vertexConsumer, Matrix4f matrix4f, float height, float radius) {
		vertexConsumer.vertex(matrix4f, 0.0F, height, radius).color(255, 0, 255, 0).endVertex();
	}

	@Override
	protected boolean shouldShowName(EnderDragon dragon) {
		return false;
	}

	@Override
	public ResourceLocation getTextureLocation(EnderDragon dragon) {
		return DRAGON_LOCATION;
	}
}