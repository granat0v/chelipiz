package net.minecraft.client.util;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import org.jspecify.annotations.Nullable;
import org.lwjgl.glfw.GLFWVidMode;
import org.lwjgl.glfw.GLFWVidMode.Buffer;
import java.util.Locale;
import java.util.Objects;
import java.util.Optional;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class VideoMode {
	private static Pattern PATTERN;
	private static int DEFAULT_REFRESH_RATE;
	private static int DEFAULT_BIT_DEPTH;
	private int width;
	private int height;
	private int redBits;
	private int greenBits;
	private int blueBits;
	private int refreshRate;
	public VideoMode(int width, int height, int redBits, int greenBits, int blueBits, int refreshRate) { throw new UnsupportedOperationException(); }
	public VideoMode(Buffer buffer) { throw new UnsupportedOperationException(); }
	public VideoMode(GLFWVidMode vidMode) { throw new UnsupportedOperationException(); }
	public int getWidth() { throw new UnsupportedOperationException(); }
	public int getHeight() { throw new UnsupportedOperationException(); }
	public int getRedBits() { throw new UnsupportedOperationException(); }
	public int getGreenBits() { throw new UnsupportedOperationException(); }
	public int getBlueBits() { throw new UnsupportedOperationException(); }
	public int getRefreshRate() { throw new UnsupportedOperationException(); }
	public boolean equals(Object o) { throw new UnsupportedOperationException(); }
	public int hashCode() { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public static Optional<VideoMode> fromString(String string) { throw new UnsupportedOperationException(); }
	public String asString() { throw new UnsupportedOperationException(); }
	public VideoMode() {}
}
