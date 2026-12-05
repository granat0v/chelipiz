package net.minecraft.entity.ai.goal;

import net.minecraft.entity.ai.NoPenaltyTargeting;
import net.minecraft.entity.mob.PathAwareEntity;
import net.minecraft.util.math.Vec3d;
import org.jspecify.annotations.Nullable;
import java.util.EnumSet;

public class WanderAroundGoal extends Goal {
	public static int DEFAULT_CHANCE;
	private static int DESPAWN_COUNTER_THRESHOLD;
	private static int WANDER_HORIZONTAL_RANGE;
	private static int WANDER_VERTICAL_RANGE;
	protected PathAwareEntity mob;
	protected double targetX;
	protected double targetY;
	protected double targetZ;
	protected double speed;
	protected int chance;
	protected boolean ignoringChance;
	private boolean canDespawn;
	public WanderAroundGoal(PathAwareEntity mob, double speed) { throw new UnsupportedOperationException(); }
	public WanderAroundGoal(PathAwareEntity mob, double speed, int chance) { throw new UnsupportedOperationException(); }
	public WanderAroundGoal(PathAwareEntity mob, double speed, int chance, boolean canDespawn) { throw new UnsupportedOperationException(); }
	public boolean canStart() { throw new UnsupportedOperationException(); }
	protected Vec3d getWanderTarget() { throw new UnsupportedOperationException(); }
	public boolean shouldContinue() { throw new UnsupportedOperationException(); }
	public void start() { throw new UnsupportedOperationException(); }
	public void stop() { throw new UnsupportedOperationException(); }
	public void ignoreChanceOnce() { throw new UnsupportedOperationException(); }
	public void setChance(int chance) { throw new UnsupportedOperationException(); }
	public WanderAroundGoal() {}
}
