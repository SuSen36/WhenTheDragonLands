package susen36.dragonlands.entitypatch.enderdragon;

import com.mojang.logging.LogUtils;
import net.minecraft.world.entity.boss.enderdragon.EnderDragon;
import net.minecraft.world.entity.boss.enderdragon.phases.EnderDragonPhase;
import net.minecraft.world.phys.Vec3;
import org.slf4j.Logger;

import javax.annotation.Nullable;

public class DragonChargePhase extends PatchedDragonPhase {
	private static final Logger LOGGER = LogUtils.getLogger();
	private static final int CHARGE_RECOVERY_TIME = 10;
	@Nullable private Vec3 targetLocation;
	private int timeSinceCharge;

	public DragonChargePhase(EnderDragon dragon) {
		super(dragon);
	}

	@Override
	public void doServerTick() {
		if (this.targetLocation == null) {
			LOGGER.warn("Aborting charge player as no target was set.");
			this.dragon.getPhaseManager().setPhase(PatchedPhases.FLYING);
		} else if (this.timeSinceCharge > 0 && this.timeSinceCharge++ >= CHARGE_RECOVERY_TIME) {
			this.dragon.getPhaseManager().setPhase(PatchedPhases.FLYING);
		} else {
			double distanceSqr = this.targetLocation.distanceToSqr(this.dragon.getX(), this.dragon.getY(), this.dragon.getZ());
			if (distanceSqr < 100.0D || distanceSqr > 22500.0D || this.dragon.horizontalCollision || this.dragon.verticalCollision) {
				++this.timeSinceCharge;
			}
		}
	}

	@Override
	public void begin() {
		this.targetLocation = null;
		this.timeSinceCharge = 0;
	}

	@Override
	public void end() {
		this.dragonpatch.setAttakTargetSync(null);
	}

	public void setTarget(Vec3 targetLocation) {
		this.targetLocation = targetLocation;
	}

	@Override
	public float getFlySpeed() {
		return 3.0F;
	}

	@Override
	@Nullable
	public Vec3 getFlyTargetLocation() {
		return this.targetLocation;
	}

	@Override
	public EnderDragonPhase<DragonChargePhase> getPhase() {
		return PatchedPhases.CHARGE;
	}
}
