package net.minecraft.client.gui.widget;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.font.DrawnTextConsumer;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.text.OrderedText;
import net.minecraft.text.StringVisitable;
import net.minecraft.text.Text;
import net.minecraft.util.Language;

public class TextWidget extends AbstractTextWidget {
	private static int LINE_HEIGHT;
	private static int SCROLL_MARGIN;
	private int maxWidth;
	private int cachedWidth;
	private boolean cachedWidthDirty;
	private TextWidget.TextOverflow textOverflow;
	public TextWidget(Text message, TextRenderer textRenderer) { throw new UnsupportedOperationException(); }
	public TextWidget(int width, int height, Text message, TextRenderer textRenderer) { throw new UnsupportedOperationException(); }
	public TextWidget(int x, int y, int width, int height, Text message, TextRenderer textRenderer) { throw new UnsupportedOperationException(); }
	public void setMessage(Text message) { throw new UnsupportedOperationException(); }
	public TextWidget setMaxWidth(int width) { throw new UnsupportedOperationException(); }
	public TextWidget setMaxWidth(int width, TextWidget.TextOverflow textOverflow) { throw new UnsupportedOperationException(); }
	public int getWidth() { throw new UnsupportedOperationException(); }
	public void draw(DrawnTextConsumer textConsumer) { throw new UnsupportedOperationException(); }
	public static OrderedText trim(Text text, TextRenderer textRenderer, int width) { throw new UnsupportedOperationException(); }
	public enum TextOverflow {
		CLAMPED, SCROLLING;
	}
	public TextWidget() {}
}
