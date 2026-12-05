package net.minecraft.client.render;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import java.util.Locale;

public enum BlockRenderLayerGroup {
	OPAQUE, TRANSLUCENT, TRIPWIRE;
	BlockRenderLayerGroup() {}
	private String name;
	private BlockRenderLayer[] layers;
	BlockRenderLayerGroup(BlockRenderLayer... layers) { throw new UnsupportedOperationException(); }
	public String getName() { throw new UnsupportedOperationException(); }
	public BlockRenderLayer[] getLayers() { throw new UnsupportedOperationException(); }
	public Framebuffer getFramebuffer() { throw new UnsupportedOperationException(); }
}
