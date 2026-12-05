package net.minecraft.client.gui.widget;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.narration.NarrationMessageBuilder;
import net.minecraft.client.gui.screen.narration.NarrationPart;
import net.minecraft.client.sound.SoundManager;
import net.minecraft.text.Text;
import net.minecraft.util.math.ColorHelper;

public class NarratedMultilineTextWidget extends MultilineTextWidget {
	private static int LINE_HEIGHT;
	private static int NO_CUSTOM_WIDTH;
	public static int DEFAULT_MARGIN;
	private int margin;
	private int customWidth;
	private boolean alwaysShowBorders;
	private NarratedMultilineTextWidget.BackgroundRendering backgroundRendering;
	public NarratedMultilineTextWidget(Text text, TextRenderer textRenderer, int margin, int customWidth, NarratedMultilineTextWidget.BackgroundRendering backgroundRendering, boolean alwaysShowBorders) { throw new UnsupportedOperationException(); }
	protected void appendClickableNarrations(NarrationMessageBuilder builder) { throw new UnsupportedOperationException(); }
	public void renderWidget(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
	protected int getTextX() { throw new UnsupportedOperationException(); }
	protected int getTextY() { throw new UnsupportedOperationException(); }
	public MultilineTextWidget setMaxWidth(int maxWidth) { throw new UnsupportedOperationException(); }
	public int getWidth() { throw new UnsupportedOperationException(); }
	public int getHeight() { throw new UnsupportedOperationException(); }
	public int getMargin() { throw new UnsupportedOperationException(); }
	public void updateWidth() { throw new UnsupportedOperationException(); }
	public void updateHeight() { throw new UnsupportedOperationException(); }
	public void setMessage(Text message) { throw new UnsupportedOperationException(); }
	public void playDownSound(SoundManager soundManager) { throw new UnsupportedOperationException(); }
	public static NarratedMultilineTextWidget.Builder builder(Text text, TextRenderer textRenderer) { throw new UnsupportedOperationException(); }
	public static NarratedMultilineTextWidget.Builder builder(Text text, TextRenderer textRenderer, int margin) { throw new UnsupportedOperationException(); }
	public enum BackgroundRendering {
		ALWAYS, ON_FOCUS, NEVER;
	}
	public static class Builder {
		private Text text;
		private TextRenderer textRenderer;
		private int margin;
		private int customWidth;
		private boolean alwaysShowBorders;
		private NarratedMultilineTextWidget.BackgroundRendering backgroundRendering;
		public Builder(Text text, TextRenderer textRenderer) { throw new UnsupportedOperationException(); }
		public Builder(Text text, TextRenderer textRenderer, int margin) { throw new UnsupportedOperationException(); }
		public NarratedMultilineTextWidget.Builder width(int width) { throw new UnsupportedOperationException(); }
		public NarratedMultilineTextWidget.Builder innerWidth(int width) { throw new UnsupportedOperationException(); }
		public NarratedMultilineTextWidget.Builder alwaysShowBorders(boolean alwaysShowBorders) { throw new UnsupportedOperationException(); }
		public NarratedMultilineTextWidget.Builder backgroundRendering(NarratedMultilineTextWidget.BackgroundRendering backgroundRendering) { throw new UnsupportedOperationException(); }
		public NarratedMultilineTextWidget build() { throw new UnsupportedOperationException(); }
		public Builder() {}
	}
	public NarratedMultilineTextWidget() {}
}
