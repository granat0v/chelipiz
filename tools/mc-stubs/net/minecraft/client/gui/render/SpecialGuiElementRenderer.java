package net.minecraft.client.gui.render;

import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.ProjectionType;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.textures.TextureFormat;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.render.state.GuiRenderState;
import net.minecraft.client.gui.render.state.TexturedQuadGuiElementRenderState;
import net.minecraft.client.gui.render.state.special.SpecialGuiElementRenderState;
import net.minecraft.client.render.ProjectionMatrix2;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.texture.TextureSetup;
import net.minecraft.client.util.math.MatrixStack;
import org.jspecify.annotations.Nullable;

public abstract class SpecialGuiElementRenderer<T> implements AutoCloseable {
	private static int TEXTURE_USAGE_FLAGS;
	private static int DEPTH_TEXTURE_USAGE_FLAGS;
	private static float PROJECTION_NEAR;
	private static float PROJECTION_FAR;
	protected VertexConsumerProvider.Immediate vertexConsumers;
	private GpuTexture texture;
	private GpuTextureView textureView;
	private GpuTexture depthTexture;
	private GpuTextureView depthTextureView;
	private ProjectionMatrix2 projectionMatrix;
	public SpecialGuiElementRenderer(VertexConsumerProvider.Immediate vertexConsumers) { throw new UnsupportedOperationException(); }
	public void render(T elementState, GuiRenderState state, int windowScaleFactor) { throw new UnsupportedOperationException(); }
	protected void renderElement(T element, GuiRenderState state) { throw new UnsupportedOperationException(); }
	private void prepareTextures(boolean closePrevious, int width, int height) { throw new UnsupportedOperationException(); }
	protected boolean shouldBypassScaling(T elementState) { throw new UnsupportedOperationException(); }
	protected float getYOffset(int height, int windowScaleFactor) { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	public abstract Class<T> getElementClass();
	protected abstract void render(T state, MatrixStack matrices);
	protected abstract String getName();
	public SpecialGuiElementRenderer() {}
}
