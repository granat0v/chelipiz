package net.minecraft.block;

import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.fluid.FluidState;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.CollisionView;
import org.jspecify.annotations.Nullable;

public class EntityShapeContext implements ShapeContext {
	private boolean descending;
	private double minY;
	private boolean placement;
	private ItemStack heldItem;
	private boolean shouldTreatFluidAsCube;
	private Entity entity;
	public EntityShapeContext(boolean descending, boolean placement, double minY, ItemStack heldItem, boolean shouldTreatFluidAsCube, Entity entity) { throw new UnsupportedOperationException(); }
	public EntityShapeContext(Entity entity, boolean shouldTreatFluidAsCube, boolean placement) { throw new UnsupportedOperationException(); }
	public boolean isHolding(Item item) { throw new UnsupportedOperationException(); }
	public boolean shouldTreatFluidAsCube() { throw new UnsupportedOperationException(); }
	public boolean canWalkOnFluid(FluidState stateAbove, FluidState state) { throw new UnsupportedOperationException(); }
	public VoxelShape getCollisionShape(BlockState state, CollisionView world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public boolean isDescending() { throw new UnsupportedOperationException(); }
	public boolean isAbove(VoxelShape shape, BlockPos pos, boolean defaultValue) { throw new UnsupportedOperationException(); }
	public Entity getEntity() { throw new UnsupportedOperationException(); }
	public boolean isPlacement() { throw new UnsupportedOperationException(); }
	protected static class Absent extends EntityShapeContext {
		protected static ShapeContext INSTANCE;
		protected static ShapeContext TREAT_FLUID_AS_CUBE;
		public Absent(boolean shouldTreatFluidAsCube) { throw new UnsupportedOperationException(); }
		public boolean isAbove(VoxelShape shape, BlockPos pos, boolean defaultValue) { throw new UnsupportedOperationException(); }
		public Absent() {}
	}
	public EntityShapeContext() {}
}
