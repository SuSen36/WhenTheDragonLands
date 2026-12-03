package susen36.dragonlands.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.llamalad7.mixinextras.sugar.Share;
import com.llamalad7.mixinextras.sugar.ref.LocalBooleanRef;
import com.llamalad7.mixinextras.sugar.ref.LocalFloatRef;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerBossEvent;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.BossEvent;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.animal.IronGolem;
import net.minecraft.world.entity.boss.EnderDragonPart;
import net.minecraft.world.entity.boss.enderdragon.EnderDragon;
import net.minecraft.world.entity.boss.enderdragon.phases.DragonPhaseInstance;
import net.minecraft.world.entity.boss.enderdragon.phases.EnderDragonPhase;
import net.minecraft.world.entity.boss.enderdragon.phases.EnderDragonPhaseManager;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.DragonFireball;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.dimension.end.EndDragonFight;
import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.Slice;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import susen36.dragonlands.client.anim.Animations;
import susen36.dragonlands.entitypatch.IDragonPatch;
import susen36.dragonlands.entitypatch.ai.DragonGroundMoveControl;
import susen36.dragonlands.entitypatch.ai.DragonHurtByTargetGoal;
import susen36.dragonlands.entitypatch.animation.DragonTailTrajectory;
import susen36.dragonlands.entitypatch.animation.DragonTailTrajectory.Sweep;
import susen36.dragonlands.entitypatch.animation.DragonTailTrajectory.Transform;
import susen36.dragonlands.entitypatch.animation.GroundTailSweep;
import susen36.dragonlands.entitypatch.enderdragon.DragonGroundBattlePhase;
import susen36.dragonlands.entitypatch.enderdragon.DragonLandingPhase;
import susen36.dragonlands.entitypatch.enderdragon.PatchedPhases;
import susen36.dragonlands.entitypatch.enderdragon.PhaseManagerPatch;

import java.util.UUID;

@Mixin(EnderDragon.class)
public abstract class MixinEnderDragon extends Mob implements IDragonPatch {
	@Shadow public EnderDragonPhaseManager phaseManager;
	@Shadow @Final public EnderDragonPart head;
	@Shadow @Final private EnderDragonPart neck;

	@Shadow private float sittingDamageReceived;
	@Shadow @Final private EnderDragonPart tail1;
	@Shadow @Final private EnderDragonPart tail2;
	@Shadow @Final private EnderDragonPart tail3;
	@Unique private static final EntityDataAccessor<CompoundTag> SWEEP_CLOCK = SynchedEntityData.defineId(EnderDragon.class, EntityDataSerializers.COMPOUND_TAG);
	@Unique private static final EntityDataAccessor<CompoundTag> DEATH_TAKEOFF_CLOCK = SynchedEntityData.defineId(EnderDragon.class, EntityDataSerializers.COMPOUND_TAG);
	@Unique private static final String DEATH_TAKEOFF_REMAINING = "EnderDragonDeathTakeoffTicks";
	@Unique private GroundTailSweep publishedSweep;
	@Unique private int clientSweepOrigin;
	@Unique private final double[] tailCenters = new double[9];
	@Unique private final Vec3[] vanillaTailPositions = new Vec3[3];
	@Unique private boolean sweepPartsPlaced;
	int actionTimer = 0;
	int pendingServerEvent = 0;
	int pendingServerEventTicks = 0;

	AnimationState idleAnimationState = new AnimationState();
	AnimationState walkAnimationState = new AnimationState();
	AnimationState flyAnimationState = new AnimationState();
	AnimationState attack1AnimationState = new AnimationState();
	AnimationState attack2AnimationState = new AnimationState();
	AnimationState leftTailSweepAnimationState = new AnimationState();
	AnimationState rightTailSweepAnimationState = new AnimationState();
	AnimationState fireballAnimationState = new AnimationState();
	@Unique private final AnimationState flyFireballAnimationState = new AnimationState();
	@Unique private final AnimationState groundToFlyAnimationState = new AnimationState();
	@Unique private int flyFireballEndTick;
	@Unique private int groundToFlyEndTick;
	@Unique private float flightHistoryWeightO;
	@Unique private float flightHistoryWeight;
	AnimationState flyToGroundAnimationState = new AnimationState();

	private final ServerBossEvent bossEvent = (ServerBossEvent)(new ServerBossEvent(this.getType().getDescription(), BossEvent.BossBarColor.PINK, BossEvent.BossBarOverlay.PROGRESS)).setPlayBossMusic(false).setCreateWorldFog(false);

	private static final AttributeModifier LANDED_ARMOR_MODIFIER = new AttributeModifier(UUID.fromString("A1B2C3D4-E5F6-7890-ABCD-EF1234567890"), "Landed armor bonus", 4.0, AttributeModifier.Operation.ADDITION);

	private static final AttributeModifier FLYING_FOLLOW_RANGE_MODIFIER = new AttributeModifier(UUID.fromString("C2D3E4F5-A6B7-8901-CDEF-234567890123"), "Flying follow range", 36.0, AttributeModifier.Operation.ADDITION);

	protected MixinEnderDragon(EntityType<? extends Mob> pEntityType, Level pLevel) {
		super(pEntityType, pLevel);
	}

	// Limit the constructor edits to the named body part, regardless of earlier part allocations.
	@ModifyArg(method = "<init>", slice = @Slice(from = @At(value = "CONSTANT", args = "stringValue=body"), to = @At(value = "FIELD", target = "Lnet/minecraft/world/entity/boss/enderdragon/EnderDragon;body:Lnet/minecraft/world/entity/boss/EnderDragonPart;", opcode = Opcodes.PUTFIELD)), at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/boss/EnderDragonPart;<init>(Lnet/minecraft/world/entity/boss/enderdragon/EnderDragon;Ljava/lang/String;FF)V"), index = 2, require = 1)
	private float resizeBodyPartWidth(float width) {
		return 4.25F;
	}

	@ModifyArg(method = "<init>", slice = @Slice(from = @At(value = "CONSTANT", args = "stringValue=body"), to = @At(value = "FIELD", target = "Lnet/minecraft/world/entity/boss/enderdragon/EnderDragon;body:Lnet/minecraft/world/entity/boss/EnderDragonPart;", opcode = Opcodes.PUTFIELD)), at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/boss/EnderDragonPart;<init>(Lnet/minecraft/world/entity/boss/enderdragon/EnderDragon;Ljava/lang/String;FF)V"), index = 3, require = 1)
	private float resizeBodyPartHeight(float height) {
		return 2.875F;
	}

	@Inject(method = "<init>", at = @At("TAIL"))
	private void onInit(CallbackInfo ci) {
		this.noPhysics = false;
		PhaseManagerPatch.install(this.getSelf());
		this.setMaxUpStep(1.25F);
		if (!this.level().isClientSide) {
			this.moveControl = new DragonGroundMoveControl(this.getSelf());
		}
		if (this.level().isClientSide && this.phaseManager.getCurrentPhase().getPhase() == PatchedPhases.FLYING) {
			// Also gives a dragon first tracked during death a valid, entity-owned flight clock.
			this.flyAnimationState.start(this.tickCount);
		}
	}

	@Inject(method = "readAdditionalSaveData", at = @At("HEAD"), require = 1)
	private void preparePhaseLoad(CompoundTag tag, CallbackInfo ci) {
		PhaseManagerPatch.ensureInstalled(this.getSelf());
	}

	@Inject(method = "readAdditionalSaveData", at = @At("TAIL"))
	private void restoreLandingPhysics(CompoundTag tag, CallbackInfo ci) {
		if (tag.contains("DragonPhase", 3)) {
			int id = tag.getInt("DragonPhase");
			if (id == PatchedPhases.LEGACY_TOUCHDOWN_ID && EnderDragonPhase.getById(id).getId() != id) {
				this.phaseManager.setPhase(PatchedPhases.LANDING);
			}
			// Vanilla omits NoGravity when false. LANDING can now be saved in either movement mode.
			if (this.phaseManager.getCurrentPhase() instanceof DragonLandingPhase && !tag.getBoolean("NoGravity")) {
				this.setFlyingPhase(false);
			}
		}
		if (!this.level().isClientSide && tag.contains(DEATH_TAKEOFF_REMAINING, 3)
				&& this.phaseManager.getCurrentPhase().getPhase() == PatchedPhases.FLYING) {
			int remaining = Mth.clamp(tag.getInt(DEATH_TAKEOFF_REMAINING), 1, Animations.GROUND_TO_FLY_TICKS);
			this.actionTimer = remaining;
			this.phaseManager.getPhase(PatchedPhases.FLYING).enableAirstrike();
			this.setDeathTakeoffClock(remaining);
		}
	}

	@Inject(method = "addAdditionalSaveData", at = @At("TAIL"))
	private void saveDeathTakeoff(CompoundTag tag, CallbackInfo ci) {
		CompoundTag clock = this.entityData.get(DEATH_TAKEOFF_CLOCK);
		if (clock.contains("End")) {
			tag.putInt(DEATH_TAKEOFF_REMAINING, (int)Math.max(1L, clock.getLong("End") - this.level().getGameTime()));
		}
	}

	@Unique
	private void setDeathTakeoffClock(int ticks) {
		CompoundTag clock = new CompoundTag();
		clock.putLong("End", this.level().getGameTime() + ticks);
		this.entityData.set(DEATH_TAKEOFF_CLOCK, clock);
	}

	@Inject(method = "defineSynchedData", at = @At("TAIL"))
	private void defineSweepClock(CallbackInfo ci) {
		this.entityData.define(SWEEP_CLOCK, new CompoundTag());
		this.entityData.define(DEATH_TAKEOFF_CLOCK, new CompoundTag());
	}

	@Override
	public void tick() {
		CompoundTag deathTakeoff = this.entityData.get(DEATH_TAKEOFF_CLOCK);
		if (!this.level().isClientSide && deathTakeoff.contains("End")) {
			if (this.level().getGameTime() >= deathTakeoff.getLong("End")) {
				this.entityData.set(DEATH_TAKEOFF_CLOCK, new CompoundTag());
				this.actionTimer = 0;
				this.phaseManager.setPhase(PatchedPhases.DYING);
			} else {
				// Keep normal flying AI out of combat until the liftoff clip completes.
				this.actionTimer = (int)(deathTakeoff.getLong("End") - this.level().getGameTime()) + 1;
				this.setHealth(1.0F);
			}
		}
		if (!this.level().isClientSide && this.isNoAi() && this.phaseManager.getCurrentPhase().getPhase() == PatchedPhases.DYING) {
			// NoAI skips DragonDeathPhase.doServerTick; never leave a dying dragon stuck at one HP.
			this.setHealth(0.0F);
		}
		super.tick();

		if (this.level().isClientSide()) {
			if (this.getSelf().dragonDeathTime == 0) {
				this.tickClientAnimations(deathTakeoff);
			}
		} else {
			EnderDragonPhase<?> currentPhase = this.phaseManager.getCurrentPhase().getPhase();
			this.bossEvent.setProgress(this.getHealth() / this.getMaxHealth());
			if (this.level() instanceof ServerLevel serverLevel) {
				EndDragonFight dragonFight = serverLevel.getDragonFight();
				if (dragonFight != null && this.getUUID().equals(dragonFight.getDragonUUID())) {
					this.bossEvent.setColor(BossEvent.BossBarColor.PURPLE);
				} else {
					this.bossEvent.setColor(BossEvent.BossBarColor.PINK);
				}
			}

			if (this.actionTimer > 0) {
				this.actionTimer--;
			}

			if (this.pendingServerEventTicks > 0) {
				this.pendingServerEventTicks--;
				if (this.pendingServerEventTicks == 0) {
					this.executePendingServerEvent();
				}
			}

			GroundTailSweep sweep = null;
			if (this.phaseManager.getCurrentPhase() instanceof DragonGroundBattlePhase groundBattle) {
				groundBattle.tickServerTailSweep();
				sweep = groundBattle.getTailSweep();
				if (sweep != null) {
					this.placeSweepParts(sweep.side(), sweep.elapsedTicks());
					// tail2 and tail3 follow model joints tail7 and tail11; tail1 is the base, not the striking half.
					groundBattle.hitWithTailPart(sweep, this.tail2);
					groundBattle.hitWithTailPart(sweep, this.tail3);
				}
			}
			if (sweep != this.publishedSweep) {
				CompoundTag clock = new CompoundTag();
				if (sweep != null) {
					clock.putLong("Start", sweep.startTime());
					clock.putBoolean("Left", sweep.side() == Sweep.LEFT);
				}
				this.entityData.set(SWEEP_CLOCK, clock);
				this.publishedSweep = sweep;
			}
			if (sweep == null) this.restoreSweepParts();
		}

		if (this.getSelf().getPhaseManager().getCurrentPhase().isSitting()) {
			this.getSelf().nearestCrystal = null;
		}
	}


	@Unique
	private void tickClientAnimations(CompoundTag deathTakeoff) {
		EnderDragonPhase<?> currentPhase = this.phaseManager.getCurrentPhase().getPhase();
		this.flightHistoryWeightO = this.flightHistoryWeight;
		if (currentPhase == PatchedPhases.DYING || deathTakeoff.contains("End") || this.isDeadOrDying()) {
			this.flightHistoryWeightO = this.flightHistoryWeight = 0.0F;
		} else {
			boolean airborne = this.usesFlightMovement() && !this.onGround();
			if (airborne && (this.flightHistoryWeight < 1.0F || this.groundToFlyAnimationState.isStarted())) {
				// setFlyingPhase clears onGround before lift-off. Test the sole, not the animation clock.
				AABB box = this.getBoundingBox();
				AABB sole = new AABB(box.minX, box.minY - 0.0625D, box.minZ, box.maxX, box.minY, box.maxZ);
				airborne = !this.level().getBlockCollisions(this, sole).iterator().hasNext();
			}
			this.flightHistoryWeight = Mth.approach(this.flightHistoryWeight, airborne ? 1.0F : 0.0F, 0.125F);
		}
		if (currentPhase == PatchedPhases.FLYING && deathTakeoff.contains("End")) {
			int remaining = (int)Math.max(0L, Math.min(Animations.GROUND_TO_FLY_TICKS, deathTakeoff.getLong("End") - this.level().getGameTime()));
			if (remaining > 0 && !this.groundToFlyAnimationState.isStarted()) {
				this.groundToFlyAnimationState.start(this.tickCount - (Animations.GROUND_TO_FLY_TICKS - remaining));
			}
			this.groundToFlyEndTick = this.tickCount + remaining;
		}
		if (deathTakeoff.contains("End") || currentPhase == PatchedPhases.DYING) {
			this.attack1AnimationState.stop();
			this.attack2AnimationState.stop();
			this.fireballAnimationState.stop();
			this.flyFireballAnimationState.stop();
			this.flyToGroundAnimationState.stop();
		}
		if (this.tickCount >= this.flyFireballEndTick || currentPhase != PatchedPhases.FLYING) {
			this.flyFireballAnimationState.stop();
		}
		if (this.tickCount >= this.groundToFlyEndTick || !this.isFlyingPhase()) {
			this.groundToFlyAnimationState.stop();
		}
		this.stopAnimationAfterDuration(this.attack1AnimationState, Animations.ATTACK1_TICKS);
		this.stopAnimationAfterDuration(this.attack2AnimationState, Animations.ATTACK2_TICKS);
		this.updateClientTailSweep(currentPhase);
		this.stopAnimationAfterDuration(this.fireballAnimationState, Animations.FIREBALL_TICKS);
		this.stopAnimationAfterDuration(this.flyToGroundAnimationState, Animations.FLY_TO_GROUND_TICKS);

		boolean oneShotActive = this.groundToFlyAnimationState.isStarted() || this.attack1AnimationState.isStarted() || this.attack2AnimationState.isStarted()
			|| this.leftTailSweepAnimationState.isStarted() || this.rightTailSweepAnimationState.isStarted()
			|| this.fireballAnimationState.isStarted() || this.flyToGroundAnimationState.isStarted();
		if (!oneShotActive) {
			if (this.isFlyingPhase()) {
				this.flyAnimationState.startIfStopped(this.tickCount);
				this.idleAnimationState.stop();
				this.walkAnimationState.stop();
			} else {
				boolean isWalking = currentPhase == PatchedPhases.GROUND_BATTLE;
				if (isWalking) {
					this.walkAnimationState.startIfStopped(this.tickCount);
					this.idleAnimationState.stop();
				} else {
					this.idleAnimationState.startIfStopped(this.tickCount);
					this.walkAnimationState.stop();
				}
				this.flyAnimationState.stop();
			}
		} else {
			this.stopBaseAnimations();
		}
	}

	@Unique
	private void updateClientTailSweep(EnderDragonPhase<?> phase) {
		CompoundTag clock = this.entityData.get(SWEEP_CLOCK);
		long age = this.level().getGameTime() - clock.getLong("Start");
		Sweep side = clock.getBoolean("Left") ? Sweep.LEFT : Sweep.RIGHT;
		if (clock.contains("Start") && age >= 0 && age < GroundTailSweep.durationTicks(side)
				&& phase == PatchedPhases.GROUND_BATTLE && this.isAlive() && !this.isNoAi()) {
			AnimationState active = side == Sweep.LEFT ? this.leftTailSweepAnimationState : this.rightTailSweepAnimationState;
			AnimationState other = side == Sweep.LEFT ? this.rightTailSweepAnimationState : this.leftTailSweepAnimationState;
			other.stop();
			int origin = this.tickCount - (int)age;
			if (!active.isStarted() || this.clientSweepOrigin != origin) {
				active.start(origin);
				this.clientSweepOrigin = origin;
			}
			this.placeSweepParts(side, (int)age);
		} else {
			this.leftTailSweepAnimationState.stop();
			this.rightTailSweepAnimationState.stop();
			this.restoreSweepParts();
		}
	}

	@Unique
	private void placeSweepParts(Sweep side, int elapsed) {
		DragonTailTrajectory.partCenters(side, elapsed, new Transform(this.getX(), this.getY(), this.getZ(), this.yBodyRot), this.tailCenters);
		for (int i = 0; i < 3; ++i) {
			EnderDragonPart part = i == 0 ? this.tail1 : i == 1 ? this.tail2 : this.tail3;
			if (!this.sweepPartsPlaced) this.vanillaTailPositions[i] = part.position();
			int j = 3*i;
			part.setPos(this.tailCenters[j], this.tailCenters[j+1] - part.getBbHeight()*0.5, this.tailCenters[j+2]);
		}
		this.sweepPartsPlaced = true;
	}

	@Unique
	private void restoreSweepParts() {
		// Normally aiTick has already placed all three parts. Death or NoAI can skip that vanilla loop.
		if (this.sweepPartsPlaced) {
			for (int i = 0; i < 3; ++i) {
				EnderDragonPart part = i == 0 ? this.tail1 : i == 1 ? this.tail2 : this.tail3;
				part.setPos(this.vanillaTailPositions[i]);
				part.xo = part.xOld = part.getX();
				part.yo = part.yOld = part.getY();
				part.zo = part.zOld = part.getZ();
			}
			this.sweepPartsPlaced = false;
		}
	}

	@Override
	public void handleEntityEvent(byte event) {
		boolean useVanillaHandler = !this.level().isClientSide() || this.getSelf().dragonDeathTime != 0;
		if (!useVanillaHandler) {
			switch (event) {
				case Animations.FLY_TO_GROUND_EVENT -> this.flyToGroundAnimationState.start(this.tickCount);
				case Animations.ATTACK1_EVENT -> this.attack1AnimationState.start(this.tickCount);
				case Animations.ATTACK2_EVENT -> this.attack2AnimationState.start(this.tickCount);
				case Animations.FIREBALL_EVENT -> this.fireballAnimationState.start(this.tickCount);
				case Animations.FLY_FIREBALL_EVENT -> this.flyFireballEndTick = this.startTimedAnimation(this.flyFireballAnimationState, Animations.FLY_FIREBALL_TICKS);
				case Animations.GROUND_TO_FLY_EVENT -> {
					this.stopBaseAnimations();
					this.groundToFlyEndTick = this.startTimedAnimation(this.groundToFlyAnimationState, Animations.GROUND_TO_FLY_TICKS);
				}
				default -> useVanillaHandler = true;
			}
		}
		if (useVanillaHandler) {
			super.handleEntityEvent(event);
		}
	}

	@Unique
	private int startTimedAnimation(AnimationState state, int durationTicks) {
		state.start(this.tickCount);
		return this.tickCount + durationTicks;
	}

	@Unique
	private void stopBaseAnimations() {
		this.idleAnimationState.stop();
		this.walkAnimationState.stop();
		this.flyAnimationState.stop();
	}

	@Unique
	private void stopAnimationAfterDuration(AnimationState state, int durationTicks) {
		if (state.isStarted()) {
			state.updateTime(this.tickCount, 1.0F);
			long accumulatedMs = state.getAccumulatedTime();
			long durationMs = durationTicks * 50L;
			if (accumulatedMs >= durationMs) {
				state.stop();
			}
		}
	}

	@Unique
	private void executePendingServerEvent() {
		switch (this.pendingServerEvent) {
			case Animations.SERVER_ATTACK_HIT -> {
				LivingEntity target = this.getTarget();
				if (target != null && this.distanceToSqr(target) < 64.0D) {
					this.doHurtTarget(target);
				}
			}
			case Animations.SERVER_FIREBALL, Animations.SERVER_FLY_FIREBALL -> {
				LivingEntity target = this.getTarget();
				boolean airborneShot = this.pendingServerEvent == Animations.SERVER_FLY_FIREBALL;
				if (target != null && (!airborneShot || (this.isAlive() && target.isAlive()
						&& this.phaseManager.getCurrentPhase().getPhase() == PatchedPhases.FLYING && this.hasLineOfSight(target)))) {
					Vec3 headPos = this.head.position();
					Vec3 targetPos = target.getEyePosition();
					Vec3 dir = targetPos.subtract(headPos).normalize();
					DragonFireball fireball = new DragonFireball(this.level(), this, dir.x, dir.y, dir.z);
					fireball.setPos(headPos);
					this.level().addFreshEntity(fireball);
				}
			}
		}
		this.pendingServerEvent = 0;
	}

	// The parent box is for movement. Only an actual part hit may enter the multipart damage path.
	@Inject(method = "hurt(Lnet/minecraft/world/damagesource/DamageSource;F)Z", at = @At("HEAD"), cancellable = true, require = 1)
	private void ignoreDirectParentDamage(DamageSource source, float amount, CallbackInfoReturnable<Boolean> cir) {
		cir.setReturnValue(false);
	}

	@ModifyExpressionValue(method = "tickDeath", at = @At(value = "CONSTANT", args = "intValue=500"), require = 1)
	private int modifyExperienceAmount(int original) {
		return 12000;
	}

	@Inject(method = "hurt(Lnet/minecraft/world/entity/boss/EnderDragonPart;Lnet/minecraft/world/damagesource/DamageSource;F)Z", at = @At("HEAD"), cancellable = true, require = 1)
	private void ignoreProtectedPartHit(EnderDragonPart part, DamageSource source, float damage, CallbackInfoReturnable<Boolean> cir) {
		Entity attacker = source.getEntity();
		if (this.phaseManager.getCurrentPhase().getPhase() == PatchedPhases.DYING || this.entityData.get(DEATH_TAKEOFF_CLOCK).contains("End")
				|| attacker == this.getSelf() || attacker instanceof EnderDragonPart other && other.getParent() == this.getSelf()) {
			cir.setReturnValue(false);
		}
	}

	@ModifyExpressionValue(method = "hurt(Lnet/minecraft/world/entity/boss/EnderDragonPart;Lnet/minecraft/world/damagesource/DamageSource;F)Z", at = @At(value = "CONSTANT", args = "floatValue=4.0"), require = 1)
	private float bodyDamageDivisor(float original) {
		return 2.0F;
	}

	// Vanilla only checks the always_hurts_ender_dragons tag for non-player sources, after part scaling.
	@ModifyExpressionValue(method = "hurt(Lnet/minecraft/world/entity/boss/EnderDragonPart;Lnet/minecraft/world/damagesource/DamageSource;F)Z", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/damagesource/DamageSource;is(Lnet/minecraft/tags/TagKey;)Z"), require = 1)
	private boolean allowMobDamage(boolean allowed, @Local(argsOnly = true) LocalFloatRef damage, @Share("weakHit") LocalBooleanRef weakHit) {
		if (!allowed) {
			damage.set(damage.get() * 0.5F);
			weakHit.set(damage.get() < 0.01F);
		}
		return allowed || !weakHit.get();
	}

	@ModifyReturnValue(method = "hurt(Lnet/minecraft/world/entity/boss/EnderDragonPart;Lnet/minecraft/world/damagesource/DamageSource;F)Z", at = @At("RETURN"), require = 1)
	private boolean rejectWeakMobHit(boolean result, @Share("weakHit") LocalBooleanRef weakHit) {
		return result && !weakHit.get();
	}

	@Inject(method = "hurt(Lnet/minecraft/world/entity/boss/EnderDragonPart;Lnet/minecraft/world/damagesource/DamageSource;F)Z", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/boss/enderdragon/EnderDragon;reallyHurt(Lnet/minecraft/world/damagesource/DamageSource;F)Z", shift = At.Shift.AFTER), cancellable = true, require = 1)
	private void finishPatchedPartHit(EnderDragonPart part, DamageSource source, float damage, CallbackInfoReturnable<Boolean> cir) {
		boolean dying = this.isDeadOrDying();
		if (!this.level().isClientSide && dying) {
			this.setHealth(1.0F);
			this.actionTimer = 0;
			this.pendingServerEvent = 0;
			this.pendingServerEventTicks = 0;
			if (!this.isFlyingPhase() || !this.usesFlightMovement() && this.onGround()) {
				this.setDeathTakeoffClock(Animations.GROUND_TO_FLY_TICKS);
				this.takeOff();
			} else {
				this.phaseManager.setPhase(PatchedPhases.DYING);
			}
		}

		boolean sitting = this.phaseManager.getCurrentPhase().isSitting();
		if (sitting) {
			this.sittingDamageReceived += (this.getHealth() - this.getHealth());
			if (this.sittingDamageReceived > 0.25F * this.getMaxHealth()) {
				this.sittingDamageReceived = 0.0F;
				this.takeOff();
			}
		}

		if (dying || sitting) {
			cir.setReturnValue(true);
		}
	}

	@Override
	protected void registerGoals() {
		this.targetSelector.addGoal(1, new DragonHurtByTargetGoal(this, EnderDragon.class));
		this.targetSelector.addGoal(1, new NearestAttackableTargetGoal<>(this, Player.class, false));
		this.targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, IronGolem.class, true));
	}

	@ModifyReturnValue(method = "isFlapping", at = @At("RETURN"), require = 1)
	private boolean suppressGroundFlap(boolean flapping) {
		return flapping && this.isFlyingPhase();
	}

	@Override
	protected float tickHeadTurn(float movementYaw, float distance) {
		float result = super.tickHeadTurn(movementYaw, distance);
		if (this.isAlive() && !this.isFlyingPhase()) {
			// The ground model and parts face entity yaw, not a stationary mob's independent head yaw.
			this.yBodyRot = this.getYRot();
		}
		return result;
	}

	@Inject(method = "aiStep", at = @At("HEAD"))
	private void stepGroundedNoAi(CallbackInfo ci) {
		// NoAI skips the dragon's entire phase branch, but should not suspend gravity.
		if (!this.level().isClientSide && this.isAlive() && this.isNoAi() && !this.usesFlightMovement()) {
			this.setZza(0.0F);
			super.aiStep();
		}
	}

	// MC-272431: restore vertical steering without multiplying another fix a second time.
	@ModifyExpressionValue(method = "aiStep", slice = @Slice(from = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/boss/enderdragon/phases/DragonPhaseInstance;getFlySpeed()F"),
			to = @At(value = "INVOKE", target = "Lnet/minecraft/world/phys/Vec3;add(DDD)Lnet/minecraft/world/phys/Vec3;", ordinal = 0)),
			at = @At(value = "CONSTANT", args = "doubleValue=0.01"), require = 0, allow = 1)
	private double correctVerticalFlightAcceleration(double scale) {
		return scale == 0.01D ? 0.1D : scale;
	}

	@WrapOperation(method = "aiStep", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/boss/enderdragon/phases/DragonPhaseInstance;getFlyTargetLocation()Lnet/minecraft/world/phys/Vec3;"), require = 1)
	private Vec3 stepDragonForPhase(DragonPhaseInstance phase, Operation<Vec3> original) {
		// Server only, after phase changes and before vanilla places the multipart hitboxes.
		Vec3 flightTarget = null;
		if (this.usesFlightMovement()) {
			this.getSensing().tick();
			this.targetSelector.tick();
			if (phase == this.phaseManager.getCurrentPhase()) {
				flightTarget = original.call(phase);
			}
		} else {
			// Mob.aiStep owns selectors, controls, travel and contact; do not also run the flight move.
			super.aiStep();
			if (phase instanceof DragonGroundBattlePhase && phase == this.phaseManager.getCurrentPhase()
					&& this.pendingServerEvent == Animations.SERVER_ATTACK_HIT && this.pendingServerEventTicks > 0) {
				LivingEntity target = this.getTarget();
				if (target != null && target.isAlive()) {
					this.rotateTo(target, 15.0F, false);
				}
			}
		}
		return flightTarget;
	}

	// tickPart takes the bottom of the box relative to the parent. This renderer does not pitch with vanilla flight history.
	@ModifyArg(method = "aiStep", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/boss/enderdragon/EnderDragon;tickPart(Lnet/minecraft/world/entity/boss/EnderDragonPart;DDD)V"), index = 2, require = 1)
	private double alignPartHeight(EnderDragonPart part, double x, double y, double z) {
		if (part == this.head) {
			y = this.isFlyingPhase() ? 1.75D : 2.375D;
		} else if (part == this.neck && !this.isFlyingPhase()) {
			y = 1.1875D;
		}
		return y;
	}

	// The original aiStep gates both wing push and head/neck contact damage on this single read.
	@ModifyExpressionValue(method = "aiStep", at = @At(value = "FIELD", target = "Lnet/minecraft/world/entity/boss/enderdragon/EnderDragon;hurtTime:I", opcode = Opcodes.GETFIELD), require = 1)
	private int airborneContactCooldown(int cooldown) {
		return this.isFlyingPhase() ? cooldown : 1;
	}

	@Inject(method = "aiStep", at = @At(value = "FIELD", target = "Lnet/minecraft/world/entity/boss/enderdragon/EnderDragon;yBodyRot:F", opcode = Opcodes.PUTFIELD), require = 1)
	private void beforeVanillaPartPlacement(CallbackInfo ci) {
		this.sweepPartsPlaced = false;
	}

	@Override
	public boolean causeFallDamage(float fallDistance, float multiplier, DamageSource source) {
		return false;
	}

	@Override
	protected void doPush(Entity other) {
		// Mob.aiStep normally calls other.push(this). Body contact is not a dragon attack.
	}

	@Override
	public boolean canCollideWith(Entity other) {
		// Ignore solid entity boxes during movement, but leave block collision and multipart hit detection intact.
		return false;
	}

	@Override
	public void push(Entity pEntity) {
	}

	@Override
	public boolean isPushable() {
		return false;
	}

	@Override
	public void push(double x, double y, double z) {
		// Direct impulses (e.g. from minecarts) do not go through push(Entity).
	}

	@Override
	public PushReaction getPistonPushReaction() {
		return PushReaction.IGNORE;
	}

	@Override
	public void move(MoverType type, Vec3 movement) {
		// Unlike pistons and shulker boxes, opening shulkers do not check the push reaction.
		if (type != MoverType.SHULKER) {
			super.move(type, movement);
		}
	}

	@Override
	public boolean isPushedByFluid() {
		return false;
	}

	@Override
	public void onAboveBubbleCol(boolean dragDown) {
	}

	@Override
	public void onInsideBubbleColumn(boolean dragDown) {
		this.resetFallDistance();
	}

	@Inject(method = "checkWalls",at = @At("HEAD"), cancellable = true)
	private void checkWalls(AABB pArea, CallbackInfoReturnable<Boolean> cir) {
		cir.setReturnValue(false);
	}

	@Unique
	private boolean usesFlightMovement() {
		return this.isFlyingPhase() && (!(this.phaseManager.getCurrentPhase() instanceof DragonLandingPhase) || this.isNoGravity());
	}

	@Override
	public void setFlyingPhase(boolean isFlying) {
		if (!this.level().isClientSide) {
			this.setNoGravity(isFlying);
		}
		if (isFlying) {
			this.setOnGround(false);
			this.fallDistance = 0.0F;
			this.horizontalCollision = false;
			this.verticalCollision = false;
		}
		this.updateGroundPhaseAttributes();
	}

	@Unique
	private void updateGroundPhaseAttributes() {
		if (!this.getOriginal().level().isClientSide()) {
			AttributeInstance armorAttribute = this.getAttribute(Attributes.ARMOR);
			if (armorAttribute != null) {
				armorAttribute.removeModifier(LANDED_ARMOR_MODIFIER);

				if (!this.isFlyingPhase()) {
					armorAttribute.addPermanentModifier(LANDED_ARMOR_MODIFIER);
				}
			}

			AttributeInstance followRangeAttr = this.getAttribute(Attributes.FOLLOW_RANGE);
			if (followRangeAttr != null) {
				followRangeAttr.removeModifier(FLYING_FOLLOW_RANGE_MODIFIER);

				EnderDragonPhase<?> currentPhase = this.phaseManager.getCurrentPhase().getPhase();
				if (currentPhase == PatchedPhases.FLYING || currentPhase == PatchedPhases.AIRSTRIKE || currentPhase == PatchedPhases.CHARGE) {
					followRangeAttr.addTransientModifier(FLYING_FOLLOW_RANGE_MODIFIER);
				}
			}
		}
	}

	@Override
	public boolean shouldShowName() {
		return false;
	}

	@Override
	public void startSeenByPlayer(ServerPlayer player) {
		super.startSeenByPlayer(player);
		this.bossEvent.addPlayer(player);
	}

	@Override
	public void stopSeenByPlayer(ServerPlayer player) {
		super.stopSeenByPlayer(player);
		this.bossEvent.removePlayer(player);
	}

	@Override
	public float getFlightHistoryWeight(float partialTick) {
		return this.getSelf().posPointer >= 0 && this.getSelf().dragonDeathTime == 0 && !this.isDeadOrDying()
				? Mth.lerp(partialTick, this.flightHistoryWeightO, this.flightHistoryWeight) : 0.0F;
	}

	@Override
	public boolean isFlyingPhase() {
		EnderDragonPhase<?> phase = this.phaseManager.getCurrentPhase().getPhase();
		return phase != PatchedPhases.GROUND_BATTLE && phase != PatchedPhases.GROUND_IDLE;
	}

	@Override
	public void playAnimation(byte event, int actionTicks) {
		if (!this.level().isClientSide()) {
			this.actionTimer = actionTicks;
			if (this.phaseManager.getCurrentPhase() instanceof DragonGroundBattlePhase groundBattle) {
				groundBattle.onServerAction(event);
				if ((event == Animations.LEFT_TAIL_SWEEP_EVENT || event == Animations.RIGHT_TAIL_SWEEP_EVENT)
						&& this.pendingServerEvent == Animations.SERVER_ATTACK_HIT) {
					this.pendingServerEvent = Animations.SERVER_NONE;
					this.pendingServerEventTicks = 0;
				}
			}
			this.level().broadcastEntityEvent(this, event);
		}
	}

	@ModifyReturnValue(method = "createAttributes", at = @At("RETURN"), require = 1)
	private static AttributeSupplier.Builder onCreateAttributes(AttributeSupplier.Builder builder) {
		builder.add(Attributes.MAX_HEALTH, 400.0D);
		builder.add(Attributes.ARMOR, 1.5D);
		builder.add(Attributes.ARMOR_TOUGHNESS, 1.0D);
		builder.add(Attributes.ATTACK_DAMAGE, 8.0D);
		builder.add(Attributes.ATTACK_KNOCKBACK, 0.35D);
		builder.add(Attributes.MOVEMENT_SPEED, 0.35D);
		builder.add(Attributes.KNOCKBACK_RESISTANCE, 1.0D);
		builder.add(Attributes.FOLLOW_RANGE, 64.0D);
		return builder;
	}

	@Override
	public void scheduleServerEvent(int event, int ticks) {
		this.pendingServerEvent = event;
		this.pendingServerEventTicks = ticks;
	}

	@Override
	public boolean isInAction() {
		return this.actionTimer > 0;
	}

	@Override
	public AnimationState getIdleAnimationState() {
		return this.idleAnimationState;
	}

	@Override
	public AnimationState getWalkAnimationState() {
		return this.walkAnimationState;
	}

	@Override
	public AnimationState getFlyAnimationState() {
		return this.flyAnimationState;
	}

	@Override
	public AnimationState getAttack1AnimationState() {
		return this.attack1AnimationState;
	}

	@Override
	public AnimationState getAttack2AnimationState() {
		return this.attack2AnimationState;
	}

	@Override
	public AnimationState getLeftTailSweepAnimationState() {
		return this.leftTailSweepAnimationState;
	}

	@Override
	public AnimationState getRightTailSweepAnimationState() {
		return this.rightTailSweepAnimationState;
	}

	@Override
	public AnimationState getFireballAnimationState() {
		return this.fireballAnimationState;
	}

	@Override
	public AnimationState getFlyFireballAnimationState() {
		return this.flyFireballAnimationState;
	}

	@Override
	public AnimationState getGroundToFlyAnimationState() {
		return this.groundToFlyAnimationState;
	}

	@Override
	public AnimationState getFlyToGroundAnimationState() {
		return this.flyToGroundAnimationState;
	}

	@Override
	@NotNull
	public EnderDragon getOriginal() {
		return this.getSelf();
	}

	@Unique
	private EnderDragon getSelf() {
		return (EnderDragon)(Object)this;
	}
}