package susen36.dragonlands.entitypatch.enderdragon;

import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySelector;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.boss.EnderDragonPart;
import net.minecraft.world.entity.boss.enderdragon.EnderDragon;
import net.minecraft.world.entity.boss.enderdragon.phases.DragonPhaseInstance;
import net.minecraft.world.entity.boss.enderdragon.phases.EnderDragonPhase;
import net.minecraft.world.phys.Vec3;
import susen36.dragonlands.client.anim.Animations;
import susen36.dragonlands.entitypatch.IDragonPatch;
import susen36.dragonlands.entitypatch.ai.CombatBehaviors;
import susen36.dragonlands.entitypatch.ai.DragonCombatBehaviors;
import susen36.dragonlands.entitypatch.animation.DragonTailTrajectory.Sweep;
import susen36.dragonlands.entitypatch.animation.DragonTailTrajectory.Transform;
import susen36.dragonlands.entitypatch.animation.GroundTailSweep;

import java.util.List;

public class DragonGroundBattlePhase extends PatchedDragonPhase {
	private static final int GROUND_BATTLE_MAX_TICKS = 600;
	
	private GroundTailSweep tailSweep;
	private LivingEntity chaseTarget;
	private Vec3 lastChasePosition;
	private int nextPathCheck;
	private int aggroCounter;
	private int noPathWarningCounter;
	private int groundBattleTickCounter;
	CombatBehaviors<IDragonPatch> combatBehaviors;
	
	public DragonGroundBattlePhase(EnderDragon dragon) {
		super(dragon);
		
		if (!dragon.level().isClientSide()) {
			this.combatBehaviors = DragonCombatBehaviors.ENDER_DRAGON.build(this.dragonpatch);
		}
	}
	
	@Override
	public void begin() {
		int crystalsAlive = this.dragon.getDragonFight() != null ? this.dragon.getDragonFight().getCrystalsAlive() : 0;
		int crystalsDestroyed = 10 - crystalsAlive;
		this.groundBattleTickCounter = GROUND_BATTLE_MAX_TICKS + crystalsDestroyed * 120;
	}
	
	@Override
	public void doServerTick() {
		boolean pursuing = false;
		if (this.groundBattleTickCounter > 0) {
			--this.groundBattleTickCounter;
		}
		
		LivingEntity target = this.dragon.getTarget();
		if (isValidTarget(target) && isInEndSpikes(target)) {
			boolean isInAction = this.dragonpatch.isInAction();
			this.combatBehaviors.tick();
			--this.aggroCounter;

			if (this.combatBehaviors.hasActivatedMove()) {
				if (!isInAction) {
					CombatBehaviors.Behavior<IDragonPatch> result = this.combatBehaviors.tryProceed();

					if (result != null) {
						result.execute(this.dragonpatch);
					}
				}
			} else if (!isInAction) {
				CombatBehaviors.Behavior<IDragonPatch> result = this.combatBehaviors.selectRandomBehaviorSeries();

				if (result != null) {
					result.execute(this.dragonpatch);
				} else {
					pursuing = true;
					this.chase(target);
				}
			} else if (this.aggroCounter < 0) {
				this.aggroCounter = 200;
				this.searchNearestTarget();
			}
		} else {
			this.searchNearestTarget();
			if ((target == null || !isInEndSpikes(target)) && !this.dragonpatch.isInAction()) {
				this.dragon.getPhaseManager().setPhase(PatchedPhases.GROUND_IDLE);
			}
		}
		if (!pursuing) {
			this.stopChasing();
		}
	}
	
	@Override
	public void end() {
		this.stopChasing();
		this.tailSweep = null;
		super.end();
	}

	public boolean isFollowingChasePath() {
		return this.chaseTarget != null && this.lastChasePosition != null;
	}

	public void onServerAction(byte event) {
		this.tailSweep = null;
		if (event == Animations.LEFT_TAIL_SWEEP_EVENT || event == Animations.RIGHT_TAIL_SWEEP_EVENT) {
			Sweep side = event == Animations.LEFT_TAIL_SWEEP_EVENT ? Sweep.LEFT : Sweep.RIGHT;
			this.tailSweep = new GroundTailSweep(side, this.dragon.level().getGameTime(), this.tailPose());
		}
	}

	private Transform tailPose() {
		return new Transform(this.dragon.getX(), this.dragon.getY(), this.dragon.getZ(), this.dragon.yBodyRot);
	}

	public GroundTailSweep getTailSweep() {
		return this.tailSweep;
	}

	public void tickServerTailSweep() {
		GroundTailSweep attack = this.tailSweep;
		if (attack != null) {
			if (!this.canContinueSweep()) {
				this.tailSweep = null;
			} else {
				attack.advance(this.dragon.level().getGameTime(), this.tailPose());
				if (attack.finished()) {
					this.tailSweep = null;
				}
			}
		}
	}

	/** Called on the server after both lower-tail parts have their animated positions for this tick. */
	public void hitWithTailPart(GroundTailSweep attack, EnderDragonPart part) {
		if (this.tailSweep == attack && attack.isStriking() && this.canContinueSweep()) {
			for (Entity entity : this.dragon.level().getEntities(this.dragon, part.getBoundingBox().inflate(2.5D), EntitySelector.NO_CREATIVE_OR_SPECTATOR)) {
				if (this.tailSweep != attack || !this.canContinueSweep()) {
					break;
				}
				if (entity instanceof LivingEntity living && living.isAlive() && !living.isRemoved()
						&& !this.dragon.isAlliedTo(living) && this.dragon.canAttack(living) && attack.markContact(living.getUUID())) {
					List<Entity> hit = List.of(living);
					this.dragon.knockBack(hit);
					this.dragon.hurt(hit);
				}
			}
		}
	}

	private boolean canContinueSweep() {
		return this.dragon.isAlive() && !this.dragon.isRemoved() && !this.dragon.isNoAi()
				&& !this.dragonpatch.isFlyingPhase() && this.dragonpatch.isInAction();
	}

	@Override
	public float onHurt(DamageSource damagesource, float amount) {
		return super.onHurt(damagesource, amount * 0.8F);
	}
	
	private void chase(LivingEntity target) {
		PathNavigation navigation = this.dragon.getNavigation();
		if (target != this.chaseTarget) {
			this.stopChasing();
			this.chaseTarget = target;
		}

		if (this.dragon.distanceToSqr(target) <= 16.0D && this.dragon.hasLineOfSight(target)) {
			navigation.stop();
			this.lastChasePosition = null;
			this.noPathWarningCounter = 0;
			this.dragonpatch.rotateTo(target, 6.0F, false);
		} else if (this.dragon.onGround() && this.dragon.tickCount >= this.nextPathCheck) {
			this.nextPathCheck = this.dragon.tickCount + 20;
			Vec3 position = this.dragon.position();
			boolean stalled = this.lastChasePosition != null && position.distanceToSqr(this.lastChasePosition) < 0.25D;
			this.lastChasePosition = position;
			if (stalled) {
				// Otherwise createPath may hand back the same blocked path for a stationary target.
				navigation.stop();
			}
			boolean hasPath = !navigation.isDone();
			if (!hasPath || !target.blockPosition().equals(navigation.getTargetPos())) {
				hasPath = navigation.moveTo(target, 0.25D);
				if (!hasPath) {
					navigation.stop();
				}
			}
			if (!hasPath || stalled) {
				this.noPathWarningCounter++;
				if (this.noPathWarningCounter >= 4) {
					this.stopChasing();
					this.fly();
				}
			} else {
				this.noPathWarningCounter = 0;
			}
		}
	}

	private void stopChasing() {
		if (this.chaseTarget != null) {
			this.dragon.getNavigation().stop();
			this.chaseTarget = null;
			this.lastChasePosition = null;
			this.nextPathCheck = 0;
			this.noPathWarningCounter = 0;
		}
	}

	private void searchNearestTarget() {
		LivingEntity target = this.getSelectedTarget();

		if (isValidTarget(target) && isInEndSpikes(target)) {
			this.dragonpatch.setAttakTargetSync(target);
		} else {
			this.dragonpatch.setAttakTargetSync(null);
		}
	}
	
	public void fly() {
		this.combatBehaviors.execute(DragonCombatBehaviors.TAKEOFF_SERIES);
	}
	
	public void resetFlyCooldown() {
		this.combatBehaviors.resetCooldown(DragonCombatBehaviors.TAKEOFF_SERIES, false);
	}
	
	@Override
	public boolean isSitting() {
		return true;
	}
	
	@Override
	public EnderDragonPhase<? extends DragonPhaseInstance> getPhase() {
		return PatchedPhases.GROUND_BATTLE;
	}
}