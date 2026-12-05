package net.minecraft.util.profiler;

import java.time.Instant;

public final class Deviation {
	public Instant instant;
	public int ticks;
	public ProfileResult result;
	public Deviation(Instant instant, int ticks, ProfileResult result) { throw new UnsupportedOperationException(); }
	public Deviation() {}
}
