package net.minecraft.entity.ai.goal;

import net.minecraft.entity.Entity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;
import java.util.EnumSet;

public abstract class Goal {
	private EnumSet<Goal.Control> controls;
	public abstract boolean canStart();
	public boolean shouldContinue() { throw new UnsupportedOperationException(); }
	public boolean canStop() { throw new UnsupportedOperationException(); }
	public void start() { throw new UnsupportedOperationException(); }
	public void stop() { throw new UnsupportedOperationException(); }
	public boolean shouldRunEveryTick() { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public void setControls(EnumSet<Goal.Control> controls) { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public EnumSet<Goal.Control> getControls() { throw new UnsupportedOperationException(); }
	protected int getTickCount(int ticks) { throw new UnsupportedOperationException(); }
	protected static int toGoalTicks(int serverTicks) { throw new UnsupportedOperationException(); }
	protected static ServerWorld getServerWorld(Entity entity) { throw new UnsupportedOperationException(); }
	protected static ServerWorld castToServerWorld(World world) { throw new UnsupportedOperationException(); }
	public enum Control {
		MOVE, LOOK, JUMP, TARGET;
	}
}
