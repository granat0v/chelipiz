package net.minecraft.entity;

import net.minecraft.block.BlockState;
import net.minecraft.block.TrapdoorBlock;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.BlockView;
import net.minecraft.world.CollisionView;
import org.jspecify.annotations.Nullable;
import java.util.function.Function;

public class Dismounting {
	public static int[][] getDismountOffsets(Direction movementDirection) { throw new UnsupportedOperationException(); }
	public static boolean canDismountInBlock(double height) { throw new UnsupportedOperationException(); }
	public static boolean canPlaceEntityAt(CollisionView world, LivingEntity entity, Box targetBox) { throw new UnsupportedOperationException(); }
	public static boolean canPlaceEntityAt(CollisionView world, Vec3d offset, LivingEntity entity, EntityPose pose) { throw new UnsupportedOperationException(); }
	public static VoxelShape getCollisionShape(BlockView world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public static double getCeilingHeight(BlockPos pos, int maxDistance, Function<BlockPos, VoxelShape> collisionShapeGetter) { throw new UnsupportedOperationException(); }
	public static Vec3d findRespawnPos(EntityType<?> entityType, CollisionView world, BlockPos pos, boolean ignoreInvalidPos) { throw new UnsupportedOperationException(); }
}
