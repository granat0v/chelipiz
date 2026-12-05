package net.minecraft.world.gen.carver;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.block.Block;
import net.minecraft.registry.entry.RegistryEntryList;
import net.minecraft.util.dynamic.Codecs;
import net.minecraft.util.math.floatprovider.FloatProvider;
import net.minecraft.world.gen.YOffset;
import net.minecraft.world.gen.heightprovider.HeightProvider;

public class RavineCarverConfig extends CarverConfig {
	public static Codec<RavineCarverConfig> RAVINE_CODEC;
	public FloatProvider verticalRotation;
	public RavineCarverConfig.Shape shape;
	public RavineCarverConfig(float probability, HeightProvider y, FloatProvider yScale, YOffset lavaLevel, CarverDebugConfig debugConfig, RegistryEntryList<Block> replaceable, FloatProvider verticalRotation, RavineCarverConfig.Shape shape) { throw new UnsupportedOperationException(); }
	public RavineCarverConfig(CarverConfig config, FloatProvider verticalRotation, RavineCarverConfig.Shape shape) { throw new UnsupportedOperationException(); }
	public static class Shape {
		public static Codec<RavineCarverConfig.Shape> CODEC;
		public FloatProvider distanceFactor;
		public FloatProvider thickness;
		public int widthSmoothness;
		public FloatProvider horizontalRadiusFactor;
		public float verticalRadiusDefaultFactor;
		public float verticalRadiusCenterFactor;
		public Shape(FloatProvider distanceFactor, FloatProvider thickness, int widthSmoothness, FloatProvider horizontalRadiusFactor, float verticalRadiusDefaultFactor, float verticalRadiusCenterFactor) { throw new UnsupportedOperationException(); }
		public Shape() {}
	}
	public RavineCarverConfig() {}
}
