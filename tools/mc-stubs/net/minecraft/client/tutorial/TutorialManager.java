package net.minecraft.client.tutorial;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.BlockState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.input.Input;
import net.minecraft.client.option.GameOptions;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;
import net.minecraft.util.ClickType;
import net.minecraft.util.Formatting;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.GameMode;
import org.jspecify.annotations.Nullable;

public class TutorialManager {
	private MinecraftClient client;
	private TutorialStepHandler currentHandler;
	public TutorialManager(MinecraftClient client, GameOptions options) { throw new UnsupportedOperationException(); }
	public void onMovement(Input input) { throw new UnsupportedOperationException(); }
	public void onUpdateMouse(double deltaX, double deltaY) { throw new UnsupportedOperationException(); }
	public void tick(ClientWorld world, HitResult hitResult) { throw new UnsupportedOperationException(); }
	public void onBlockBreaking(ClientWorld world, BlockPos pos, BlockState state, float progress) { throw new UnsupportedOperationException(); }
	public void onInventoryOpened() { throw new UnsupportedOperationException(); }
	public void onSlotUpdate(ItemStack stack) { throw new UnsupportedOperationException(); }
	public void destroyHandler() { throw new UnsupportedOperationException(); }
	public void createHandler() { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public void setStep(TutorialStep step) { throw new UnsupportedOperationException(); }
	public MinecraftClient getClient() { throw new UnsupportedOperationException(); }
	public boolean isInSurvival() { throw new UnsupportedOperationException(); }
	public static Text keyToText(String name) { throw new UnsupportedOperationException(); }
	public void onPickupSlotClick(ItemStack cursorStack, ItemStack slotStack, ClickType clickType) { throw new UnsupportedOperationException(); }
	public TutorialManager() {}
}
