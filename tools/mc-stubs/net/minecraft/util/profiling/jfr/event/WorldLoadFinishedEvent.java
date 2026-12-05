package net.minecraft.util.profiling.jfr.event;

import jdk.jfr.*;
import net.minecraft.obfuscate.DontObfuscate;

public class WorldLoadFinishedEvent extends Event {
	public static String EVENT_NAME;
	public static EventType TYPE;
}
