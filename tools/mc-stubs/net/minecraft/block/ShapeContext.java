package net.minecraft.block;

import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.vehicle.AbstractMinecartEntity;
import net.minecraft.fluid.FluidState;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.CollisionView;
import org.jspecify.annotations.Nullable;

public interface ShapeContext {
	static ShapeContext absent() { throw new UnsupportedOperationException(); }
	static ShapeContext absentTreatingFluidAsCube() { throw new UnsupportedOperationException(); }
	static ShapeContext of(Entity entity) { throw new UnsupportedOperationException(); }
	static ShapeContext of(Entity entity, boolean shouldTreatFluidAsCube) { throw new UnsupportedOperationException(); }
	static ShapeContext ofPlacement(PlayerEntity player) { throw new UnsupportedOperationException(); }
	static ShapeContext ofCollision(Entity entity, double y) { throw new UnsupportedOperationException(); }
	boolean isDescending();
	boolean isAbove(VoxelShape shape, BlockPos pos, boolean defaultValue);
	boolean isHolding(Item item);
	boolean shouldTreatFluidAsCube();
	boolean canWalkOnFluid(FluidState stateAbove, FluidState state);
	VoxelShape getCollisionShape(BlockState state, CollisionView world, BlockPos pos);
	default boolean isPlacement() { throw new UnsupportedOperationException(); }
}
