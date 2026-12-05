package net.minecraft.client.gui.render;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.ScreenRect;
import net.minecraft.client.gui.render.state.GuiRenderState;
import net.minecraft.client.gui.render.state.ItemGuiElementRenderState;
import net.minecraft.client.gui.render.state.special.OversizedItemGuiElementRenderState;
import net.minecraft.client.render.DiffuseLighting;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.command.OrderedRenderCommandQueueImpl;
import net.minecraft.client.render.command.RenderDispatcher;
import net.minecraft.client.render.item.KeyedItemRenderState;
import net.minecraft.client.util.math.MatrixStack;
import org.jspecify.annotations.Nullable;
import java.util.Objects;

public class OversizedItemGuiElementRenderer extends SpecialGuiElementRenderer<OversizedItemGuiElementRenderState> {
	private static float ITEM_CENTER_OFFSET;
	private static float OVERSIZED_SCALE_DIVISOR;
	private boolean oversized;
	private Object modelKey;
	public OversizedItemGuiElementRenderer(VertexConsumerProvider.Immediate immediate) { throw new UnsupportedOperationException(); }
	public boolean isOversized() { throw new UnsupportedOperationException(); }
	public void clearOversized() { throw new UnsupportedOperationException(); }
	public void clearModel() { throw new UnsupportedOperationException(); }
	public Class<OversizedItemGuiElementRenderState> getElementClass() { throw new UnsupportedOperationException(); }
	protected void render(OversizedItemGuiElementRenderState state, MatrixStack matrices) { throw new UnsupportedOperationException(); }
	public void renderElement(OversizedItemGuiElementRenderState state, GuiRenderState guiState) { throw new UnsupportedOperationException(); }
	public boolean shouldBypassScaling(OversizedItemGuiElementRenderState state) { throw new UnsupportedOperationException(); }
	protected float getYOffset(int height, int windowScaleFactor) { throw new UnsupportedOperationException(); }
	protected String getName() { throw new UnsupportedOperationException(); }
	public OversizedItemGuiElementRenderer() {}
}
