package net.minecraft.world.waypoint;

import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.util.Identifier;

public interface WaypointStyles {
	public static final RegistryKey<? extends Registry<WaypointStyle>> REGISTRY = null;
	public static final RegistryKey<WaypointStyle> DEFAULT = null;
	public static final RegistryKey<WaypointStyle> BOWTIE = null;
	static RegistryKey<WaypointStyle> of(String id) { throw new UnsupportedOperationException(); }
}
