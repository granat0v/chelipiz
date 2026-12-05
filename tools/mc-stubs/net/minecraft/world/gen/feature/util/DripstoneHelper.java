package net.minecraft.world.gen.feature.util;

import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.PointedDripstoneBlock;
import net.minecraft.block.enums.Thickness;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.StructureWorldAccess;
import net.minecraft.world.WorldAccess;
import java.util.function.Consumer;

public class DripstoneHelper {
	public static double scaleHeightFromRadius(double radius, double scale, double heightScale, double bluntness) { throw new UnsupportedOperationException(); }
	public static boolean canGenerateBase(StructureWorldAccess world, BlockPos pos, int height) { throw new UnsupportedOperationException(); }
	public static boolean canGenerate(WorldAccess world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public static boolean canGenerateOrLava(WorldAccess world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public static void getDripstoneThickness(Direction direction, int height, boolean merge, Consumer<BlockState> callback) { throw new UnsupportedOperationException(); }
	public static void generatePointedDripstone(WorldAccess world, BlockPos pos, Direction direction, int height, boolean merge) { throw new UnsupportedOperationException(); }
	public static boolean generateDripstoneBlock(WorldAccess world, BlockPos pos) { throw new UnsupportedOperationException(); }
	private static BlockState getState(Direction direction, Thickness thickness) { throw new UnsupportedOperationException(); }
	public static boolean canReplaceOrLava(BlockState state) { throw new UnsupportedOperationException(); }
	public static boolean canReplace(BlockState state) { throw new UnsupportedOperationException(); }
	public static boolean canGenerate(BlockState state) { throw new UnsupportedOperationException(); }
	public static boolean cannotGenerate(BlockState state) { throw new UnsupportedOperationException(); }
	public static boolean canGenerateOrLava(BlockState state) { throw new UnsupportedOperationException(); }
}
