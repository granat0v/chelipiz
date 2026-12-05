package net.minecraft.world.tick;

import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.TimeHelper;

public class TickManager {
	public static float MIN_TICK_RATE;
	private static float DEFAULT_TICK_RATE;
	protected float tickRate;
	protected long nanosPerTick;
	protected int stepTicks;
	protected boolean shouldTick;
	protected boolean frozen;
	public void setTickRate(float tickRate) { throw new UnsupportedOperationException(); }
	public float getTickRate() { throw new UnsupportedOperationException(); }
	public float getMillisPerTick() { throw new UnsupportedOperationException(); }
	public long getNanosPerTick() { throw new UnsupportedOperationException(); }
	public boolean shouldTick() { throw new UnsupportedOperationException(); }
	public boolean isStepping() { throw new UnsupportedOperationException(); }
	public void setStepTicks(int stepTicks) { throw new UnsupportedOperationException(); }
	public int getStepTicks() { throw new UnsupportedOperationException(); }
	public void setFrozen(boolean frozen) { throw new UnsupportedOperationException(); }
	public boolean isFrozen() { throw new UnsupportedOperationException(); }
	public void step() { throw new UnsupportedOperationException(); }
	public boolean shouldSkipTick(Entity entity) { throw new UnsupportedOperationException(); }
}
