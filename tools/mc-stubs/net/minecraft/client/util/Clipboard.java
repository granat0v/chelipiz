package net.minecraft.client.util;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.text.TextVisitFactory;
import org.lwjgl.BufferUtils;
import org.lwjgl.glfw.GLFW;
import org.lwjgl.glfw.GLFWErrorCallback;
import org.lwjgl.glfw.GLFWErrorCallbackI;
import org.lwjgl.system.MemoryUtil;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;

public class Clipboard {
	public static int GLFW_FORMAT_UNAVAILABLE;
	private static int CLIPBOARD_BUFFER_CAPACITY;
	private ByteBuffer clipboardBuffer;
	public String get(Window window, GLFWErrorCallbackI errorCallback) { throw new UnsupportedOperationException(); }
	public void set(Window window, String text) { throw new UnsupportedOperationException(); }
	private static void writeToClipboard(Window window, ByteBuffer buffer, byte[] content) { throw new UnsupportedOperationException(); }
}
