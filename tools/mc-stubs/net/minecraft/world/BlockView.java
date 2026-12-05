package net.minecraft.world;

import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import it.unimi.dsi.fastutil.longs.LongSet;
import net.fabricmc.fabric.api.blockview.v2.FabricBlockView;
import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.fluid.FluidState;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.*;
import net.minecraft.util.shape.VoxelShape;
import org.jspecify.annotations.Nullable;
import java.util.Optional;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Stream;

public interface BlockView extends HeightLimitView, FabricBlockView {
	public static final float COLLISION_EPSILON = 0f;
	BlockEntity getBlockEntity(BlockPos pos);
	default <T extends BlockEntity>Optional<T> getBlockEntity(BlockPos pos, BlockEntityType<T> type) { throw new UnsupportedOperationException(); }
	BlockState getBlockState(BlockPos pos);
	FluidState getFluidState(BlockPos pos);
	default int getLuminance(BlockPos pos) { throw new UnsupportedOperationException(); }
	default Stream<BlockState> getStatesInBox(Box box) { throw new UnsupportedOperationException(); }
	default BlockHitResult raycast(BlockStateRaycastContext context) { throw new UnsupportedOperationException(); }
	default BlockHitResult raycast(RaycastContext context) { throw new UnsupportedOperationException(); }
	default BlockHitResult raycastBlock(Vec3d start, Vec3d end, BlockPos pos, VoxelShape shape, BlockState state) { throw new UnsupportedOperationException(); }
	default double getDismountHeight(VoxelShape blockCollisionShape, Supplier<VoxelShape> belowBlockShapeGetter) { throw new UnsupportedOperationException(); }
	default double getDismountHeight(BlockPos pos) { throw new UnsupportedOperationException(); }
	static <T, C>T raycast(Vec3d start, Vec3d end, C context, BiFunction<C, BlockPos, T> blockHitFactory, Function<C, T> missFactory) { throw new UnsupportedOperationException(); }
	static boolean collectCollisionsBetween(Vec3d from, Vec3d to, Box box, BlockView.CollisionVisitor visitor) { throw new UnsupportedOperationException(); }
	private static int collectCollisionsBetween(LongSet visited, Vec3d delta, Box box, BlockView.CollisionVisitor visitor) { throw new UnsupportedOperationException(); }
	private static Vec3i toCollisionStepDirection(Vec3d delta) { throw new UnsupportedOperationException(); }
	interface CollisionVisitor {
		boolean visit(BlockPos pos, int version);
	}
}
