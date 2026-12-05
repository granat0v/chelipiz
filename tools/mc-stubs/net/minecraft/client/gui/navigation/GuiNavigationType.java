package net.minecraft.client.gui.navigation;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

public enum GuiNavigationType {
	NONE, MOUSE, KEYBOARD_ARROW, KEYBOARD_TAB;
	public boolean isMouse() { throw new UnsupportedOperationException(); }
	public boolean isKeyboard() { throw new UnsupportedOperationException(); }
}
