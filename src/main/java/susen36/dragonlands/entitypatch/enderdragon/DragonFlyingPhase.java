package susen36.dragonlands.entitypatch.enderdragon;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Vec3i;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.boss.enderdragon.EnderDragon;
import net.minecraft.world.entity.boss.enderdragon.phases.EnderDragonPhase;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.feature.EndPodiumFeature;
import net.minecraft.world.level.pathfinder.Path;
import net.minecraft.world.phys.Vec3;

import susen36.dragonlands.client.anim.Animations;
import susen36.dragonlands.entitypatch.ai.DragonPatrolNavigation;

import javax.annotation.Nullable;

public class DragonFlyingPhase extends PatchedDragonPhase {
	
	private DragonPatrolNavigation patrolNavigation;
	private Vec3 steeringTarget;
	private Path currentPath;
	private Vec3 targetLocation;
	private boolean clockwise;
	private boolean executeAirstrike;
	private int nextFireballTick;
	private int mobileActionUntil;
	
	public DragonFlyingPhase(EnderDragon p_31230_) {
		super(p_31230_);
	}
	
	@Override
	public EnderDragonPhase<DragonFlyingPhase> getPhase() {
		return PatchedPhases.FLYING;
	}
	
	@Override
	public void doServerTick() {
		LivingEntity target = this.getSelectedTarget();
		if (!this.dragonpatch.isInAction() && this.dragon.tickCount >= this.nextFireballTick && target != null) {
			double distance = this.dragon.distanceToSqr(target);
			if (distance >= 225.0D && distance < 4096.0D && this.dragon.hasLineOfSight(target)
					&& this.dragonpatch.getAngleToHorizontal(target) < 20.0D) {
				this.mobileActionUntil = this.dragon.tickCount + Animations.FLY_FIREBALL_TICKS;
				this.nextFireballTick = this.dragon.tickCount + 120;
				this.dragonpatch.playAnimation(Animations.FLY_FIREBALL_EVENT, Animations.FLY_FIREBALL_TICKS);
				this.dragonpatch.scheduleServerEvent(Animations.SERVER_FLY_FIREBALL, Animations.FLY_FIREBALL_SPAWN_TICKS + 1);
			}
		}
		double d0 = this.targetLocation == null ? 0.0D : this.targetLocation.distanceToSqr(this.dragon.getX(), this.dragon.getY(), this.dragon.getZ());
		
		if (d0 < 100.0D || d0 > 22500.0D) {
			if (!this.dragonpatch.isInAction() && this.currentPath != null && this.currentPath.isDone()) {
				this.selectNextPhase();
			}
			if (this.dragon.getPhaseManager().getCurrentPhase() == this) {
				this.updatePatrolPath();
			}
		}
		if (this.dragon.getPhaseManager().getCurrentPhase() == this && this.targetLocation != null
				&& (!this.dragonpatch.isInAction() || this.dragon.tickCount < this.mobileActionUntil)) {
			if (this.patrolNavigation == null) {
				this.patrolNavigation = new DragonPatrolNavigation(this.dragon);
			}
			this.steeringTarget = this.patrolNavigation.tickFlight(this.targetLocation);
		} else {
			this.steeringTarget = null;
		}
	}
	
	@Override
	public void begin() {
		this.currentPath = null;
		this.targetLocation = null;
	}
	
	@Override
	public void end() {
		if (this.patrolNavigation != null) {
			this.patrolNavigation.resetPatrol();
		}
		this.steeringTarget = null;
	}

	@Nullable
	@Override
	public Vec3 getFlyTargetLocation() {
		if (this.dragonpatch.isInAction() && this.dragon.tickCount >= this.mobileActionUntil) {
			return null;
		}
		return this.steeringTarget;
	}
	
	public void enableAirstrike() {
		this.executeAirstrike = false;
		this.mobileActionUntil = this.dragon.tickCount + Animations.GROUND_TO_FLY_TICKS;
	}

	private void selectNextPhase() {
		int crystalsAlive = this.dragon.getDragonFight() != null ? this.dragon.getDragonFight().getCrystalsAlive() : 0;
		LivingEntity target = this.getSelectedTarget();
		if (target != null && isInEndSpikes(target) && !target.onGround()) {
			if (this.dragon.getRandom().nextInt(crystalsAlive / 2 + 2) == 0) {
				this.dragon.getPhaseManager().setPhase(PatchedPhases.LANDING);
			}
		} else if (target != null) {
			BlockPos blockpos = this.dragon.level().getHeightmapPos(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, EndPodiumFeature.getLocation(this.dragon.getFightOrigin()));
			if (!isWithinAltarVerticalRange(target) && !this.executeAirstrike && (this.dragon.getRandom().nextInt(Mth.abs((int) (blockpos.distToCenterSqr(target.position()) / 512.0D)) + 2) == 0 || this.dragon.getRandom().nextFloat() < 0.05F + crystalsAlive * crystalsAlive * 0.007F)) {
				if (isInEndSpikes(target)) {
					this.executeAirstrike = true;
				}
				this.dragonpatch.setAttakTargetSync(target);
				this.dragon.getPhaseManager().setPhase(PatchedPhases.CHARGE);
				this.dragon.getPhaseManager().getPhase(PatchedPhases.CHARGE).setTarget(target.position());
			} else if (isWithinAltarVerticalRange(target) && !this.executeAirstrike && this.dragon.getRandom().nextFloat() > crystalsAlive * 0.15F) {
				if (isInEndSpikes(target)) {
					this.executeAirstrike = true;
				}
				this.dragonpatch.setAttakTargetSync(target);
				this.dragon.getPhaseManager().setPhase(PatchedPhases.AIRSTRIKE);
			}
		}
	}

	private void updatePatrolPath() {
		if (this.currentPath == null || this.currentPath.isDone()) {
			int start = this.dragon.findClosestNode();
			int next = start;
			if (this.dragon.getRandom().nextInt(8) == 0) {
				this.clockwise = !this.clockwise;
				next += 6;
			}
			next += this.clockwise ? 1 : -1;
			if (this.dragon.getDragonFight() != null && this.dragon.getDragonFight().getCrystalsAlive() > 0) {
				next = Mth.positiveModulo(next, 12);
			} else {
				next = 12 + Mth.positiveModulo(next - 12, 8);
			}

			this.currentPath = this.dragon.findPath(start, next, null);
			if (this.currentPath != null) {
				this.currentPath.advance();
			}
		}

		if (this.currentPath != null && !this.currentPath.isDone()) {
			Vec3i node = this.currentPath.getNextNodePos();
			this.currentPath.advance();
			float altitude = node.getY() + this.dragon.getRandom().nextFloat() * 20.0F;
			this.targetLocation = new Vec3(node.getX(), altitude, node.getZ());
		}
	}

}