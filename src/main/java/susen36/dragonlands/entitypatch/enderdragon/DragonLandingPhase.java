package susen36.dragonlands.entitypatch.enderdragon;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.boss.enderdragon.EnderDragon;
import net.minecraft.world.entity.boss.enderdragon.phases.DragonPhaseInstance;
import net.minecraft.world.entity.boss.enderdragon.phases.EnderDragonPhase;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;
import susen36.dragonlands.client.anim.Animations;

import javax.annotation.Nullable;

public class DragonLandingPhase extends PatchedDragonPhase {
	private static final int APPROACH_HEIGHT = 2;
	@Nullable private Vec3 landingPosition;
	private boolean actualLandingPhase;

	public DragonLandingPhase(EnderDragon enderdragon) {
		super(enderdragon);
	}

	@Override
	public void begin() {
		this.actualLandingPhase = false;
		if (!this.dragon.level().isClientSide()) {
			this.landingPosition = this.getFarthestLandingPosition();
			this.dragon.getPhaseManager().getPhase(PatchedPhases.GROUND_BATTLE).resetFlyCooldown();
		}
	}

	@Nullable
	public Vec3 getFarthestLandingPosition() {
		Vec3 position = this.findLandingPosition(0);
		return position != null ? position : this.findLandingPosition(2);
	}

	@Nullable
	private Vec3 findLandingPosition(int range) {
		Vec3 best = null;
		double farthest = -1.0D;
		for (int i = 0; i < 8; ++i) {
			float angle = i * Mth.PI / 4.0F;
			int x = Math.round(12.0F * Mth.cos(angle));
			int z = Math.round(12.0F * Mth.sin(angle));
			for (int dx = -range; dx <= range; ++dx) {
				for (int dz = -range; dz <= range; ++dz) {
					if (range == 0 || dx != 0 || dz != 0) {
						BlockPos pos = this.dragon.level().getHeightmapPos(Heightmap.Types.MOTION_BLOCKING, new BlockPos(x + dx, 0, z + dz));
						Vec3 feet = Vec3.atBottomCenterOf(pos);
						double distance = this.dragon.distanceToSqr(feet);
						if (distance > farthest && this.hasLandingSurface(feet.x, feet.y, feet.z)) {
							best = feet;
							farthest = distance;
						}
					}
				}
			}
		}
		return best;
	}

	@Override
	public void doServerTick() {
		if (this.landingPosition == null) {
			this.dragon.getPhaseManager().setPhase(PatchedPhases.FLYING);
			return;
		}
		double dx = this.landingPosition.x - this.dragon.getX();
		double dy = this.landingPosition.y + APPROACH_HEIGHT - this.dragon.getY();
		double dz = this.landingPosition.z - this.dragon.getZ();
		double squaredD = dx * dx + dy * dy + dz * dz;
		double squaredHorizontalD = dx * dx + dz * dz;
		
		if (!this.dragon.isNoGravity()) {
			if (!this.hasLandingSurface(this.dragon.getX(), this.landingPosition.y, this.dragon.getZ())) {
				this.dragon.getPhaseManager().setPhase(PatchedPhases.FLYING);
			} else if (this.dragon.onGround()) {
				this.dragonpatch.playAnimation(Animations.FLY_TO_GROUND_EVENT, Animations.FLY_TO_GROUND_TICKS);
				this.dragon.getPhaseManager().setPhase(PatchedPhases.GROUND_BATTLE);
			}
		} else if ((this.actualLandingPhase || squaredHorizontalD < 1.0D) && squaredHorizontalD < 4.0D
				&& this.dragon.getY() >= this.landingPosition.y && this.dragon.getY() <= this.landingPosition.y + 4.0D
				&& this.hasLandingSurface(this.dragon.getX(), this.landingPosition.y, this.dragon.getZ())) {
			this.dragon.setDeltaMovement(0.0D, Math.min(0.0D, this.dragon.getDeltaMovement().y), 0.0D);
			this.dragonpatch.setFlyingPhase(false);
		} else if (squaredHorizontalD < 4.0D && !this.hasLandingSurface(this.landingPosition.x, this.landingPosition.y, this.landingPosition.z)) {
			this.dragon.getPhaseManager().setPhase(PatchedPhases.FLYING);
		} else if (this.dragon.horizontalCollision || this.dragon.verticalCollision) {
			// Hit terrain before reaching the touchdown area: let patrol navigation find a way out.
			this.dragon.getPhaseManager().setPhase(PatchedPhases.FLYING);
		} else {
			float f5 = this.getFlySpeed();
			double yMove = Mth.clamp(dy, -f5, f5) * Mth.clamp((Math.abs(dy) - 13.0D) * 0.01D, 0.01D, 0.1D);

			this.dragon.setDeltaMovement(this.dragon.getDeltaMovement().add(0.0D, yMove, 0.0D));
			this.dragon.setYRot(Mth.wrapDegrees(this.dragon.getYRot()));
			Vec3 vec32 = new Vec3(dx, dy, dz).normalize();
			Vec3 vec33 = (new Vec3(Mth.sin(this.dragon.getYRot() * ((float) Math.PI / 180F)), this.dragon.getDeltaMovement().y, -Mth.cos(this.dragon.getYRot() * ((float) Math.PI / 180F)))).normalize();
			float f6 = Math.max(((float) vec33.dot(vec32) + 0.5F) / 1.5F, 0.0F);
			
			if (Math.abs(dx) > (double) 1.0E-5F || Math.abs(dz) > (double) 1.0E-5F) {
				double d5 = Mth.clamp(Mth.wrapDegrees(180.0D - Mth.atan2(dx, dz) * (double) (180F / (float) Math.PI) - (double) this.dragon.getYRot()), -50.0D, 50.0D);
				this.dragon.yRotA *= 0.8F;
				this.dragon.yRotA = (float) ((double) this.dragon.yRotA + d5 * (double) this.getTurnSpeed());
				this.dragon.setYRot(this.dragon.getYRot() + this.dragon.yRotA * 0.1F);
			}
			
			float f18 = (float) (2.0D / (squaredD + 1.0D));
			this.dragon.moveRelative(0.06F * (f6 * f18 + (1.0F - f18)), new Vec3(0.0D, 0.0D, -1.0D));
			
			if (this.dragon.inWall) {
				this.dragon.move(MoverType.SELF, this.dragon.getDeltaMovement().scale(0.8F));
			} else {
				this.dragon.move(MoverType.SELF, this.dragon.getDeltaMovement());
			}
			
			Vec3 vec34 = this.dragon.getDeltaMovement().normalize();
			double d6 = (0.8D + 0.15D * (vec34.dot(vec33) + 1.0D) / 2.0D);
			this.dragon.setDeltaMovement(this.dragon.getDeltaMovement().multiply(d6, 0.91F, d6));
			
			if (!this.actualLandingPhase && squaredD < 400.0D && Math.abs(dy) < 14.0D && (new Vec3(dx, 0, dz)).normalize().dot(Vec3.directionFromRotation(new Vec2(0, 180 + this.dragon.getYRot()))) > 0.95D) {
				this.actualLandingPhase = true;
			}
		}
	}
	
	private boolean hasLandingSurface(double x, double y, double z) {
		AABB body = this.dragon.getDimensions(this.dragon.getPose()).makeBoundingBox(x, y, z);
		int floorY = Mth.floor(y) - 1;
		// The maximum face on an integer boundary does not occupy the next block.
		BlockPos.MutableBlockPos floor = new BlockPos.MutableBlockPos();
		for (int bx = Mth.floor(body.minX); bx < Mth.ceil(body.maxX); ++bx) {
			for (int bz = Mth.floor(body.minZ); bz < Mth.ceil(body.maxZ); ++bz) {
				floor.set(bx, floorY, bz);
				if (!this.dragon.level().getBlockState(floor).isFaceSturdy(this.dragon.level(), floor, Direction.UP)) {
					return false;
				}
			}
		}
		AABB descent = body.expandTowards(0.0D, 4.0D, 0.0D);
		return !this.dragon.level().getBlockCollisions(this.dragon, descent).iterator().hasNext()
				&& !this.dragon.level().containsAnyLiquid(descent);
	}

	@Nullable
	public Vec3 getLandingPosition() {
		return this.landingPosition;
	}
	
	@Override
	public EnderDragonPhase<? extends DragonPhaseInstance> getPhase() {
		return PatchedPhases.LANDING;
	}
}