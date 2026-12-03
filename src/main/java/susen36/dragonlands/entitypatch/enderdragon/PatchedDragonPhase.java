package susen36.dragonlands.entitypatch.enderdragon;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.boss.enderdragon.EnderDragon;
import net.minecraft.world.entity.boss.enderdragon.phases.AbstractDragonPhaseInstance;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.feature.EndPodiumFeature;
import susen36.dragonlands.entitypatch.IDragonPatch;

import javax.annotation.Nullable;

public abstract class PatchedDragonPhase extends AbstractDragonPhaseInstance {
	protected final IDragonPatch dragonpatch;
	
	public PatchedDragonPhase(EnderDragon dragon) {
		super(dragon);
		this.dragonpatch = dragon instanceof IDragonPatch patch ? patch : null;
	}
	
	protected static boolean isValidTarget(LivingEntity entity) {
		return entity != null && entity.canBeSeenAsEnemy();
	}

	protected boolean isInEndSpikes(LivingEntity entity) {
		BlockPos blockpos = entity.level().getHeightmapPos(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, EndPodiumFeature.getLocation(this.dragon.getFightOrigin()));
		double dx = entity.getX() - blockpos.getX();
		double dz = entity.getZ() - blockpos.getZ();
		return dx * dx + dz * dz < 2000.0D && Math.abs(entity.getY() - blockpos.getY()) <= 10.0D;
	}

	protected boolean isInBattleRange(LivingEntity entity) {
		BlockPos blockpos = entity.level().getHeightmapPos(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, EndPodiumFeature.getLocation(this.dragon.getFightOrigin()));
		double dx = entity.getX() - blockpos.getX();
		double dz = entity.getZ() - blockpos.getZ();
		return dx * dx + dz * dz < 3000.0D && Math.abs(entity.getY() - blockpos.getY()) <= 40.0D;
	}

	protected boolean isWithinAltarVerticalRange(LivingEntity entity) {
		BlockPos blockpos = entity.level().getHeightmapPos(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, EndPodiumFeature.getLocation(this.dragon.getFightOrigin()));
		double yDiff = entity.getY() - blockpos.getY();
		return yDiff <= 12.0D;
	}
	
	@Nullable
	protected LivingEntity getSelectedTarget() {
		LivingEntity target = this.dragon.getTarget();
		if (isValidTarget(target)) {
			return target;
		}
		return null;
	}
}