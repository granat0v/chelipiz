package net.minecraft.block.entity;

import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.entity.ContainerUser;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.inventory.Inventory;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class EnderChestBlockEntity extends BlockEntity implements LidOpenable {
	private ChestLidAnimator lidAnimator;
	private ViewerCountManager stateManager;
	public EnderChestBlockEntity(BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	public static void clientTick(World world, BlockPos pos, BlockState state, EnderChestBlockEntity blockEntity) { throw new UnsupportedOperationException(); }
	public boolean onSyncedBlockEvent(int type, int data) { throw new UnsupportedOperationException(); }
	public void onOpen(ContainerUser user) { throw new UnsupportedOperationException(); }
	public void onClose(ContainerUser user) { throw new UnsupportedOperationException(); }
	public boolean canPlayerUse(PlayerEntity player) { throw new UnsupportedOperationException(); }
	public void onScheduledTick() { throw new UnsupportedOperationException(); }
	public float getAnimationProgress(float tickProgress) { throw new UnsupportedOperationException(); }
	public EnderChestBlockEntity() {}
}
