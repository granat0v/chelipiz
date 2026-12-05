package net.minecraft.client.gui.navigation;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

public interface Navigable {
	default int getNavigationOrder() { throw new UnsupportedOperationException(); }
}
