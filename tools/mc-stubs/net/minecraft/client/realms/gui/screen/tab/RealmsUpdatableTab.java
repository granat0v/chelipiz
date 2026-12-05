package net.minecraft.client.realms.gui.screen.tab;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.realms.dto.RealmsServer;

public interface RealmsUpdatableTab {
	void update(RealmsServer server);
	default void onLoaded(RealmsServer server) { throw new UnsupportedOperationException(); }
	default void onUnloaded(RealmsServer server) { throw new UnsupportedOperationException(); }
}
