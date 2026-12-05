package net.minecraft.client.gui.navigation;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

public enum NavigationAxis {
	HORIZONTAL, VERTICAL;
	public NavigationAxis getOther() { throw new UnsupportedOperationException(); }
	public NavigationDirection getPositiveDirection() { throw new UnsupportedOperationException(); }
	public NavigationDirection getNegativeDirection() { throw new UnsupportedOperationException(); }
	public NavigationDirection getDirection(boolean positive) { throw new UnsupportedOperationException(); }
}
