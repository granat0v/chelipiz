package net.minecraft.util.profiling.jfr.event;

import jdk.jfr.*;
import net.minecraft.obfuscate.DontObfuscate;

public class ClientFpsEvent extends Event {
	public static String EVENT_NAME;
	public static EventType TYPE;
	public int fps;
	public ClientFpsEvent(int fps) { throw new UnsupportedOperationException(); }
	public static class Names {
		public static String FPS;
		public Names() { throw new UnsupportedOperationException(); }
	}
	public ClientFpsEvent() {}
}
