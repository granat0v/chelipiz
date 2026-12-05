package net.minecraft.client.tutorial;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.BlockState;
import net.minecraft.client.input.Input;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.item.ItemStack;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;

public interface TutorialStepHandler {
	default void destroy() { throw new UnsupportedOperationException(); }
	default void tick() { throw new UnsupportedOperationException(); }
	default void onMovement(Input input) { throw new UnsupportedOperationException(); }
	default void onMouseUpdate(double deltaX, double deltaY) { throw new UnsupportedOperationException(); }
	default void onTarget(ClientWorld world, HitResult hitResult) { throw new UnsupportedOperationException(); }
	default void onBlockBreaking(ClientWorld client, BlockPos pos, BlockState state, float progress) { throw new UnsupportedOperationException(); }
	default void onInventoryOpened() { throw new UnsupportedOperationException(); }
	default void onSlotUpdate(ItemStack stack) { throw new UnsupportedOperationException(); }
}
