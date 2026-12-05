package net.minecraft.client.util;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.WindowSettings;
import org.jspecify.annotations.Nullable;

public final class WindowProvider implements AutoCloseable {
	private MinecraftClient client;
	private MonitorTracker monitorTracker;
	public WindowProvider(MinecraftClient client) { throw new UnsupportedOperationException(); }
	public Window createWindow(WindowSettings settings, String videoMode, String title) { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	public WindowProvider() {}
}
