package susen36.dragonlands.entitypatch.enderdragon;

import com.mojang.math.Quaternion;
import com.mojang.math.Vector3f;
import net.minecraft.client.Minecraft;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.AreaEffectCloud;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.boss.enderdragon.EnderDragon;
import net.minecraft.world.entity.boss.enderdragon.phases.DragonPhaseInstance;
import net.minecraft.world.entity.boss.enderdragon.phases.EnderDragonPhase;
import net.minecraft.world.phys.Vec3;

public class DragonAirstrikePhase extends PatchedDragonPhase {
	private Vec3 startpos;
	private boolean isActuallyAttacking;
	
	public DragonAirstrikePhase(EnderDragon dragon) {
		super(dragon);
	}
	
	@Override
	public void begin() {
		this.startpos = this.dragon.position();
		this.isActuallyAttacking = false;
		this.dragon.level.playLocalSound(this.dragon.getX(), this.dragon.getY(), this.dragon.getZ(), SoundEvents.ENDER_DRAGON_GROWL, this.dragon.getSoundSource(), 5.0F, 0.8F + this.dragon.getRandom().nextFloat() * 0.3F, false);
	}
	
	@Override
	public void end() {
		this.dragonpatch.setAttakTargetSync(null);

		if (this.dragonpatch.getOriginal().level.isClientSide()) {
			Minecraft.getInstance().getSoundManager().stop(SoundEvents.ENDER_DRAGON_GROWL.getLocation(), SoundSource.HOSTILE);
			this.dragon.level.playLocalSound(this.dragon.getX(), this.dragon.getY(), this.dragon.getZ(), SoundEvents.ENDER_DRAGON_SHOOT, this.dragon.getSoundSource(), 5.0F, 1.0F, false);
		}
	}
	
	@Override
	public void doClientTick() {
		super.doClientTick();
		Vec3 dragonpos = this.dragon.position();

		//TODO 需要修改为head子实体
		Vec3 mouthOffset = new Vec3(dragonpos.x, dragonpos.y + 1.4F, dragonpos.z - 2.5F);

		if (this.dragon.getTarget() != null) {
			Vec3 vec31 = this.dragon.getTarget().position().add(0.0D, 12.0D, 0.0D);
			
			if (!this.isActuallyAttacking && vec31.subtract(this.dragon.position()).lengthSqr() < 900.0F) {
				this.dragon.level.playLocalSound(this.dragon.getX(), this.dragon.getY(), this.dragon.getZ(), SoundEvents.ENDER_DRAGON_GROWL, this.dragon.getSoundSource(), 5.0F, 1.0F, false);
				this.isActuallyAttacking = true;
			}
		}

		if (this.isActuallyAttacking) {
			for (int i = 0; i < 60; i++) {
				Vector3f particleDelta = new Vector3f(0.0F, -1.0F, 0.0F);

				float xDeg = this.dragon.getRandom().nextFloat() * 60.0F - 30.0F;
				float zDeg = this.dragon.getRandom().nextFloat() * 60.0F - 30.0F;

				float speed = Math.min((60.0F - (Math.abs(xDeg) + Math.abs(zDeg))) / 20.0F, 1.0F);

				particleDelta.transform(new Quaternion(Vector3f.XP, xDeg, true));
				particleDelta.transform(new Quaternion(Vector3f.ZP, zDeg, true));

				particleDelta.mul(speed);

				this.dragon.level.addAlwaysVisibleParticle(
						ParticleTypes.DRAGON_BREATH,
						mouthOffset.x,
						mouthOffset.y,
						mouthOffset.z,
						particleDelta.x,
						particleDelta.y,
						particleDelta.z
				);
			}
		}
	}
	
	@Override
	public void doServerTick() {
		LivingEntity target = this.dragon.getTarget();

		if (isValidTarget(target) && isInBattleRange(target) && !this.dragon.horizontalCollision && !this.dragon.verticalCollision) {
			Vec3 startToDragon = this.dragon.position().subtract(this.startpos);
			Vec3 startToTarget = target.position().subtract(this.startpos);

			if (startToDragon.horizontalDistanceSqr() < startToTarget.horizontalDistanceSqr()) {
				Vec3 vec31 = target.position().add(0.0D, 12.0D, 0.0D);

				if (!this.isActuallyAttacking && vec31.subtract(this.dragon.position()).lengthSqr() < 900.0F) {
					this.isActuallyAttacking = true;
				}

				Vec3 offset = vec31.subtract(this.dragon.position());
				double horizontalDistance = offset.horizontalDistance();
				float flySpeed = this.getFlySpeed();
				double climb = Mth.clamp(offset.y / Math.max(horizontalDistance, 1.0E-5D), -flySpeed, flySpeed);
				this.dragon.setDeltaMovement(this.dragon.getDeltaMovement().add(0.0D, climb * 0.1D, 0.0D));
				this.dragon.setYRot(Mth.wrapDegrees(this.dragon.getYRot()));
				float heading = this.dragon.getYRot() * Mth.DEG_TO_RAD;
				Vec3 facing = new Vec3(Mth.sin(heading), this.dragon.getDeltaMovement().y, -Mth.cos(heading)).normalize();
				float alignment = Math.max(((float)facing.dot(offset.normalize()) + 0.5F) / 1.5F, 0.0F);

				if (Math.abs(offset.x) > 1.0E-5F || Math.abs(offset.z) > 1.0E-5F) {
					float yaw = 180.0F - (float)Math.toDegrees(Mth.atan2(offset.x, offset.z));
					this.dragon.setYRot(Mth.approachDegrees(this.dragon.getYRot(), yaw, 6.0F));
				}

				float nearTarget = (float)(2.0D / (offset.lengthSqr() + 1.0D));
				this.dragon.moveRelative(0.06F * (alignment * nearTarget + (1.0F - nearTarget)), new Vec3(0.0D, 0.0D, -1.0D));
				Vec3 motion = this.dragon.getDeltaMovement();
				this.dragon.move(MoverType.SELF, this.dragon.inWall ? motion.scale(0.8F) : motion);
				motion = this.dragon.getDeltaMovement();
				double drag = 0.8D + 0.15D * (motion.normalize().dot(facing) + 1.0D) / 2.0D;
				this.dragon.setDeltaMovement(motion.multiply(drag, 0.91F, drag));

				if (this.isActuallyAttacking) {
					if (this.dragon.tickCount % 5 == 0) {
						Vec3 createpos = this.dragon.position().add(this.dragon.getLookAngle().scale(-4.5D));
						AreaEffectCloud breatharea = new AreaEffectCloud(this.dragon.level, createpos.x, createpos.y, createpos.z);
						breatharea.setOwner(this.dragon);
						breatharea.setWaitTime(0);
						breatharea.setRadius(0.5F);
						breatharea.setDuration(40);
						breatharea.setRadiusPerTick(0.2F);
						breatharea.setParticle(ParticleTypes.DRAGON_BREATH);
						breatharea.addEffect(new MobEffectInstance(MobEffects.HARM, 1, 1));
						this.dragon.level.addFreshEntity(breatharea);
					}
				}
			} else {
				this.dragon.getPhaseManager().setPhase(PatchedPhases.FLYING);
			}
		} else {
			this.dragon.getPhaseManager().setPhase(PatchedPhases.FLYING);
		}
	}
	
	public boolean isActuallyAttacking() {
		return this.isActuallyAttacking;
	}
	
	@Override
	public float getFlySpeed() {
		return 1.75F;
	}
	
	@Override
	public EnderDragonPhase<? extends DragonPhaseInstance> getPhase() {
		return PatchedPhases.AIRSTRIKE;
	}
}