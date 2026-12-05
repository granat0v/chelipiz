package net.minecraft.client.util;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.logging.LogUtils;
import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import org.jspecify.annotations.Nullable;
import org.lwjgl.PointerBuffer;
import org.lwjgl.glfw.GLFW;
import org.lwjgl.glfw.GLFWMonitorCallback;
import org.slf4j.Logger;

public class MonitorTracker {
	private static Logger LOGGER;
	private Long2ObjectMap<Monitor> pointerToMonitorMap;
	private MonitorFactory monitorFactory;
	public MonitorTracker(MonitorFactory monitorFactory) { throw new UnsupportedOperationException(); }
	private void handleMonitorEvent(long monitorPointer, int event) { throw new UnsupportedOperationException(); }
	public Monitor getMonitor(long pointer) { throw new UnsupportedOperationException(); }
	public Monitor getMonitor(Window window) { throw new UnsupportedOperationException(); }
	public static int clamp(int value, int min, int max) { throw new UnsupportedOperationException(); }
	public void stop() { throw new UnsupportedOperationException(); }
	public MonitorTracker() {}
}
