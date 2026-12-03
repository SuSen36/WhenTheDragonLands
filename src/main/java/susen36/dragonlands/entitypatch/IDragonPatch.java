package susen36.dragonlands.entitypatch;

import net.minecraft.util.Mth;
import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.boss.enderdragon.EnderDragon;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import susen36.dragonlands.client.anim.Animations;
import susen36.dragonlands.entitypatch.enderdragon.DragonFlyingPhase;
import susen36.dragonlands.entitypatch.enderdragon.PatchedPhases;

public interface IDragonPatch {

	@NotNull
	EnderDragon getOriginal();

	boolean isFlyingPhase();

	float getFlightHistoryWeight(float partialTick);

	void setFlyingPhase(boolean isFlying);

	boolean isInAction();

	void playAnimation(byte event, int actionTicks);


	void scheduleServerEvent(int event, int ticks);

	AnimationState getIdleAnimationState();

	AnimationState getWalkAnimationState();

	AnimationState getFlyAnimationState();

	AnimationState getAttack1AnimationState();

	AnimationState getAttack2AnimationState();

	AnimationState getLeftTailSweepAnimationState();

	AnimationState getRightTailSweepAnimationState();

	AnimationState getFireballAnimationState();

	AnimationState getFlyFireballAnimationState();

	AnimationState getGroundToFlyAnimationState();

	AnimationState getFlyToGroundAnimationState();

	default void rotateTo(Entity target, float limit, boolean partialSync) {
		EnderDragon dragon = this.getOriginal();
		double dx = target.getX() - dragon.getX();
		double dz = target.getZ() - dragon.getZ();
		if (dx != 0.0D || dz != 0.0D) {
			// The dragon's head points towards -Z at yaw zero, unlike Mob.lookAt.
			float targetYaw = (float)Math.toDegrees(Mth.atan2(dx, -dz));
			float yaw = Mth.approachDegrees(dragon.getYRot(), targetYaw, limit);
			if (partialSync) {
				dragon.yRotO = yaw;
				dragon.yHeadRotO = yaw;
				dragon.yBodyRotO = yaw;
			}
			dragon.setYRot(yaw);
			dragon.yHeadRot = yaw;
			dragon.yBodyRot = yaw;
		}
	}

	default double getAngleTo(Entity entityIn) {
		Vec3 a = this.getOriginal().getLookAngle().scale(-1.0D);
		Vec3 b = new Vec3(entityIn.getX() - this.getOriginal().getX(), entityIn.getY() - this.getOriginal().getY(), entityIn.getZ() - this.getOriginal().getZ()).normalize();
		double cosTheta = (a.x * b.x + a.y * b.y + a.z * b.z);

		return Math.toDegrees(Math.acos(cosTheta));
	}

	default double getAngleToHorizontal(Entity target) {
		EnderDragon dragon = this.getOriginal();
		double dx = target.getX() - dragon.getX();
		double dz = target.getZ() - dragon.getZ();
		// At yaw zero the dragon faces -Z. A vertically aligned target has no horizontal bearing.
		return dx == 0.0D && dz == 0.0D ? Double.NaN : Math.abs(Mth.wrapDegrees(Math.toDegrees(Mth.atan2(dx, -dz)) - dragon.getYRot()));
	}

	default void setAttakTargetSync(LivingEntity entityIn) {
		if (!this.getOriginal().level().isClientSide()) {
			this.getOriginal().setTarget(entityIn);
		}
	}

	default void takeOff() {
		EnderDragon dragon = this.getOriginal();
		dragon.setDeltaMovement(dragon.getDeltaMovement().add(0.0D, 0.4D, 0.0D));
		dragon.getPhaseManager().setPhase(PatchedPhases.FLYING);
		((DragonFlyingPhase)dragon.getPhaseManager().getCurrentPhase()).enableAirstrike();
		this.playAnimation(Animations.GROUND_TO_FLY_EVENT, Animations.GROUND_TO_FLY_TICKS);
	}
}