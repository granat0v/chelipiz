package net.minecraft.world.gen.chunk;

import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.world.HeightLimitView;
import net.minecraft.world.biome.source.BiomeCoords;
import net.minecraft.world.dimension.DimensionType;
import java.util.function.Function;

public record GenerationShapeConfig(int minimumY, int height, int horizontalSize, int verticalSize) {
	public static Codec<GenerationShapeConfig> CODEC;
	public static GenerationShapeConfig SURFACE;
	public static GenerationShapeConfig NETHER;
	public static GenerationShapeConfig END;
	public static GenerationShapeConfig CAVES;
	public static GenerationShapeConfig FLOATING_ISLANDS;
	public static GenerationShapeConfig create(int minimumY, int height, int horizontalSize, int verticalSize) { throw new UnsupportedOperationException(); }
	public int verticalCellBlockCount() { throw new UnsupportedOperationException(); }
	public int horizontalCellBlockCount() { throw new UnsupportedOperationException(); }
	public GenerationShapeConfig trimHeight(HeightLimitView world) { throw new UnsupportedOperationException(); }
	private static DataResult<GenerationShapeConfig> checkHeight(GenerationShapeConfig config) { throw new UnsupportedOperationException(); }
}
