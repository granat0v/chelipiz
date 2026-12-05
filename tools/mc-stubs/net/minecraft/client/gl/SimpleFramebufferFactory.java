package net.minecraft.client.gl;

import com.mojang.blaze3d.systems.RenderSystem;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.util.ClosableFactory;

public record SimpleFramebufferFactory(int width, int height, boolean useDepth, int clearColor) implements ClosableFactory<Framebuffer> {
	public Framebuffer create() { throw new UnsupportedOperationException(); }
	public void prepare(Framebuffer framebuffer) { throw new UnsupportedOperationException(); }
	public void close(Framebuffer framebuffer) { throw new UnsupportedOperationException(); }
	public boolean equals(ClosableFactory<?> factory) { throw new UnsupportedOperationException(); }
}
