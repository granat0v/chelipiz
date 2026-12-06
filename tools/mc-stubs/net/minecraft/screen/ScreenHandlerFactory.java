package net.minecraft.screen;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
public interface ScreenHandlerFactory {
	ScreenHandler createMenu(int syncId, PlayerInventory playerInventory, PlayerEntity player);
}
