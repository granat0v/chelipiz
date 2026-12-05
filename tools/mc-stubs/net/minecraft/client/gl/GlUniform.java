package net.minecraft.client.gl;

import com.mojang.blaze3d.opengl.GlStateManager;
import com.mojang.blaze3d.textures.TextureFormat;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

public interface GlUniform extends AutoCloseable {
	default void close() { throw new UnsupportedOperationException(); }
	public record UniformBuffer(int blockBinding) implements GlUniform {
	}
	public record TexelBuffer(int location, int samplerIndex, TextureFormat format, int texture) implements GlUniform {
		public void close() { throw new UnsupportedOperationException(); }
	}
	public record Sampler(int location, int samplerIndex) implements GlUniform {
	}
}
