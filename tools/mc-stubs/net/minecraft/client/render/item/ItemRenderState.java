package net.minecraft.client.render.item;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.rendering.v1.FabricRenderState;
import net.fabricmc.fabric.api.renderer.v1.render.FabricLayerRenderState;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.item.model.special.SpecialModelRenderer;
import net.minecraft.client.render.model.BakedQuad;
import net.minecraft.client.render.model.json.Transformation;
import net.minecraft.client.texture.Sprite;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemDisplayContext;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.random.Random;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector3fc;
import org.jspecify.annotations.Nullable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Supplier;

public class ItemRenderState implements FabricRenderState {
	public ItemDisplayContext displayContext;
	private int layerCount;
	private boolean animated;
	private boolean oversizedInGui;
	private Box cachedModelBoundingBox;
	private ItemRenderState.LayerRenderState[] layers;
	public void addLayers(int add) { throw new UnsupportedOperationException(); }
	public ItemRenderState.LayerRenderState newLayer() { throw new UnsupportedOperationException(); }
	public void clear() { throw new UnsupportedOperationException(); }
	public void markAnimated() { throw new UnsupportedOperationException(); }
	public boolean isAnimated() { throw new UnsupportedOperationException(); }
	public void addModelKey(Object modelKey) { throw new UnsupportedOperationException(); }
	private ItemRenderState.LayerRenderState getFirstLayer() { throw new UnsupportedOperationException(); }
	public boolean isEmpty() { throw new UnsupportedOperationException(); }
	public boolean isSideLit() { throw new UnsupportedOperationException(); }
	public Sprite getParticleSprite(Random random) { throw new UnsupportedOperationException(); }
	public void load(Consumer<Vector3fc> posConsumer) { throw new UnsupportedOperationException(); }
	public void render(MatrixStack matrices, OrderedRenderCommandQueue orderedRenderCommandQueue, int light, int overlay, int seed) { throw new UnsupportedOperationException(); }
	public Box getModelBoundingBox() { throw new UnsupportedOperationException(); }
	public void setOversizedInGui(boolean oversizedInGui) { throw new UnsupportedOperationException(); }
	public boolean isOversizedInGui() { throw new UnsupportedOperationException(); }
	public enum Glint {
		NONE, STANDARD, SPECIAL;
	}
	public class LayerRenderState implements FabricLayerRenderState, FabricRenderState {
		private static Vector3fc[] EMPTY;
		public static Supplier<Vector3fc[]> DEFAULT;
		private List<BakedQuad> quads;
		public boolean useLight;
		public Sprite particle;
		public Transformation transform;
		private RenderLayer renderLayer;
		private ItemRenderState.Glint glint;
		private int[] tints;
		private SpecialModelRenderer<Object> specialModelType;
		private Object data;
		public Supplier<Vector3fc[]> vertices;
		public void clear() { throw new UnsupportedOperationException(); }
		public List<BakedQuad> getQuads() { throw new UnsupportedOperationException(); }
		public void setRenderLayer(RenderLayer layer) { throw new UnsupportedOperationException(); }
		public void setUseLight(boolean useLight) { throw new UnsupportedOperationException(); }
		public void setVertices(Supplier<Vector3fc[]> vertices) { throw new UnsupportedOperationException(); }
		public void setParticle(Sprite particle) { throw new UnsupportedOperationException(); }
		public void setTransform(Transformation transform) { throw new UnsupportedOperationException(); }
		public <T>void setSpecialModel(SpecialModelRenderer<T> specialModelType, T data) { throw new UnsupportedOperationException(); }
		private static SpecialModelRenderer<Object> eraseType(SpecialModelRenderer<?> specialModelType) { throw new UnsupportedOperationException(); }
		public void setGlint(ItemRenderState.Glint glint) { throw new UnsupportedOperationException(); }
		public int[] initTints(int maxIndex) { throw new UnsupportedOperationException(); }
		void render(MatrixStack matrices, OrderedRenderCommandQueue orderedRenderCommandQueue, int light, int overlay, int seed) { throw new UnsupportedOperationException(); }
	}
}
