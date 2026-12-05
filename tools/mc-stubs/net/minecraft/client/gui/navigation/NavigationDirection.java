package net.minecraft.client.gui.navigation;

import it.unimi.dsi.fastutil.ints.IntComparator;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

public enum NavigationDirection {
	UP, DOWN, LEFT, RIGHT;
	private IntComparator comparator;
	public NavigationAxis getAxis() { throw new UnsupportedOperationException(); }
	public NavigationDirection getOpposite() { throw new UnsupportedOperationException(); }
	public boolean isPositive() { throw new UnsupportedOperationException(); }
	public boolean isAfter(int a, int b) { throw new UnsupportedOperationException(); }
	public boolean isBefore(int a, int b) { throw new UnsupportedOperationException(); }
	public IntComparator getComparator() { throw new UnsupportedOperationException(); }
}
