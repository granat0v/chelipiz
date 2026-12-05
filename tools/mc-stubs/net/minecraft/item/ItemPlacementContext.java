package net.minecraft.item;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import org.jspecify.annotations.Nullable;

public class ItemPlacementContext extends ItemUsageContext {
	private BlockPos placementPos;
	protected boolean canReplaceExisting;
	public ItemPlacementContext(PlayerEntity player, Hand hand, ItemStack stack, BlockHitResult hitResult) { throw new UnsupportedOperationException(); }
	public ItemPlacementContext(ItemUsageContext context) { throw new UnsupportedOperationException(); }
	public ItemPlacementContext(World world, PlayerEntity player, Hand hand, ItemStack stack, BlockHitResult hitResult) { throw new UnsupportedOperationException(); }
	public static ItemPlacementContext offset(ItemPlacementContext context, BlockPos pos, Direction side) { throw new UnsupportedOperationException(); }
	public BlockPos getBlockPos() { throw new UnsupportedOperationException(); }
	public boolean canPlace() { throw new UnsupportedOperationException(); }
	public boolean canReplaceExisting() { throw new UnsupportedOperationException(); }
	public Direction getPlayerLookDirection() { throw new UnsupportedOperationException(); }
	public Direction getVerticalPlayerLookDirection() { throw new UnsupportedOperationException(); }
	public Direction[] getPlacementDirections() { throw new UnsupportedOperationException(); }
	public ItemPlacementContext() {}
}
