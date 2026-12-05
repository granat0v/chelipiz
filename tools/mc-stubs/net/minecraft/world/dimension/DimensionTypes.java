package net.minecraft.world.dimension;

import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;

public class DimensionTypes {
	public static RegistryKey<DimensionType> OVERWORLD;
	public static RegistryKey<DimensionType> THE_NETHER;
	public static RegistryKey<DimensionType> THE_END;
	public static RegistryKey<DimensionType> OVERWORLD_CAVES;
	private static RegistryKey<DimensionType> of(String id) { throw new UnsupportedOperationException(); }
}
