package net.minecraft.entity.ai.brain;

import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;

public class Activity {
	public static Activity CORE;
	public static Activity IDLE;
	public static Activity WORK;
	public static Activity PLAY;
	public static Activity REST;
	public static Activity MEET;
	public static Activity PANIC;
	public static Activity RAID;
	public static Activity PRE_RAID;
	public static Activity HIDE;
	public static Activity FIGHT;
	public static Activity CELEBRATE;
	public static Activity ADMIRE_ITEM;
	public static Activity AVOID;
	public static Activity RIDE;
	public static Activity PLAY_DEAD;
	public static Activity LONG_JUMP;
	public static Activity RAM;
	public static Activity TONGUE;
	public static Activity SWIM;
	public static Activity LAY_SPAWN;
	public static Activity SNIFF;
	public static Activity INVESTIGATE;
	public static Activity ROAR;
	public static Activity EMERGE;
	public static Activity DIG;
	private String id;
	private int hashCode;
	public Activity(String id) { throw new UnsupportedOperationException(); }
	public String getId() { throw new UnsupportedOperationException(); }
	private static Activity register(String id) { throw new UnsupportedOperationException(); }
	public boolean equals(Object o) { throw new UnsupportedOperationException(); }
	public int hashCode() { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public Activity() {}
}
