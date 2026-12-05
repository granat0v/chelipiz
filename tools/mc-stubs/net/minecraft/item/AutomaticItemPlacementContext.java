package net.minecraft.item;

import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

public class AutomaticItemPlacementContext extends ItemPlacementContext {
	private Direction facing;
	public AutomaticItemPlacementContext(World world, BlockPos pos, Direction facing, ItemStack stack, Direction side) { throw new UnsupportedOperationException(); }
	public BlockPos getBlockPos() { throw new UnsupportedOperationException(); }
	public boolean canPlace() { throw new UnsupportedOperationException(); }
	public boolean canReplaceExisting() { throw new UnsupportedOperationException(); }
	public Direction getPlayerLookDirection() { throw new UnsupportedOperationException(); }
	public Direction[] getPlacementDirections() { throw new UnsupportedOperationException(); }
	public Direction getHorizontalPlayerFacing() { throw new UnsupportedOperationException(); }
	public boolean shouldCancelInteraction() { throw new UnsupportedOperationException(); }
	public float getPlayerYaw() { throw new UnsupportedOperationException(); }
	public AutomaticItemPlacementContext() {}
}
