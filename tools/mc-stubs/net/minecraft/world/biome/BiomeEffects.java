package net.minecraft.world.biome;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.StringIdentifiable;
import net.minecraft.util.dynamic.Codecs;
import java.util.Optional;
import java.util.OptionalInt;

public record BiomeEffects(int waterColor, Optional<Integer> foliageColor, Optional<Integer> dryFoliageColor, Optional<Integer> grassColor, BiomeEffects.GrassColorModifier grassColorModifier) {
	public static Codec<BiomeEffects> CODEC;
	public static class Builder {
		private OptionalInt waterColor;
		private Optional<Integer> foliageColor;
		private Optional<Integer> dryFoliageColor;
		private Optional<Integer> grassColor;
		private BiomeEffects.GrassColorModifier grassColorModifier;
		public BiomeEffects.Builder waterColor(int waterColor) { throw new UnsupportedOperationException(); }
		public BiomeEffects.Builder foliageColor(int foliageColor) { throw new UnsupportedOperationException(); }
		public BiomeEffects.Builder dryFoliageColor(int dryFoliageColor) { throw new UnsupportedOperationException(); }
		public BiomeEffects.Builder grassColor(int grassColor) { throw new UnsupportedOperationException(); }
		public BiomeEffects.Builder grassColorModifier(BiomeEffects.GrassColorModifier grassColorModifier) { throw new UnsupportedOperationException(); }
		public BiomeEffects build() { throw new UnsupportedOperationException(); }
	}
	public enum GrassColorModifier implements StringIdentifiable {
		NONE, DARK_FOREST, SWAMP;
		GrassColorModifier() {}
		private static int DARK_FOREST_TINT;
		private String name;
		public static Codec<BiomeEffects.GrassColorModifier> CODEC;
		GrassColorModifier(String name) { throw new UnsupportedOperationException(); }
		public int getModifiedGrassColor(double x, double z, int color) { throw new UnsupportedOperationException(); }
		public String getName() { throw new UnsupportedOperationException(); }
		public String asString() { throw new UnsupportedOperationException(); }
	}
}
