package net.minecraft.world.timer.stopwatch;

public record Stopwatch(long creationTime, long accumulatedElapsedTime) {
	public long getElapsedTimeMs(long currentTimeMs) { throw new UnsupportedOperationException(); }
	public double getElapsedTimeSeconds(long currentTimeMs) { throw new UnsupportedOperationException(); }
}
