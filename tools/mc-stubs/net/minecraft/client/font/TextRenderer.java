package net.minecraft.client.font;

import com.ibm.icu.text.ArabicShaping;
import com.ibm.icu.text.ArabicShapingException;
import com.ibm.icu.text.Bidi;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.ScreenRect;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.text.*;
import net.minecraft.util.Language;
import net.minecraft.util.math.ColorHelper;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.random.Random;
import org.joml.Matrix4f;
import org.jspecify.annotations.Nullable;
import java.util.ArrayList;
import java.util.List;

public class TextRenderer {
	private static float Z_INDEX;
	private static float SHADOW_OFFSET;
	private static float SHADOW_OFFSET_NEGATIVE;
	public static float FORWARD_SHIFT;
	public int fontHeight;
	private Random random;
	public TextRenderer.GlyphsProvider fonts;
	private TextHandler handler;
	public TextRenderer(TextRenderer.GlyphsProvider fonts) { throw new UnsupportedOperationException(); }
	private GlyphProvider getGlyphs(StyleSpriteSource source) { throw new UnsupportedOperationException(); }
	public String mirror(String text) { throw new UnsupportedOperationException(); }
	public void draw(String string, float x, float y, int color, boolean shadow, Matrix4f matrix, VertexConsumerProvider vertexConsumers, TextRenderer.TextLayerType layerType, int backgroundColor, int light) { throw new UnsupportedOperationException(); }
	public void draw(Text text, float x, float y, int color, boolean shadow, Matrix4f matrix, VertexConsumerProvider vertexConsumers, TextRenderer.TextLayerType layerType, int backgroundColor, int light) { throw new UnsupportedOperationException(); }
	public void draw(OrderedText text, float x, float y, int color, boolean shadow, Matrix4f matrix, VertexConsumerProvider vertexConsumers, TextRenderer.TextLayerType layerType, int backgroundColor, int light) { throw new UnsupportedOperationException(); }
	public void drawWithOutline(OrderedText text, float x, float y, int color, int outlineColor, Matrix4f matrix, VertexConsumerProvider vertexConsumers, int light) { throw new UnsupportedOperationException(); }
	BakedGlyph getGlyph(int codePoint, Style style) { throw new UnsupportedOperationException(); }
	public TextRenderer.GlyphDrawable prepare(String string, float x, float y, int color, boolean shadow, int backgroundColor) { throw new UnsupportedOperationException(); }
	public TextRenderer.GlyphDrawable prepare(OrderedText text, float x, float y, int color, boolean shadow, boolean trackEmpty, int backgroundColor) { throw new UnsupportedOperationException(); }
	public int getWidth(String text) { throw new UnsupportedOperationException(); }
	public int getWidth(StringVisitable text) { throw new UnsupportedOperationException(); }
	public int getWidth(OrderedText text) { throw new UnsupportedOperationException(); }
	public String trimToWidth(String text, int maxWidth, boolean backwards) { throw new UnsupportedOperationException(); }
	public String trimToWidth(String text, int maxWidth) { throw new UnsupportedOperationException(); }
	public StringVisitable trimToWidth(StringVisitable text, int width) { throw new UnsupportedOperationException(); }
	public int getWrappedLinesHeight(StringVisitable text, int maxWidth) { throw new UnsupportedOperationException(); }
	public List<OrderedText> wrapLines(StringVisitable text, int width) { throw new UnsupportedOperationException(); }
	public List<StringVisitable> wrapLinesWithoutLanguage(StringVisitable text, int width) { throw new UnsupportedOperationException(); }
	public boolean isRightToLeft() { throw new UnsupportedOperationException(); }
	public TextHandler getTextHandler() { throw new UnsupportedOperationException(); }
	class Drawer implements CharacterVisitor, TextRenderer.GlyphDrawable {
		private boolean shadow;
		private int color;
		private int backgroundColor;
		private boolean trackEmpty;
		public float x;
		public float y;
		private float minX;
		private float minY;
		private float maxX;
		private float maxY;
		private float minBackgroundX;
		private float minBackgroundY;
		private float maxBackgroundX;
		private float maxBackgroundY;
		public List<TextDrawable.DrawnGlyphRect> drawnGlyphs;
		private List<TextDrawable> rectangles;
		private List<EmptyGlyphRect> emptyGlyphRects;
		public Drawer(float x, float y, int color, boolean shadow, boolean trackEmpty) { throw new UnsupportedOperationException(); }
		public Drawer(float x, float y, int color, int backgroundColor, boolean shadow, boolean trackEmpty) { throw new UnsupportedOperationException(); }
		private void updateTextBounds(float newMinX, float newMinY, float newMaxX, float newMaxY) { throw new UnsupportedOperationException(); }
		private void updateBackgroundBounds(float cursorX, float cursorY, float width) { throw new UnsupportedOperationException(); }
		private void addGlyph(TextDrawable.DrawnGlyphRect glyph) { throw new UnsupportedOperationException(); }
		private void addRectangle(TextDrawable rectangle) { throw new UnsupportedOperationException(); }
		private void addEmptyGlyphRect(EmptyGlyphRect rect) { throw new UnsupportedOperationException(); }
		public boolean accept(int index, Style style, int codePoint) { throw new UnsupportedOperationException(); }
		public boolean accept(int index, Style style, BakedGlyph glyph) { throw new UnsupportedOperationException(); }
		public void draw(TextRenderer.GlyphDrawer glyphDrawer) { throw new UnsupportedOperationException(); }
		private int getRenderColor(TextColor override) { throw new UnsupportedOperationException(); }
		private int getShadowColor(Style style, int textColor) { throw new UnsupportedOperationException(); }
		public ScreenRect getScreenRect() { throw new UnsupportedOperationException(); }
		public Drawer() {}
	}
	public interface GlyphDrawable {
		void draw(TextRenderer.GlyphDrawer glyphDrawer);
		ScreenRect getScreenRect();
	}
	public interface GlyphDrawer {
		static TextRenderer.GlyphDrawer drawing(VertexConsumerProvider vertexConsumers, Matrix4f matrix, TextRenderer.TextLayerType layerType, int light) { throw new UnsupportedOperationException(); }
		default void drawGlyph(TextDrawable.DrawnGlyphRect glyph) { throw new UnsupportedOperationException(); }
		default void drawRectangle(TextDrawable rect) { throw new UnsupportedOperationException(); }
		default void drawEmptyGlyphRect(EmptyGlyphRect rect) { throw new UnsupportedOperationException(); }
	}
	public interface GlyphsProvider {
		GlyphProvider getGlyphs(StyleSpriteSource source);
		EffectGlyph getRectangleGlyph();
	}
	public enum TextLayerType {
		NORMAL, SEE_THROUGH, POLYGON_OFFSET;
	}
	public TextRenderer() {}
}
