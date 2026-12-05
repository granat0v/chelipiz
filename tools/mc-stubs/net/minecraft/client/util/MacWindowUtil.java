package net.minecraft.client.util;

import com.sun.jna.Pointer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.resource.InputSupplier;
import org.lwjgl.glfw.GLFWNativeCocoa;
import java.io.IOException;
import java.io.InputStream;
import java.util.Locale;
import java.util.Optional;

public class MacWindowUtil {
	public static boolean IS_MAC;
	private static int STYLE_MASK_RESIZE_BIT;
	private static int FULLSCREEN_MASK;
	public static void toggleFullscreen(Window window) { throw new UnsupportedOperationException(); }
	public static void fixStyleMask(Window window) { throw new UnsupportedOperationException(); }
	private static Optional<Object> getCocoaWindow(Window window) { throw new UnsupportedOperationException(); }
	private static boolean isFullscreen(Object handle) { throw new UnsupportedOperationException(); }
	private static long getStyleMask(Object handle) { throw new UnsupportedOperationException(); }
	private static void toggleFullscreen(Object handle) { throw new UnsupportedOperationException(); }
	private static void sendMessage(Object handle, String selector, Object... args) { throw new UnsupportedOperationException(); }
	public static void setApplicationIconImage(InputSupplier<InputStream> iconSupplier) throws IOException { throw new UnsupportedOperationException(); }
}
