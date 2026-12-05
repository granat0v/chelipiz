package net.minecraft.client.color.world;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.BlockRenderView;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.biome.ColorResolver;

public class BiomeColors {
	public static ColorResolver GRASS_COLOR;
	public static ColorResolver FOLIAGE_COLOR;
	public static ColorResolver DRY_FOLIAGE_COLOR;
	public static ColorResolver WATER_COLOR;
	public static int getGrassColor(BlockRenderView world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public static int getFoliageColor(BlockRenderView world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public static int getDryFoliageColor(BlockRenderView world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public static int getWaterColor(BlockRenderView world, BlockPos pos) { throw new UnsupportedOperationException(); }
}
