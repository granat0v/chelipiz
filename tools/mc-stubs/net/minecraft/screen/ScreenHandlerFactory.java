package net.minecraft.screen;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import org.jspecify.annotations.Nullable;

public interface ScreenHandlerFactory {
	ScreenHandler createMenu(int syncId, PlayerInventory playerInventory, PlayerEntity player);
}
