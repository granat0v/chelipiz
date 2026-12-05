package net.minecraft.world.dimension;

import net.minecraft.block.AbstractBlock;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.NetherPortalBlock;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityDimensions;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.*;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.BlockLocating;
import net.minecraft.world.BlockView;
import net.minecraft.world.WorldAccess;
import org.apache.commons.lang3.mutable.MutableInt;
import org.jspecify.annotations.Nullable;
import java.util.Optional;
import java.util.function.Predicate;

public class NetherPortal {
	public static int MAX_WIDTH;
	public static int MAX_HEIGHT;
	private static int MIN_WIDTH;
	private static int MIN_HEIGHT;
	private static float FALLBACK_THRESHOLD;
	private static double HEIGHT_STRETCH;
	private static AbstractBlock.ContextPredicate IS_VALID_FRAME_BLOCK;
	private Direction.Axis axis;
	private Direction negativeDir;
	private int foundPortalBlocks;
	private BlockPos lowerCorner;
	private int height;
	private int width;
	public NetherPortal(Direction.Axis axis, int foundPortalBlocks, Direction negativeDir, BlockPos lowerCorner, int width, int height) { throw new UnsupportedOperationException(); }
	public static Optional<NetherPortal> getNewPortal(WorldAccess world, BlockPos pos, Direction.Axis firstCheckedAxis) { throw new UnsupportedOperationException(); }
	public static Optional<NetherPortal> getOrEmpty(WorldAccess world, BlockPos pos, Predicate<NetherPortal> validator, Direction.Axis firstCheckedAxis) { throw new UnsupportedOperationException(); }
	public static NetherPortal getOnAxis(BlockView world, BlockPos pos, Direction.Axis axis) { throw new UnsupportedOperationException(); }
	private static BlockPos getLowerCorner(BlockView world, Direction direction, BlockPos pos) { throw new UnsupportedOperationException(); }
	private static int getValidatedWidth(BlockView world, BlockPos lowerCorner, Direction negativeDir) { throw new UnsupportedOperationException(); }
	private static int getWidth(BlockView world, BlockPos lowerCorner, Direction negativeDir) { throw new UnsupportedOperationException(); }
	private static int getHeight(BlockView world, BlockPos lowerCorner, Direction negativeDir, int width, MutableInt foundPortalBlocks) { throw new UnsupportedOperationException(); }
	private static boolean isHorizontalFrameValid(BlockView world, BlockPos lowerCorner, Direction direction, BlockPos.Mutable pos, int width, int height) { throw new UnsupportedOperationException(); }
	private static int getPotentialHeight(BlockView world, BlockPos lowerCorner, Direction negativeDir, BlockPos.Mutable pos, int width, MutableInt foundPortalBlocks) { throw new UnsupportedOperationException(); }
	private static boolean validStateInsidePortal(BlockState state) { throw new UnsupportedOperationException(); }
	public boolean isValid() { throw new UnsupportedOperationException(); }
	public void createPortal(WorldAccess world) { throw new UnsupportedOperationException(); }
	public boolean wasAlreadyValid() { throw new UnsupportedOperationException(); }
	public static Vec3d entityPosInPortal(BlockLocating.Rectangle portalRect, Direction.Axis portalAxis, Vec3d entityPos, EntityDimensions entityDimensions) { throw new UnsupportedOperationException(); }
	public static Vec3d findOpenPosition(Vec3d fallback, ServerWorld world, Entity entity, EntityDimensions dimensions) { throw new UnsupportedOperationException(); }
	public NetherPortal() {}
}
