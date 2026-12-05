package net.minecraft.world.gen.carver;

import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.registry.Registerable;
import net.minecraft.registry.RegistryEntryLookup;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.floatprovider.ConstantFloatProvider;
import net.minecraft.util.math.floatprovider.TrapezoidFloatProvider;
import net.minecraft.util.math.floatprovider.UniformFloatProvider;
import net.minecraft.world.gen.YOffset;
import net.minecraft.world.gen.heightprovider.UniformHeightProvider;

public class ConfiguredCarvers {
	public static RegistryKey<ConfiguredCarver<?>> CAVE;
	public static RegistryKey<ConfiguredCarver<?>> CAVE_EXTRA_UNDERGROUND;
	public static RegistryKey<ConfiguredCarver<?>> CANYON;
	public static RegistryKey<ConfiguredCarver<?>> NETHER_CAVE;
	public static void bootstrap(Registerable<ConfiguredCarver<?>> carverRegisterable) { throw new UnsupportedOperationException(); }
	private static RegistryKey<ConfiguredCarver<?>> register(String id) { throw new UnsupportedOperationException(); }
}
