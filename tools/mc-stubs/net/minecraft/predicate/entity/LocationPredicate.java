package net.minecraft.predicate.entity;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.block.CampfireBlock;
import net.minecraft.predicate.BlockPredicate;
import net.minecraft.predicate.FluidPredicate;
import net.minecraft.predicate.LightPredicate;
import net.minecraft.predicate.NumberRange;
import net.minecraft.registry.RegistryCodecs;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.entry.RegistryEntryList;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.gen.structure.Structure;
import java.util.Optional;

public record LocationPredicate(Optional<LocationPredicate.PositionRange> position, Optional<RegistryEntryList<Biome>> biomes, Optional<RegistryEntryList<Structure>> structures, Optional<RegistryKey<World>> dimension, Optional<Boolean> smokey, Optional<LightPredicate> light, Optional<BlockPredicate> block, Optional<FluidPredicate> fluid, Optional<Boolean> canSeeSky) {
	public static Codec<LocationPredicate> CODEC;
	public boolean test(ServerWorld world, double x, double y, double z) { throw new UnsupportedOperationException(); }
	public static class Builder {
		private NumberRange.DoubleRange x;
		private NumberRange.DoubleRange y;
		private NumberRange.DoubleRange z;
		private Optional<RegistryEntryList<Biome>> biome;
		private Optional<RegistryEntryList<Structure>> feature;
		private Optional<RegistryKey<World>> dimension;
		private Optional<Boolean> smokey;
		private Optional<LightPredicate> light;
		private Optional<BlockPredicate> block;
		private Optional<FluidPredicate> fluid;
		private Optional<Boolean> canSeeSky;
		public static LocationPredicate.Builder create() { throw new UnsupportedOperationException(); }
		public static LocationPredicate.Builder createBiome(RegistryEntry<Biome> biome) { throw new UnsupportedOperationException(); }
		public static LocationPredicate.Builder createDimension(RegistryKey<World> dimension) { throw new UnsupportedOperationException(); }
		public static LocationPredicate.Builder createStructure(RegistryEntry<Structure> structure) { throw new UnsupportedOperationException(); }
		public static LocationPredicate.Builder createY(NumberRange.DoubleRange y) { throw new UnsupportedOperationException(); }
		public LocationPredicate.Builder x(NumberRange.DoubleRange x) { throw new UnsupportedOperationException(); }
		public LocationPredicate.Builder y(NumberRange.DoubleRange y) { throw new UnsupportedOperationException(); }
		public LocationPredicate.Builder z(NumberRange.DoubleRange z) { throw new UnsupportedOperationException(); }
		public LocationPredicate.Builder biome(RegistryEntryList<Biome> biome) { throw new UnsupportedOperationException(); }
		public LocationPredicate.Builder structure(RegistryEntryList<Structure> structure) { throw new UnsupportedOperationException(); }
		public LocationPredicate.Builder dimension(RegistryKey<World> dimension) { throw new UnsupportedOperationException(); }
		public LocationPredicate.Builder light(LightPredicate.Builder light) { throw new UnsupportedOperationException(); }
		public LocationPredicate.Builder block(BlockPredicate.Builder block) { throw new UnsupportedOperationException(); }
		public LocationPredicate.Builder fluid(FluidPredicate.Builder fluid) { throw new UnsupportedOperationException(); }
		public LocationPredicate.Builder smokey(boolean smokey) { throw new UnsupportedOperationException(); }
		public LocationPredicate.Builder canSeeSky(boolean canSeeSky) { throw new UnsupportedOperationException(); }
		public LocationPredicate build() { throw new UnsupportedOperationException(); }
	}
	record PositionRange(NumberRange.DoubleRange x, NumberRange.DoubleRange y, NumberRange.DoubleRange z) {
		public static Codec<LocationPredicate.PositionRange> CODEC;
		static Optional<LocationPredicate.PositionRange> create(NumberRange.DoubleRange x, NumberRange.DoubleRange y, NumberRange.DoubleRange z) { throw new UnsupportedOperationException(); }
		public boolean test(double x, double y, double z) { throw new UnsupportedOperationException(); }
	}
}
