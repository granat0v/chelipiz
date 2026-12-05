package net.minecraft.client.gui.cursor;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.util.Window;
import org.lwjgl.glfw.GLFW;

public class Cursor {
	public static Cursor DEFAULT;
	private String name;
	private long handle;
	public Cursor(String name, long handle) { throw new UnsupportedOperationException(); }
	public void applyTo(Window window) { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public static Cursor createStandard(int glfwShape, String name, Cursor fallback) { throw new UnsupportedOperationException(); }
	public Cursor() {}
}
