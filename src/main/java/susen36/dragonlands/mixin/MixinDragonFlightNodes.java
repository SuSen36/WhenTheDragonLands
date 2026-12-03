package susen36.dragonlands.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.boss.enderdragon.EnderDragon;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.levelgen.feature.SpikeFeature;
import net.minecraft.world.level.pathfinder.Node;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.List;

@Mixin(EnderDragon.class)
public abstract class MixinDragonFlightNodes {
	@Shadow @Final private Node[] nodes;
	@Shadow @Final private int[] nodeAdjacency;
	@Unique private boolean flightEdgesChecked;

	// Move the middle ring before vanilla samples terrain height at each node's new X/Z.
	@ModifyExpressionValue(method = "findClosestNode()I", at = @At(value = "CONSTANT", args = "floatValue=40.0"), require = 2, allow = 2)
	private float middleFlightRadius(float radius) {
		EnderDragon dragon = (EnderDragon)(Object)this;
		return dragon.level().dimension() == Level.END ? 28.0F : radius;
	}

	@Inject(method = "findClosestNode()I", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/boss/enderdragon/EnderDragon;findClosestNode(DDD)I"), require = 1)
	private void checkFlightEdges(CallbackInfoReturnable<Integer> callback) {
		EnderDragon dragon = (EnderDragon)(Object)this;
		if (!this.flightEdgesChecked && dragon.level() instanceof ServerLevel level && level.dimension() == Level.END) {
			List<SpikeFeature.EndSpike> spikes = SpikeFeature.getSpikesForLevel(level);
			updateFlightEdges(this.nodes, this.nodeAdjacency, spikes, dragon.getBbWidth());
			this.flightEdgesChecked = true;
		}
	}

	@Unique
	private static void updateFlightEdges(Node[] nodes, int[] adjacency, List<SpikeFeature.EndSpike> spikes, float bodyWidth) {
		// Fork around the east and west spikes instead of crossing their centers.
		connectFlightNodes(adjacency, 12, 11);
		connectFlightNodes(adjacency, 12, 1);
		connectFlightNodes(adjacency, 16, 5);
		connectFlightNodes(adjacency, 16, 7);

		for (int from = 0; from < nodes.length; ++from) {
			for (int to = from + 1; to < nodes.length; ++to) {
				if ((adjacency[from] & (1 << to)) != 0) {
					for (SpikeFeature.EndSpike spike : spikes) {
						if (passesSpike(nodes[from], nodes[to], spike, bodyWidth)) {
							adjacency[from] &= ~(1 << to);
							adjacency[to] &= ~(1 << from);
							break;
						}
					}
				}
			}
		}
	}

	@Unique
	private static void connectFlightNodes(int[] adjacency, int from, int to) {
		adjacency[from] |= 1 << to;
		adjacency[to] |= 1 << from;
	}

	@Unique
	private static boolean passesSpike(Node from, Node to, SpikeFeature.EndSpike spike, float bodyWidth) {
		double dx = to.x - from.x;
		double dz = to.z - from.z;
		double cx = spike.getCenterX() + 0.5D - from.x;
		double cz = spike.getCenterZ() + 0.5D - from.z;
		double t = Mth.clamp((cx * dx + cz * dz) / (dx * dx + dz * dz), 0.0D, 1.0D);
		// Include the square cage footprint and leave room for the dragon to turn beside it.
		double clearance = Math.max(4, spike.getRadius() + 1) + bodyWidth + 1.0D;
		return Mth.square(cx - t * dx) + Mth.square(cz - t * dz) <= Mth.square(clearance);
	}
}