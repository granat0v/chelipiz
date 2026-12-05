package com.mojang.blaze3d.platform;

import com.google.common.base.Joiner;
import com.google.common.collect.Lists;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.logging.LogUtils;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.util.Window;
import net.minecraft.util.annotation.DeobfuscateClass;
import org.jspecify.annotations.Nullable;
import org.lwjgl.Version;
import org.lwjgl.glfw.GLFW;
import org.lwjgl.glfw.GLFWErrorCallback;
import org.lwjgl.glfw.GLFWErrorCallbackI;
import org.lwjgl.glfw.GLFWVidMode;
import org.lwjgl.system.MemoryUtil;
import org.slf4j.Logger;
import oshi.SystemInfo;
import oshi.hardware.CentralProcessor;
import java.util.List;
import java.util.Locale;
import java.util.function.Consumer;
import java.util.function.LongSupplier;
import java.util.function.Supplier;

public class GLX {
	private static Logger LOGGER;
	private static String cpuInfo;
	public static int _getRefreshRate(Window window) { throw new UnsupportedOperationException(); }
	public static String _getLWJGLVersion() { throw new UnsupportedOperationException(); }
	public static LongSupplier _initGlfw() { throw new UnsupportedOperationException(); }
	public static void _setGlfwErrorCallback(GLFWErrorCallbackI callback) { throw new UnsupportedOperationException(); }
	public static boolean _shouldClose(Window window) { throw new UnsupportedOperationException(); }
	public static String _getCpuInfo() { throw new UnsupportedOperationException(); }
	public static <T>T make(Supplier<T> factory) { throw new UnsupportedOperationException(); }
	public static <T>T make(T object, Consumer<T> initializer) { throw new UnsupportedOperationException(); }
}
