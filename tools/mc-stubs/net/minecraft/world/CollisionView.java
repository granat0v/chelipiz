package net.minecraft.world;

import com.google.common.collect.Iterables;
import net.minecraft.block.BlockState;
import net.minecraft.block.ShapeContext;
import net.minecraft.entity.Entity;
import net.minecraft.util.function.BooleanBiFunction;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.border.WorldBorder;
import org.jspecify.annotations.Nullable;
import java.util.List;
import java.util.Optional;
import java.util.stream.StreamSupport;

public interface CollisionView extends BlockView {
	WorldBorder getWorldBorder();
	BlockView getChunkAsView(int chunkX, int chunkZ);
	default boolean doesNotIntersectEntities(Entity except, VoxelShape shape) { throw new UnsupportedOperationException(); }
	default boolean canPlace(BlockState state, BlockPos pos, ShapeContext context) { throw new UnsupportedOperationException(); }
	default boolean doesNotIntersectEntities(Entity entity) { throw new UnsupportedOperationException(); }
	default boolean isSpaceEmpty(Box box) { throw new UnsupportedOperationException(); }
	default boolean isSpaceEmpty(Entity entity) { throw new UnsupportedOperationException(); }
	default boolean isSpaceEmpty(Entity entity, Box box) { throw new UnsupportedOperationException(); }
	default boolean isSpaceEmpty(Entity entity, Box box, boolean checkFluid) { throw new UnsupportedOperationException(); }
	default boolean isBlockSpaceEmpty(Entity entity, Box box) { throw new UnsupportedOperationException(); }
	default boolean hasNoBlockOrFluidCollisions(Entity entity, Box box, boolean includeFluid) { throw new UnsupportedOperationException(); }
	default boolean hasNoEntityCollisions(Entity entity, Box box) { throw new UnsupportedOperationException(); }
	default boolean isWithinWorldBorder(Entity entity, Box box) { throw new UnsupportedOperationException(); }
	List<VoxelShape> getEntityCollisions(Entity entity, Box box);
	default Iterable<VoxelShape> getCollisions(Entity entity, Box box) { throw new UnsupportedOperationException(); }
	default Iterable<VoxelShape> getCollisions(Entity entity, Box box, Vec3d pos) { throw new UnsupportedOperationException(); }
	default Iterable<VoxelShape> getBlockCollisions(Entity entity, Box box) { throw new UnsupportedOperationException(); }
	default Iterable<VoxelShape> getBlockOrFluidCollisions(Entity entity, Box box) { throw new UnsupportedOperationException(); }
	private Iterable<VoxelShape> getBlockOrFluidCollisions(ShapeContext shapeContext, Box box) { throw new UnsupportedOperationException(); }
	private VoxelShape getWorldBorderCollisions(Entity entity, Box box) { throw new UnsupportedOperationException(); }
	default BlockHitResult getCollisionsIncludingWorldBorder(RaycastContext context) { throw new UnsupportedOperationException(); }
	default boolean canCollide(Entity entity, Box box) { throw new UnsupportedOperationException(); }
	default Optional<BlockPos> findSupportingBlockPos(Entity entity, Box box) { throw new UnsupportedOperationException(); }
	default Optional<Vec3d> findClosestCollision(Entity entity, VoxelShape shape, Vec3d target, double x, double y, double z) { throw new UnsupportedOperationException(); }
}
