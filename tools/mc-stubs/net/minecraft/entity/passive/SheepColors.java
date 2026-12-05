package net.minecraft.entity.passive;

import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.BiomeTags;
import net.minecraft.util.DyeColor;
import net.minecraft.util.collection.Pool;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.biome.Biome;

public class SheepColors {
	private static SpawnConfig TEMPERATE;
	private static SpawnConfig WARM;
	private static SpawnConfig COLD;
	public static DyeColor select(RegistryEntry<Biome> biome, Random random) { throw new UnsupportedOperationException(); }
	private static SpawnConfig getSpawnConfig(RegistryEntry<Biome> biome) { throw new UnsupportedOperationException(); }
	private static ColorSelector createDefaultSelector(DyeColor color) { throw new UnsupportedOperationException(); }
	private static ColorSelector createCombinedSelector(Pool<ColorSelector> pool) { throw new UnsupportedOperationException(); }
	private static ColorSelector createSingleSelector(DyeColor color) { throw new UnsupportedOperationException(); }
	private static Pool.Builder<ColorSelector> poolBuilder() { throw new UnsupportedOperationException(); }
	interface ColorSelector {
		DyeColor get(Random random);
	}
	record SpawnConfig(ColorSelector colors) {
	}
}
