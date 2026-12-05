package net.minecraft.world;

import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.biome.ColorResolver;
import net.minecraft.world.chunk.light.LightingProvider;

public interface BlockRenderView extends BlockView {
	float getBrightness(Direction direction, boolean shaded);
	LightingProvider getLightingProvider();
	int getColor(BlockPos pos, ColorResolver colorResolver);
	default int getLightLevel(LightType type, BlockPos pos) { throw new UnsupportedOperationException(); }
	default int getBaseLightLevel(BlockPos pos, int ambientDarkness) { throw new UnsupportedOperationException(); }
	default boolean isSkyVisible(BlockPos pos) { throw new UnsupportedOperationException(); }
}
