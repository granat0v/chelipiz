package net.minecraft.client.render;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gl.RenderPipelines;
import java.util.Locale;

public enum BlockRenderLayer {
	SOLID, CUTOUT, TRANSLUCENT, TRIPWIRE;
	BlockRenderLayer() {}
	private RenderPipeline pipeline;
	private int size;
	private boolean translucent;
	private String name;
	BlockRenderLayer(RenderPipeline pipeline, int size, boolean mipmap) { throw new UnsupportedOperationException(); }
	public RenderPipeline getPipeline() { throw new UnsupportedOperationException(); }
	public int getBufferSize() { throw new UnsupportedOperationException(); }
	public String getName() { throw new UnsupportedOperationException(); }
	public boolean isTranslucent() { throw new UnsupportedOperationException(); }
}
