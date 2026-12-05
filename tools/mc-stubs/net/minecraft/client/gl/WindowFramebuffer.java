package net.minecraft.client.gl;

import com.google.common.collect.ImmutableList;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.TextureFormat;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.util.TextureAllocationException;
import org.jspecify.annotations.Nullable;
import java.util.List;
import java.util.Objects;

public class WindowFramebuffer extends Framebuffer {
	public static int DEFAULT_WIDTH;
	public static int DEFAULT_HEIGHT;
	private static int TEXTURE_USAGE_FLAGS;
	static Size DEFAULT;
	public WindowFramebuffer(int width, int height) { throw new UnsupportedOperationException(); }
	private void init(int width, int height) { throw new UnsupportedOperationException(); }
	private Size findSuitableSize(int width, int height) { throw new UnsupportedOperationException(); }
	private GpuTexture createColorAttachment(Size size) { throw new UnsupportedOperationException(); }
	private GpuTexture createDepthAttachment(Size size) { throw new UnsupportedOperationException(); }
	static class Size {
		public int width;
		public int height;
		public Size(int width, int height) { throw new UnsupportedOperationException(); }
		static List<Size> findCompatible(int width, int height) { throw new UnsupportedOperationException(); }
		public boolean equals(Object o) { throw new UnsupportedOperationException(); }
		public int hashCode() { throw new UnsupportedOperationException(); }
		public String toString() { throw new UnsupportedOperationException(); }
		public Size() {}
	}
	public WindowFramebuffer() {}
}
