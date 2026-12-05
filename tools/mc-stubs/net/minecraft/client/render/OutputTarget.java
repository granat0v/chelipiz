package net.minecraft.client.render;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import org.jspecify.annotations.Nullable;
import java.util.function.Supplier;

public class OutputTarget {
	private String name;
	private Supplier< Framebuffer> framebuffer;
	public static OutputTarget MAIN_TARGET;
	public static OutputTarget OUTLINE_TARGET;
	public static OutputTarget WEATHER_TARGET;
	public static OutputTarget ITEM_ENTITY_TARGET;
	public OutputTarget(String name, Supplier< Framebuffer> framebuffer) { throw new UnsupportedOperationException(); }
	public Framebuffer getFramebuffer() { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public OutputTarget() {}
}
