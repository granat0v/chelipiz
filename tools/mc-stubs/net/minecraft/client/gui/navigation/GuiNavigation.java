package net.minecraft.client.gui.navigation;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

public interface GuiNavigation {
	NavigationDirection getDirection();
	public record Arrow(NavigationDirection direction) implements GuiNavigation {
		public NavigationDirection getDirection() { throw new UnsupportedOperationException(); }
	}
	public static class Down implements GuiNavigation {
		public NavigationDirection getDirection() { throw new UnsupportedOperationException(); }
	}
	public record Tab(boolean forward) implements GuiNavigation {
		public NavigationDirection getDirection() { throw new UnsupportedOperationException(); }
	}
}
