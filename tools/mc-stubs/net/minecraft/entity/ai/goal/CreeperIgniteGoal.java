package net.minecraft.entity.ai.goal;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.mob.CreeperEntity;
import org.jspecify.annotations.Nullable;
import java.util.EnumSet;

public class CreeperIgniteGoal extends Goal {
	private static double IGNITE_DISTANCE_SQ;
	private static double ABORT_DISTANCE_SQ;
	private static int FUSE_ACTIVE;
	private static int FUSE_INACTIVE;
	private CreeperEntity creeper;
	private LivingEntity target;
	public CreeperIgniteGoal(CreeperEntity creeper) { throw new UnsupportedOperationException(); }
	public boolean canStart() { throw new UnsupportedOperationException(); }
	public void start() { throw new UnsupportedOperationException(); }
	public void stop() { throw new UnsupportedOperationException(); }
	public boolean shouldRunEveryTick() { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public CreeperIgniteGoal() {}
}
