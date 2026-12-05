package net.minecraft.client.gui.screen.ingame;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.ScreenHandlerListener;

public class CreativeInventoryListener implements ScreenHandlerListener {
	private MinecraftClient client;
	public CreativeInventoryListener(MinecraftClient client) { throw new UnsupportedOperationException(); }
	public void onSlotUpdate(ScreenHandler handler, int slotId, ItemStack stack) { throw new UnsupportedOperationException(); }
	public void onPropertyUpdate(ScreenHandler handler, int property, int value) { throw new UnsupportedOperationException(); }
	public CreativeInventoryListener() {}
}
