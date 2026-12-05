package net.minecraft.util.profiling.jfr.event;

import jdk.jfr.*;
import net.minecraft.obfuscate.DontObfuscate;

public class ServerTickTimeEvent extends Event {
	public static String EVENT_NAME;
	public static EventType TYPE;
	public long averageTickDurationNanos;
	public ServerTickTimeEvent(float averageTickMilliseconds) { throw new UnsupportedOperationException(); }
	public static class Names {
		public static String AVERAGE_TICK_DURATION;
		public Names() { throw new UnsupportedOperationException(); }
	}
	public ServerTickTimeEvent() {}
}
