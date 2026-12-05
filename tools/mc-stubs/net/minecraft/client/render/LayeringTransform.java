package net.minecraft.client.render;

import com.mojang.blaze3d.systems.RenderSystem;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import org.joml.Matrix4fStack;
import org.jspecify.annotations.Nullable;
import java.util.function.Consumer;

public class LayeringTransform {
	private String name;
	private Consumer<Matrix4fStack> transform;
	public static LayeringTransform NO_LAYERING;
	public static LayeringTransform VIEW_OFFSET_Z_LAYERING;
	public static LayeringTransform VIEW_OFFSET_Z_LAYERING_FORWARD;
	public LayeringTransform(String name, Consumer<Matrix4fStack> transform) { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public Consumer<Matrix4fStack> getTransform() { throw new UnsupportedOperationException(); }
	public LayeringTransform() {}
}
