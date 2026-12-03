package susen36.dragonlands.client;

import net.minecraft.world.entity.EntityType;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import susen36.dragonlands.EpicDragonFight;
import susen36.dragonlands.client.model.EnderDragonModel;
import susen36.dragonlands.client.renderer.EnderDragonRenderer;

@Mod.EventBusSubscriber(modid = EpicDragonFight.MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ClientEventHandler {

	@SubscribeEvent
	public static void onRegisterRenderers(EntityRenderersEvent.RegisterRenderers event) {
		event.registerEntityRenderer(EntityType.ENDER_DRAGON, EnderDragonRenderer::new);
	}

	@SubscribeEvent
	public static void onRegisterLayerDefinitions(EntityRenderersEvent.RegisterLayerDefinitions event) {
		event.registerLayerDefinition(EnderDragonModel.DRAGON, EnderDragonModel::createBodyLayer);
	}
}