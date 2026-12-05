package net.minecraft.client.gui;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.navigation.NavigationAxis;
import net.minecraft.client.gui.navigation.NavigationDirection;

public record ScreenPos(int x, int y) {
	public static ScreenPos of(NavigationAxis axis, int sameAxis, int otherAxis) { throw new UnsupportedOperationException(); }
	public ScreenPos add(NavigationDirection direction) { throw new UnsupportedOperationException(); }
	public int getComponent(NavigationAxis axis) { throw new UnsupportedOperationException(); }
}
