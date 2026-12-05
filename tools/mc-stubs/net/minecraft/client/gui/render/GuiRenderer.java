package net.minecraft.client.gui.render;

import com.google.common.collect.ImmutableMap;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.ProjectionType;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.textures.TextureFormat;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.logging.LogUtils;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.SharedConstants;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextDrawable;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.MappableRingBuffer;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.ScreenRect;
import net.minecraft.client.gui.render.state.GlyphGuiElementRenderState;
import net.minecraft.client.gui.render.state.GuiRenderState;
import net.minecraft.client.gui.render.state.ItemGuiElementRenderState;
import net.minecraft.client.gui.render.state.SimpleGuiElementRenderState;
import net.minecraft.client.gui.render.state.TextGuiElementRenderState;
import net.minecraft.client.gui.render.state.TexturedQuadGuiElementRenderState;
import net.minecraft.client.gui.render.state.special.OversizedItemGuiElementRenderState;
import net.minecraft.client.gui.render.state.special.SpecialGuiElementRenderState;
import net.minecraft.client.render.BuiltBuffer;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.ProjectionMatrix2;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.command.RenderDispatcher;
import net.minecraft.client.render.item.KeyedItemRenderState;
import net.minecraft.client.texture.TextureSetup;
import net.minecraft.client.util.BufferAllocator;
import net.minecraft.client.util.Window;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.MathHelper;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector4f;
import org.jspecify.annotations.Nullable;
import org.lwjgl.system.MemoryUtil;
import org.slf4j.Logger;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import java.util.Set;
import java.util.function.Supplier;

public class GuiRenderer implements AutoCloseable {
	private static Logger LOGGER;
	private static float GUI_PROJECTION_NEAR;
	private static float GUI_PROJECTION_FAR;
	private static float ITEMS_PROJECTION_NEAR;
	private static float ITEMS_PROJECTION_FAR;
	private static float GUI_Z_TRANSLATION;
	public static int ITEM_SLOT_SIZE;
	private static int ITEM_ATLAS_MIN_SIZE;
	private static int ITEM_ATLAS_MAX_SIZE;
	private static int TEXTURE_USAGE_FLAGS;
	private static int DEPTH_TEXTURE_USAGE_FLAGS;
	private static int GPU_BUFFER_USAGE;
	public static float Z_NEAR;
	public static int MAX_Z;
	public static int MIN_Z;
	public static int INITIAL_LAYER;
	private static Comparator<ScreenRect> SCISSOR_AREA_COMPARATOR;
	private static Comparator<TextureSetup> TEXTURE_SETUP_COMPARATOR;
	private static Comparator<SimpleGuiElementRenderState> SIMPLE_ELEMENT_COMPARATOR;
	public GuiRenderState state;
	private Map<Object, RenderedItem> renderedItems;
	private Map<Object, OversizedItemGuiElementRenderer> oversizedItems;
	private List<Draw> draws;
	private List<Preparation> preparations;
	private BufferAllocator allocator;
	private Map<VertexFormat, MappableRingBuffer> bufferByVertexFormat;
	private ProjectionMatrix2 guiProjectionMatrix;
	private ProjectionMatrix2 itemsProjectionMatrix;
	private VertexConsumerProvider.Immediate vertexConsumers;
	private OrderedRenderCommandQueue commandQueue;
	private RenderDispatcher dispatcher;
	private Map<Class<? extends SpecialGuiElementRenderState>, SpecialGuiElementRenderer<?>> specialElementRenderers;
	private GpuTexture itemAtlasTexture;
	private GpuTextureView itemAtlasTextureView;
	private GpuTexture itemAtlasDepthTexture;
	private GpuTextureView itemAtlasDepthTextureView;
	private int itemAtlasX;
	private int itemAtlasY;
	private int windowScaleFactor;
	private int frame;
	private int blurLayer;
	private ScreenRect scissorArea;
	private RenderPipeline pipeline;
	private TextureSetup textureSetup;
	private BufferBuilder buffer;
	public GuiRenderer(GuiRenderState state, VertexConsumerProvider.Immediate vertexConsumers, OrderedRenderCommandQueue queue, RenderDispatcher dispatcher, List<SpecialGuiElementRenderer<?>> specialElementRenderers) { throw new UnsupportedOperationException(); }
	public void incrementFrame() { throw new UnsupportedOperationException(); }
	public void render(GpuBufferSlice fogBuffer) { throw new UnsupportedOperationException(); }
	private void clearOversizedItems() { throw new UnsupportedOperationException(); }
	private void prepare() { throw new UnsupportedOperationException(); }
	private void prepareSimpleElements(GuiRenderState.LayerFilter filter) { throw new UnsupportedOperationException(); }
	private void renderPreparedDraws(GpuBufferSlice fogBuffer) { throw new UnsupportedOperationException(); }
	private void renderRange(Supplier<String> nameSupplier, Framebuffer framebuffer, GpuBufferSlice fogBuffer, GpuBufferSlice dynamicTransformsBuffer, GpuBuffer indexBuffer, VertexFormat.IndexType indexType, int from, int to) { throw new UnsupportedOperationException(); }
	private void prepareSimpleElement(SimpleGuiElementRenderState elementState) { throw new UnsupportedOperationException(); }
	private void prepareTextElements() { throw new UnsupportedOperationException(); }
	private void prepareItemElements() { throw new UnsupportedOperationException(); }
	private void bakeItemToAtlas(ItemGuiElementRenderState elem, MatrixStack matrices, int itemPixelSize, int atlasSideLength, MutableBoolean atlasOverflow) { throw new UnsupportedOperationException(); }
	private void renderOversizedItems(int scaleFactor) { throw new UnsupportedOperationException(); }
	private void prepareSpecialElements() { throw new UnsupportedOperationException(); }
	private <T extends SpecialGuiElementRenderState>void prepareSpecialElement(T elementState, int scaleFactor) { throw new UnsupportedOperationException(); }
	private void prepareItemInitially(KeyedItemRenderState keyedState, MatrixStack matrices, int x, int y, int scale) { throw new UnsupportedOperationException(); }
	private void prepareItem(ItemGuiElementRenderState elem, float u, float v, int pixelsPerItem, int atlasSideLength) { throw new UnsupportedOperationException(); }
	private void createItemAtlas(int sideLength) { throw new UnsupportedOperationException(); }
	private int calcItemAtlasSideLength(int itemPixelSize) { throw new UnsupportedOperationException(); }
	private int getWindowScaleFactor() { throw new UnsupportedOperationException(); }
	private void onItemAtlasChanged() { throw new UnsupportedOperationException(); }
	private void endBuffer(BufferBuilder builder, RenderPipeline renderPipeline, TextureSetup texSetup, ScreenRect scissor) { throw new UnsupportedOperationException(); }
	private void finishPreparation() { throw new UnsupportedOperationException(); }
	private void initVertexBuffers() { throw new UnsupportedOperationException(); }
	private Object2IntMap<VertexFormat> collectVertexSizes() { throw new UnsupportedOperationException(); }
	private void renderDraw(Draw draw, com.mojang.blaze3d.systems.RenderPass pass, GpuBuffer indexBuffer, VertexFormat.IndexType indexType) { throw new UnsupportedOperationException(); }
	private BufferBuilder startBuffer(RenderPipeline renderPipeline) { throw new UnsupportedOperationException(); }
	private boolean scissorChanged(ScreenRect newScissor, ScreenRect currentScissor) { throw new UnsupportedOperationException(); }
	private void enableScissor(ScreenRect scissor, com.mojang.blaze3d.systems.RenderPass pass) { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	record Draw(GpuBuffer vertexBuffer, int baseVertex, VertexFormat.DrawMode mode, int indexCount, RenderPipeline pipeline, TextureSetup textureSetup, ScreenRect scissorArea) {
	}
	record Preparation(BuiltBuffer mesh, RenderPipeline pipeline, TextureSetup textureSetup, ScreenRect scissorArea) implements AutoCloseable {
		public void close() { throw new UnsupportedOperationException(); }
	}
	static final class RenderedItem {
		public int x;
		public int y;
		public float u;
		public float v;
		public int frame;
		public RenderedItem(int x, int y, float u, float v, int frame) { throw new UnsupportedOperationException(); }
		public RenderedItem() {}
	}
	public GuiRenderer() {}
}
