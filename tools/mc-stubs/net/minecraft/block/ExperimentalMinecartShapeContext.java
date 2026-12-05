package net.minecraft.block;

import net.minecraft.block.enums.RailShape;
import net.minecraft.entity.vehicle.AbstractMinecartEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.CollisionView;
import org.jspecify.annotations.Nullable;

public class ExperimentalMinecartShapeContext extends EntityShapeContext {
	private BlockPos belowPos;
	private BlockPos ascendingPos;
	public ExperimentalMinecartShapeContext(AbstractMinecartEntity minecart, boolean collidesWithFluid) { throw new UnsupportedOperationException(); }
	private void setIgnoredPositions(AbstractMinecartEntity minecart) { throw new UnsupportedOperationException(); }
	public VoxelShape getCollisionShape(BlockState state, CollisionView world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public ExperimentalMinecartShapeContext() {}
}
