package susen36.dragonlands.entitypatch.animation;

import susen36.dragonlands.client.anim.Animations;
import susen36.dragonlands.entitypatch.animation.DragonTailTrajectory.Sweep;
import susen36.dragonlands.entitypatch.animation.DragonTailTrajectory.Transform;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

/** One server attack, from its broadcast tick through recovery; only the forward stroke can damage. */
public final class GroundTailSweep {
    private static final int FIRST_HIT = 6, LAST_HIT = 14;
    private final Sweep side;
    private final long start;
    private final Set<UUID> contacted = new HashSet<>();
    private long lastTime;
    private Transform current;
    private boolean finished;

    public static int durationTicks(Sweep side) {
        return side == Sweep.LEFT ? Animations.LEFT_TAIL_SWEEP_TICKS : Animations.RIGHT_TAIL_SWEEP_TICKS;
    }

    public GroundTailSweep(Sweep side, long time, Transform pose) {
        this.side = side;
        this.start = this.lastTime = time;
        this.current = pose;
    }

    public void advance(long time, Transform pose) {
        if (!finished && time == start && lastTime == start) {
            current = pose;
        } else if (!finished && time != lastTime) {
            double dx = pose.x() - current.x(), dy = pose.y() - current.y(), dz = pose.z() - current.z();
            if (time != lastTime + 1 || time - start >= durationTicks(side) || dx*dx + dy*dy + dz*dz > 16.0) {
                finished = true;
            } else {
                current = pose;
                lastTime = time;
            }
        }
    }

    public boolean isStriking() {
        int elapsed = elapsedTicks();
        return !finished && elapsed >= FIRST_HIT && elapsed <= LAST_HIT;
    }

    public boolean markContact(UUID target) {
        return isStriking() && contacted.add(target);
    }

    public Sweep side() {
        return side;
    }

    public long startTime() {
        return start;
    }

    public int elapsedTicks() {
        return (int)(lastTime - start);
    }

    public boolean finished() {
        return finished;
    }
}
