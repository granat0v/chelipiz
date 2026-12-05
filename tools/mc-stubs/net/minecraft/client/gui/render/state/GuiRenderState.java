package net.minecraft.client.gui.render.state;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.SharedConstants;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.ScreenRect;
import net.minecraft.client.gui.render.state.special.SpecialGuiElementRenderState;
import net.minecraft.client.texture.TextureSetup;
import org.joml.Matrix3x2f;
import org.jspecify.annotations.Nullable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.Consumer;

public class GuiRenderState {
	private static int DEBUG_LAYER_BACKGROUND_COLOR;
	private List<Layer> rootLayers;
	private int blurLayer;
	private Layer currentLayer;
	private Set<Object> itemModelKeys;
	private ScreenRect currentLayerBounds;
	public GuiRenderState() { throw new UnsupportedOperationException(); }
	public void createNewRootLayer() { throw new UnsupportedOperationException(); }
	public void applyBlur() { throw new UnsupportedOperationException(); }
	public void goUpLayer() { throw new UnsupportedOperationException(); }
	public void addItem(ItemGuiElementRenderState state) { throw new UnsupportedOperationException(); }
	public void addText(TextGuiElementRenderState state) { throw new UnsupportedOperationException(); }
	public void addSpecialElement(SpecialGuiElementRenderState state) { throw new UnsupportedOperationException(); }
	public void addSimpleElement(SimpleGuiElementRenderState state) { throw new UnsupportedOperationException(); }
	private void onElementAdded(ScreenRect bounds) { throw new UnsupportedOperationException(); }
	private boolean findAndGoToLayerToAdd(GuiElementRenderState state) { throw new UnsupportedOperationException(); }
	private void findAndGoToLayerIntersecting(ScreenRect bounds) { throw new UnsupportedOperationException(); }
	private boolean anyIntersect(ScreenRect bounds, List<? extends GuiElementRenderState> elements) { throw new UnsupportedOperationException(); }
	public void addSimpleElementToCurrentLayer(TexturedQuadGuiElementRenderState state) { throw new UnsupportedOperationException(); }
	public void addPreparedTextElement(SimpleGuiElementRenderState state) { throw new UnsupportedOperationException(); }
	public Set<Object> getItemModelKeys() { throw new UnsupportedOperationException(); }
	public void forEachSimpleElement(Consumer<SimpleGuiElementRenderState> consumer, LayerFilter filter) { throw new UnsupportedOperationException(); }
	public void forEachItemElement(Consumer<ItemGuiElementRenderState> consumer) { throw new UnsupportedOperationException(); }
	public void forEachTextElement(Consumer<TextGuiElementRenderState> consumer) { throw new UnsupportedOperationException(); }
	public void forEachSpecialElement(Consumer<SpecialGuiElementRenderState> consumer) { throw new UnsupportedOperationException(); }
	public void sortSimpleElements(Comparator<SimpleGuiElementRenderState> comparator) { throw new UnsupportedOperationException(); }
	private void forEachLayer(Consumer<Layer> layerConsumer, LayerFilter filter) { throw new UnsupportedOperationException(); }
	private void traverseLayers(Layer layer, Consumer<Layer> layerConsumer) { throw new UnsupportedOperationException(); }
	public void clear() { throw new UnsupportedOperationException(); }
	static class Layer {
		public Layer parent;
		public Layer up;
		public List<SimpleGuiElementRenderState> simpleElementRenderStates;
		public List<SimpleGuiElementRenderState> preparedTextElementRenderStates;
		public List<ItemGuiElementRenderState> itemElementRenderStates;
		public List<TextGuiElementRenderState> textElementRenderStates;
		public List<SpecialGuiElementRenderState> specialElementRenderStates;
		public Layer(Layer parent) { throw new UnsupportedOperationException(); }
		public void addItem(ItemGuiElementRenderState state) { throw new UnsupportedOperationException(); }
		public void addText(TextGuiElementRenderState state) { throw new UnsupportedOperationException(); }
		public void addSpecialElement(SpecialGuiElementRenderState state) { throw new UnsupportedOperationException(); }
		public void addSimpleElement(SimpleGuiElementRenderState state) { throw new UnsupportedOperationException(); }
		public void addPreparedText(SimpleGuiElementRenderState state) { throw new UnsupportedOperationException(); }
		public Layer() {}
	}
	public enum LayerFilter {
		ALL, BEFORE_BLUR, AFTER_BLUR;
	}
}
