package net.minecraft.client.font;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.ScreenRect;
import net.minecraft.client.gui.render.state.TextGuiElementRenderState;
import net.minecraft.text.OrderedText;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.util.Util;
import net.minecraft.util.math.ColorHelper;
import net.minecraft.util.math.MathHelper;
import org.joml.Matrix3x2f;
import org.joml.Matrix3x2fc;
import org.joml.Vector2f;
import org.joml.Vector2fc;
import org.jspecify.annotations.Nullable;
import java.util.Objects;
import java.util.function.Consumer;

public interface DrawnTextConsumer {
	public static final double MARQUEE_PERIOD_PER_EXCESS_WIDTH = 0d;
	public static final double MARQUEE_MIN_PERIOD = 0d;
	DrawnTextConsumer.Transformation getTransformation();
	void setTransformation(DrawnTextConsumer.Transformation transformation);
	default void text(int x, int y, OrderedText text) { throw new UnsupportedOperationException(); }
	default void text(int x, int y, Text text) { throw new UnsupportedOperationException(); }
	default void text(Alignment alignment, int x, int y, DrawnTextConsumer.Transformation transformation, Text text) { throw new UnsupportedOperationException(); }
	void text(Alignment alignment, int x, int y, DrawnTextConsumer.Transformation transformation, OrderedText text);
	default void text(Alignment alignment, int x, int y, Text text) { throw new UnsupportedOperationException(); }
	default void text(Alignment alignment, int x, int y, OrderedText text) { throw new UnsupportedOperationException(); }
	void marqueedText(Text text, int x, int left, int right, int top, int bottom, DrawnTextConsumer.Transformation transformation);
	default void marqueedText(Text text, int x, int left, int right, int top, int bottom) { throw new UnsupportedOperationException(); }
	default void text(Text text, int left, int right, int top, int bottom) { throw new UnsupportedOperationException(); }
	default void marqueedText(Text text, int x, int left, int right, int top, int bottom, int width, int lineHeight, DrawnTextConsumer.Transformation transformation) { throw new UnsupportedOperationException(); }
	static void handleHover(TextGuiElementRenderState renderState, float mouseX, float mouseY, Consumer<Style> styleCallback) { throw new UnsupportedOperationException(); }
	static boolean isWithinBounds(float x, float y, float left, float top, float right, float bottom) { throw new UnsupportedOperationException(); }
	public static class ClickHandler implements DrawnTextConsumer {
		private static DrawnTextConsumer.Transformation DEFAULT_TRANSFORMATION;
		private static int LINE_HEIGHT;
		private TextRenderer textRenderer;
		private int clickX;
		private int clickY;
		private DrawnTextConsumer.Transformation transformation;
		private boolean insert;
		private Style style;
		private Consumer<Style> setStyleCallback;
		public ClickHandler(TextRenderer textRenderer, int clickX, int clickY) { throw new UnsupportedOperationException(); }
		public DrawnTextConsumer.Transformation getTransformation() { throw new UnsupportedOperationException(); }
		public void setTransformation(DrawnTextConsumer.Transformation transformation) { throw new UnsupportedOperationException(); }
		public void text(Alignment alignment, int x, int y, DrawnTextConsumer.Transformation transformation, OrderedText text) { throw new UnsupportedOperationException(); }
		public void marqueedText(Text text, int x, int left, int right, int top, int bottom, DrawnTextConsumer.Transformation transformation) { throw new UnsupportedOperationException(); }
		public DrawnTextConsumer.ClickHandler insert(boolean insert) { throw new UnsupportedOperationException(); }
		public Style getStyle() { throw new UnsupportedOperationException(); }
		public ClickHandler() {}
	}
	public record Transformation(Matrix3x2fc pose, float opacity, ScreenRect scissor) {
		public DrawnTextConsumer.Transformation withPose(Matrix3x2fc pose) { throw new UnsupportedOperationException(); }
		public DrawnTextConsumer.Transformation scaled(float scale) { throw new UnsupportedOperationException(); }
		public DrawnTextConsumer.Transformation withOpacity(float opacity) { throw new UnsupportedOperationException(); }
		public DrawnTextConsumer.Transformation withScissor(ScreenRect scissor) { throw new UnsupportedOperationException(); }
		public DrawnTextConsumer.Transformation withScissor(int left, int right, int top, int bottom) { throw new UnsupportedOperationException(); }
	}
}
