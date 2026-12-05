package net.minecraft.client.render;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.Util;
import org.joml.Matrix4f;
import java.util.function.Supplier;

public class TextureTransform {
	public static double ATLAS_SCALE;
	private String name;
	private Supplier<Matrix4f> transformSupplier;
	public static TextureTransform DEFAULT_TEXTURING;
	public static TextureTransform GLINT_TEXTURING;
	public static TextureTransform ENTITY_GLINT_TEXTURING;
	public static TextureTransform ARMOR_ENTITY_GLINT_TEXTURING;
	public TextureTransform(String name, Supplier<Matrix4f> transformSupplier) { throw new UnsupportedOperationException(); }
	public Matrix4f getTransformSupplier() { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	private static Matrix4f getGlintTransformation(float scale) { throw new UnsupportedOperationException(); }
	public static final class OffsetTexturing extends TextureTransform {
		public OffsetTexturing(float du, float dv) { throw new UnsupportedOperationException(); }
		public OffsetTexturing() {}
	}
	public TextureTransform() {}
}
