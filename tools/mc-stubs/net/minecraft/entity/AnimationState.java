package net.minecraft.entity;

import java.util.function.Consumer;

public class AnimationState {
	private static int STOPPED;
	private int startTick;
	public void start(int tick) { throw new UnsupportedOperationException(); }
	public void startIfNotRunning(int tick) { throw new UnsupportedOperationException(); }
	public void setRunning(boolean running, int tick) { throw new UnsupportedOperationException(); }
	public void stop() { throw new UnsupportedOperationException(); }
	public void run(Consumer<AnimationState> consumer) { throw new UnsupportedOperationException(); }
	public void skip(int ticks, float speedMultiplier) { throw new UnsupportedOperationException(); }
	public long getTimeInMilliseconds(float age) { throw new UnsupportedOperationException(); }
	public boolean isRunning() { throw new UnsupportedOperationException(); }
	public void copyFrom(AnimationState state) { throw new UnsupportedOperationException(); }
}
