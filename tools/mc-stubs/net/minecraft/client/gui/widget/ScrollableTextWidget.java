package net.minecraft.client.gui.widget;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.narration.NarrationMessageBuilder;
import net.minecraft.client.gui.screen.narration.NarrationPart;
import net.minecraft.text.Text;

public class ScrollableTextWidget extends ScrollableTextFieldWidget {
	private TextRenderer textRenderer;
	private MultilineTextWidget wrapped;
	public ScrollableTextWidget(int x, int y, int width, int height, Text message, TextRenderer textRenderer) { throw new UnsupportedOperationException(); }
	public void setWidth(int width) { throw new UnsupportedOperationException(); }
	protected int getContentsHeight() { throw new UnsupportedOperationException(); }
	public void updateHeight() { throw new UnsupportedOperationException(); }
	protected double getDeltaYPerScroll() { throw new UnsupportedOperationException(); }
	protected void drawBox(DrawContext context) { throw new UnsupportedOperationException(); }
	public boolean textOverflows() { throw new UnsupportedOperationException(); }
	protected void renderContents(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
	protected void appendClickableNarrations(NarrationMessageBuilder builder) { throw new UnsupportedOperationException(); }
	public void setMessage(Text message) { throw new UnsupportedOperationException(); }
	public ScrollableTextWidget() {}
}
