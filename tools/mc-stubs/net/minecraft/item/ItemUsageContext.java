package net.minecraft.item;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import org.jspecify.annotations.Nullable;

public class ItemUsageContext {
	private PlayerEntity player;
	private Hand hand;
	private BlockHitResult hit;
	private World world;
	private ItemStack stack;
	public ItemUsageContext(PlayerEntity player, Hand hand, BlockHitResult hit) { throw new UnsupportedOperationException(); }
	public ItemUsageContext(World world, PlayerEntity player, Hand hand, ItemStack stack, BlockHitResult hit) { throw new UnsupportedOperationException(); }
	protected final BlockHitResult getHitResult() { throw new UnsupportedOperationException(); }
	public BlockPos getBlockPos() { throw new UnsupportedOperationException(); }
	public Direction getSide() { throw new UnsupportedOperationException(); }
	public Vec3d getHitPos() { throw new UnsupportedOperationException(); }
	public boolean hitsInsideBlock() { throw new UnsupportedOperationException(); }
	public ItemStack getStack() { throw new UnsupportedOperationException(); }
	public PlayerEntity getPlayer() { throw new UnsupportedOperationException(); }
	public Hand getHand() { throw new UnsupportedOperationException(); }
	public World getWorld() { throw new UnsupportedOperationException(); }
	public Direction getHorizontalPlayerFacing() { throw new UnsupportedOperationException(); }
	public boolean shouldCancelInteraction() { throw new UnsupportedOperationException(); }
	public float getPlayerYaw() { throw new UnsupportedOperationException(); }
	public ItemUsageContext() {}
}
