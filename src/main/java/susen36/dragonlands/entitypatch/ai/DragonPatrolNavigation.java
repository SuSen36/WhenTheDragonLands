package susen36.dragonlands.entitypatch.ai;

import net.minecraft.util.Mth;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.ai.navigation.FlyingPathNavigation;
import net.minecraft.world.entity.boss.enderdragon.EnderDragon;
import net.minecraft.world.level.pathfinder.Path;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.VoxelShape;

import javax.annotation.Nullable;

/** Local flight paths only. The phase owns the patrol destination; open-air cruise still uses vanilla dragon steering. */
public final class DragonPatrolNavigation extends FlyingPathNavigation {
	private final EnderDragon dragon;
	private Vec3 destination;
	private Vec3 waypoint;
	private int checkAt;
	private int replanAt;
	private Vec3 progressOrigin;
	private int checkProgressAt;
	private Vec3 escapeTarget;
	private boolean localFlight;

	public DragonPatrolNavigation(EnderDragon dragon) {
		super(dragon, dragon.level());
		this.dragon = dragon;
	}

	public void resetPatrol() {
		this.stop();
		this.destination = null;
		this.waypoint = null;
		this.checkAt = 0;
		this.replanAt = 0;
		this.progressOrigin = null;
		this.escapeTarget = null;
		this.localFlight = false;
	}

	@Nullable
	public Vec3 tickFlight(Vec3 goal) {
		int now = this.dragon.tickCount;
		if (!goal.equals(this.destination)) {
			this.resetPatrol();
			this.destination = goal;
		}
		if (now >= this.checkAt) {
			this.checkAt = now + 4;
			Vec3 position = this.dragon.position();
			Vec3 direction = goal.subtract(position);
			double reach = Mth.clamp(16.0D + 8.0D * this.dragon.getDeltaMovement().length(), 16.0D, 32.0D);
			Vec3 probe = direction.lengthSqr() > reach * reach ? position.add(direction.normalize().scale(reach)) : goal;
			boolean stalled = false;
			if (this.progressOrigin == null || now >= this.checkProgressAt) {
				stalled = this.progressOrigin != null && position.distanceToSqr(this.progressOrigin) < 0.25D;
				this.progressOrigin = position;
				this.checkProgressAt = now + 20;
			}
			if (this.escapeTarget != null && (stalled || position.distanceToSqr(this.escapeTarget) < 1.0D || !this.clearTo(this.escapeTarget))) {
				this.escapeTarget = null;
			}
			Vec3 next = goal;
			this.localFlight = true;
			if (this.escapeTarget != null) {
				next = this.escapeTarget;
			} else if (stalled) {
				this.stop();
				this.escapeTarget = this.findEscape(position, direction);
				next = this.escapeTarget;
			} else if (this.clearTo(probe)) {
				this.stop();
				// A clear line to the goal does not mean the current velocity clears a ledge on the turn.
				this.localFlight = this.dragon.horizontalCollision || this.dragon.verticalCollision
						|| !this.clearTo(position.add(this.dragon.getDeltaMovement().scale(5.0D)));
			} else {
				if (this.isDone() && now >= this.replanAt) {
					this.replanAt = now + 20;
					Vec3 localGoal = direction.lengthSqr() > 1024.0D ? position.add(direction.normalize().scale(32.0D)) : goal;
					// Aim above an occupied endpoint, but never change the patrol node or its random altitude.
					AABB endBox = this.dragon.getBoundingBox().move(localGoal.subtract(position));
					for (int rise = 0; rise < 12 && this.level.getBlockCollisions(this.dragon, endBox).iterator().hasNext(); ++rise) {
						localGoal = localGoal.add(0.0D, 1.0D, 0.0D);
						endBox = endBox.move(0.0D, 1.0D, 0.0D);
					}
					this.moveTo(localGoal.x, localGoal.y, localGoal.z, 1.0D);
				}
				next = this.nextClearWaypoint();
				if (next == null) {
					this.stop();
					this.escapeTarget = this.findEscape(position, direction);
					next = this.escapeTarget;
				}
			}
			this.waypoint = next;
		}
		Vec3 cruiseTarget = this.waypoint;
		if (this.localFlight) {
			this.followLocalWaypoint(this.waypoint);
			// This tick was moved here. A null flight target suppresses the second move in dragon aiStep.
			cruiseTarget = null;
		}
		return cruiseTarget;
	}

	@Nullable
	private Vec3 findEscape(Vec3 position, Vec3 direction) {
		// A short climb clears a ledge; a tall column usually needs lateral clearance instead.
		Vec3 forward = new Vec3(direction.x, 0.0D, direction.z).normalize().scale(6.0D);
		Vec3 up = position.add(0.0D, 6.0D, 0.0D);
		boolean canRise = up.y + this.dragon.getBbHeight() <= this.level.getMaxBuildHeight() && this.clearTo(up);
		Vec3 result = null;
		if (canRise && this.clearSegment(up, up.add(forward))) {
			result = up;
		} else {
			double heading = Mth.atan2(direction.z, direction.x);
			Vec3 fallback = canRise ? up : null;
			for (int i = 0; i < 8 && result == null; ++i) {
				int sector = (i % 2 == 0 ? -i : i + 1) / 2;
				float angle = (float)(heading + sector * (Math.PI / 4.0D));
				Vec3 side = position.add(6.0D * Mth.cos(angle), 0.0D, 6.0D * Mth.sin(angle));
				if (this.clearTo(side)) {
					if (fallback == null) {
						fallback = side;
					}
					if (this.clearSegment(side, side.add(forward))) {
						result = side;
					}
				}
			}
			if (result == null) {
				result = fallback;
			}
		}
		return result;
	}

	private void followLocalWaypoint(@Nullable Vec3 next) {
		Vec3 motion = Vec3.ZERO;
		if (next != null) {
			Vec3 offset = next.subtract(this.dragon.position());
			double length = offset.length();
			if (length > 0.01D) {
				if (offset.horizontalDistanceSqr() > 0.01D) {
					float error = Mth.clamp(Mth.wrapDegrees(180.0F - (float)Mth.atan2(offset.x, offset.z) * Mth.RAD_TO_DEG - this.dragon.getYRot()), -50.0F, 50.0F);
					this.dragon.yRotA *= 0.8F;
					this.dragon.yRotA += error * this.dragon.getPhaseManager().getCurrentPhase().getTurnSpeed();
					this.dragon.setYRot(this.dragon.getYRot() + this.dragon.yRotA * 0.1F);
				}
				// Like FlyingMoveControl, vertical input follows the waypoint, independently of forward yaw.
				Vec3 desired = offset.scale(Math.min(0.65D, length) / length);
				motion = this.dragon.getDeltaMovement().lerp(desired, 0.4D);
				if (!this.clearTo(this.dragon.position().add(motion.scale(4.0D)))) {
					motion = this.clearTo(this.dragon.position().add(desired)) ? desired : Vec3.ZERO;
				}
			}
		}
		this.dragon.setDeltaMovement(motion);
		this.dragon.move(MoverType.SELF, motion);
	}

	@Nullable
	private Vec3 nextClearWaypoint() {
		Path route = this.getPath();
		Vec3 result = null;
		if (route != null && !route.isDone()) {
			// Consume flight nodes here instead of ticking a second MoveControl alongside dragon aiStep.
			while (!route.isDone() && this.dragon.position().distanceToSqr(route.getNextEntityPos(this.dragon)) < 1.0D) {
				route.advance();
			}
			int first = route.getNextNodeIndex();
			for (int i = Math.min(first + 8, route.getNodeCount() - 1); i >= first && result == null; --i) {
				Vec3 node = route.getEntityPosAtNode(this.dragon, i);
				if (this.clearTo(node)) {
					route.setNextNodeIndex(i);
					result = node;
				}
			}
		}
		return result;
	}

	private boolean clearTo(Vec3 next) {
		return this.clearSegment(this.dragon.position(), next);
	}

	private boolean clearSegment(Vec3 from, Vec3 next) {
		AABB body = this.dragon.getBoundingBox().move(from.subtract(this.dragon.position())).deflate(1.0E-5D);
		Vec3 delta = next.subtract(from);
		Vec3 start = body.getCenter();
		Vec3 end = start.add(delta);
		// Short broad-phase queries avoid scanning the entire cuboid of a diagonal flight segment.
		int steps = Math.max(1, Mth.ceil(delta.length() / 4.0D));
		Vec3 step = delta.scale(1.0D / steps);
		AABB corridor = body.expandTowards(step);
		boolean clear = true;
		for (int i = 0; i < steps && clear; ++i) {
			for (VoxelShape shape : this.level.getBlockCollisions(this.dragon, corridor)) {
				for (AABB box : shape.toAabbs()) {
					AABB obstacle = box.inflate(body.getXsize() * 0.5D, body.getYsize() * 0.5D, body.getZsize() * 0.5D);
					if (obstacle.contains(start) || obstacle.contains(end) || obstacle.clip(start, end).isPresent()) {
						clear = false;
						break;
					}
				}
				if (!clear) {
					break;
				}
			}
			corridor = corridor.move(step);
		}
		return clear;
	}
}