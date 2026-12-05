package net.minecraft.client.gui.render.state;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.ScreenRect;
import net.minecraft.text.OrderedText;
import org.joml.Matrix3x2fc;
import org.jspecify.annotations.Nullable;

public final class TextGuiElementRenderState implements GuiElementRenderState {
	public TextRenderer textRenderer;
	public OrderedText orderedText;
	public Matrix3x2fc matrix;
	public int x;
	public int y;
	public int color;
	public int backgroundColor;
	public boolean shadow;
	public boolean trackEmpty;
	public ScreenRect clipBounds;
	private TextRenderer.GlyphDrawable preparation;
	private ScreenRect bounds;
	public TextGuiElementRenderState(TextRenderer textRenderer, OrderedText orderedText, Matrix3x2fc matrix, int x, int y, int color, int backgroundColor, boolean shadow, boolean trackEmpty, ScreenRect clipBounds) { throw new UnsupportedOperationException(); }
	public TextRenderer.GlyphDrawable prepare() { throw new UnsupportedOperationException(); }
	public ScreenRect bounds() { throw new UnsupportedOperationException(); }
	public TextGuiElementRenderState() {}
}
