package net.minecraft.screen;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.text.Text;

public final class SimpleNamedScreenHandlerFactory implements NamedScreenHandlerFactory {
	private Text name;
	private ScreenHandlerFactory baseFactory;
	public SimpleNamedScreenHandlerFactory(ScreenHandlerFactory baseFactory, Text name) { throw new UnsupportedOperationException(); }
	public Text getDisplayName() { throw new UnsupportedOperationException(); }
	public ScreenHandler createMenu(int syncId, PlayerInventory playerInventory, PlayerEntity player) { throw new UnsupportedOperationException(); }
	public SimpleNamedScreenHandlerFactory() {}
}
