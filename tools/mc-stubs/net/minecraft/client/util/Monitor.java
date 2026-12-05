package net.minecraft.client.util;

import com.google.common.collect.Lists;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import org.lwjgl.glfw.GLFW;
import org.lwjgl.glfw.GLFWVidMode;
import org.lwjgl.glfw.GLFWVidMode.Buffer;
import java.util.List;
import java.util.Locale;
import java.util.Optional;

public final class Monitor {
	private static int MIN_COLOR_BITS;
	private long handle;
	private List<VideoMode> videoModes;
	private VideoMode currentVideoMode;
	private int x;
	private int y;
	public Monitor(long handle) { throw new UnsupportedOperationException(); }
	public void populateVideoModes() { throw new UnsupportedOperationException(); }
	public VideoMode findClosestVideoMode(Optional<VideoMode> requested) { throw new UnsupportedOperationException(); }
	public int findClosestVideoModeIndex(VideoMode videoMode) { throw new UnsupportedOperationException(); }
	public VideoMode getCurrentVideoMode() { throw new UnsupportedOperationException(); }
	public int getViewportX() { throw new UnsupportedOperationException(); }
	public int getViewportY() { throw new UnsupportedOperationException(); }
	public VideoMode getVideoMode(int index) { throw new UnsupportedOperationException(); }
	public int getVideoModeCount() { throw new UnsupportedOperationException(); }
	public long getHandle() { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public Monitor() {}
}
