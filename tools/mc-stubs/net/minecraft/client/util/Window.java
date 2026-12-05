package net.minecraft.client.util;

import com.mojang.blaze3d.platform.GLX;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.logging.LogUtils;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.WindowEventHandler;
import net.minecraft.client.WindowSettings;
import net.minecraft.client.gui.cursor.Cursor;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.util.tracy.TracyFrameCapturer;
import net.minecraft.resource.InputSupplier;
import net.minecraft.resource.ResourcePack;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.crash.CrashReport;
import net.minecraft.util.crash.CrashReportSection;
import org.jspecify.annotations.Nullable;
import org.lwjgl.PointerBuffer;
import org.lwjgl.glfw.*;
import org.lwjgl.glfw.GLFWImage.Buffer;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.system.MemoryUtil;
import org.lwjgl.util.tinyfd.TinyFileDialogs;
import org.slf4j.Logger;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.function.BiConsumer;

public final class Window implements AutoCloseable {
	private static Logger LOGGER;
	public static int FRAMEBUFFER_WIDTH_SCALE;
	public static int FRAMEBUFFER_HEIGHT_SCALE;
	private static int GLFW_PLATFORM_WIN32;
	private static int GLFW_PLATFORM_COCOA;
	private static int GLFW_PLATFORM_WAYLAND;
	private static int GLFW_PLATFORM_X11;
	private static int GLFW_PLATFORM_NULL;
	private static int GLFW_CONTEXT_VERSION_MAJOR_HINT;
	private static int GLFW_CONTEXT_VERSION_MINOR_HINT;
	private static int GLFW_OPENGL_PROFILE_HINT;
	private static int GLFW_OPENGL_FORWARD_COMPAT_HINT;
	private static int GLFW_CLIENT_API_HINT;
	private static int GLFW_OPENGL_DEBUG_CONTEXT_HINT;
	private static int GLFW_CLIENT_API_OPENGL;
	private static int GLFW_OPENGL_DEBUG_CONTEXT_VALUE;
	private static int GLFW_CONTEXT_VERSION_MAJOR_VALUE;
	private static int GLFW_CONTEXT_VERSION_MINOR_VALUE;
	private static int GLFW_OPENGL_CORE_PROFILE;
	private static int GLFW_TRUE;
	private static int DEFAULT_COLOR_BITS;
	private static int DEFAULT_REFRESH_RATE;
	private static float MIN_LINE_WIDTH;
	private static int REFERENCE_WIDTH_FOR_LINE;
	private GLFWErrorCallback errorCallback;
	private WindowEventHandler eventHandler;
	private MonitorTracker monitorTracker;
	private long handle;
	private int windowedX;
	private int windowedY;
	private int windowedWidth;
	private int windowedHeight;
	private Optional<VideoMode> fullscreenVideoMode;
	private boolean fullscreen;
	private boolean currentFullscreen;
	private int x;
	private int y;
	private int width;
	private int height;
	private int framebufferWidth;
	private int framebufferHeight;
	private int scaledWidth;
	private int scaledHeight;
	private int scaleFactor;
	private String phase;
	private boolean fullscreenVideoModeDirty;
	private boolean vsync;
	private boolean minimized;
	private boolean zeroWidthOrHeight;
	private boolean allowCursorChanges;
	private Cursor cursor;
	public Window(WindowEventHandler eventHandler, MonitorTracker monitorTracker, WindowSettings settings, String fullscreenVideoModeString, String title) { throw new UnsupportedOperationException(); }
	public static String getGlfwPlatform() { throw new UnsupportedOperationException(); }
	public int getRefreshRate() { throw new UnsupportedOperationException(); }
	public boolean shouldClose() { throw new UnsupportedOperationException(); }
	public static void acceptError(BiConsumer<Integer, String> consumer) { throw new UnsupportedOperationException(); }
	public void setIcon(ResourcePack resourcePack, Icons icons) throws IOException { throw new UnsupportedOperationException(); }
	public void setPhase(String phase) { throw new UnsupportedOperationException(); }
	private void throwOnGlError() { throw new UnsupportedOperationException(); }
	private static void throwGlError(int error, long description) { throw new UnsupportedOperationException(); }
	public void logGlError(int error, long description) { throw new UnsupportedOperationException(); }
	public void logOnGlError() { throw new UnsupportedOperationException(); }
	public void setVsync(boolean vsync) { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	private void onWindowPosChanged(long window, int newX, int newY) { throw new UnsupportedOperationException(); }
	private void onFramebufferSizeChanged(long window, int newWidth, int newHeight) { throw new UnsupportedOperationException(); }
	private void updateFramebufferSize() { throw new UnsupportedOperationException(); }
	private void onWindowSizeChanged(long window, int newWidth, int newHeight) { throw new UnsupportedOperationException(); }
	private void onWindowFocusChanged(long window, boolean focused) { throw new UnsupportedOperationException(); }
	private void onCursorEnterChanged(long window, boolean entered) { throw new UnsupportedOperationException(); }
	private void onMinimizeChanged(long window, boolean isMinimized) { throw new UnsupportedOperationException(); }
	public void swapBuffers(TracyFrameCapturer capturer) { throw new UnsupportedOperationException(); }
	public Optional<VideoMode> getFullscreenVideoMode() { throw new UnsupportedOperationException(); }
	public void setFullscreenVideoMode(Optional<VideoMode> newVideoMode) { throw new UnsupportedOperationException(); }
	public void applyFullscreenVideoMode() { throw new UnsupportedOperationException(); }
	private void updateWindowRegion() { throw new UnsupportedOperationException(); }
	public void toggleFullscreen() { throw new UnsupportedOperationException(); }
	public void setWindowedSize(int newWidth, int newHeight) { throw new UnsupportedOperationException(); }
	private void updateFullscreen(boolean enableVsync, TracyFrameCapturer capturer) { throw new UnsupportedOperationException(); }
	public int calculateScaleFactor(int guiScale, boolean forceUnicodeFont) { throw new UnsupportedOperationException(); }
	public void setScaleFactor(int newScaleFactor) { throw new UnsupportedOperationException(); }
	public void setTitle(String title) { throw new UnsupportedOperationException(); }
	public long getHandle() { throw new UnsupportedOperationException(); }
	public boolean isFullscreen() { throw new UnsupportedOperationException(); }
	public boolean isMinimized() { throw new UnsupportedOperationException(); }
	public int getFramebufferWidth() { throw new UnsupportedOperationException(); }
	public int getFramebufferHeight() { throw new UnsupportedOperationException(); }
	public void setFramebufferWidth(int framebufferWidth) { throw new UnsupportedOperationException(); }
	public void setFramebufferHeight(int framebufferHeight) { throw new UnsupportedOperationException(); }
	public int getWidth() { throw new UnsupportedOperationException(); }
	public int getHeight() { throw new UnsupportedOperationException(); }
	public int getScaledWidth() { throw new UnsupportedOperationException(); }
	public int getScaledHeight() { throw new UnsupportedOperationException(); }
	public int getX() { throw new UnsupportedOperationException(); }
	public int getY() { throw new UnsupportedOperationException(); }
	public int getScaleFactor() { throw new UnsupportedOperationException(); }
	public Monitor getMonitor() { throw new UnsupportedOperationException(); }
	public void setRawMouseMotion(boolean rawMouseMotion) { throw new UnsupportedOperationException(); }
	public void setCloseCallback(Runnable callback) { throw new UnsupportedOperationException(); }
	public boolean hasZeroWidthOrHeight() { throw new UnsupportedOperationException(); }
	public void setAllowCursorChanges(boolean allowCursorChanges) { throw new UnsupportedOperationException(); }
	public void setCursor(Cursor newCursor) { throw new UnsupportedOperationException(); }
	public float getMinimumLineWidth() { throw new UnsupportedOperationException(); }
	public static class GlErroredException extends GlException {
		public GlErroredException(String message) { throw new UnsupportedOperationException(); }
		public GlErroredException() {}
	}
	public Window() {}
}
