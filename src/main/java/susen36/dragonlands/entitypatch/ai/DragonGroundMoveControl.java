package susen36.dragonlands.entitypatch.ai;

import net.minecraft.util.Mth;
import net.minecraft.world.entity.ai.control.MoveControl;
import net.minecraft.world.entity.boss.enderdragon.EnderDragon;
import susen36.dragonlands.entitypatch.enderdragon.DragonGroundBattlePhase;

public final class DragonGroundMoveControl extends MoveControl {
	private final EnderDragon dragon;
	private boolean followingGroundPath;
	private boolean facingWaypoint;

	public DragonGroundMoveControl(EnderDragon dragon) {
		super(dragon);
		this.dragon = dragon;
	}

	@Override
	public void tick() {
		boolean hasPath = this.dragon.getNavigation().isInProgress();
		boolean following = hasPath && this.dragon.getPhaseManager().getCurrentPhase() instanceof DragonGroundBattlePhase battle
				&& battle.isFollowingChasePath();
		if (!following && (this.followingGroundPath || hasPath)) {
			// A delayed vanilla repath can finish after the attack or takeoff has already cancelled the chase.
			this.dragon.getNavigation().stop();
			this.operation = Operation.WAIT;
		}
		this.followingGroundPath = following;
		boolean step = this.hasWanted() || this.operation == Operation.JUMPING;
		super.tick();
		if (following && step && this.dragon.zza != 0.0F) {
			// The dragon walks toward local -Z. Keep vanilla waypoint, speed and jump selection.
			this.dragon.setZza(this.facingWaypoint ? -1.0F : 0.0F);
		}
	}

	@Override
	protected float rotlerp(float current, float wanted, float limit) {
		float yaw;
		if (this.followingGroundPath) {
			float dragonYaw = wanted + 180.0F;
			yaw = Mth.approachDegrees(current, dragonYaw, 6.0F);
			this.facingWaypoint = Mth.abs(Mth.wrapDegrees(dragonYaw - yaw)) < 20.0F;
		} else {
			yaw = super.rotlerp(current, wanted, limit);
		}
		return yaw;
	}
}
