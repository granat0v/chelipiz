package net.minecraft.client.gui.widget;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.font.DrawnTextConsumer;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.narration.NarrationMessageBuilder;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import org.jspecify.annotations.Nullable;
import java.util.function.Consumer;

public abstract class AbstractTextWidget extends ClickableWidget {
	private Consumer<Style> clickedStyleConsumer;
	private TextRenderer textRenderer;
	public AbstractTextWidget(int x, int y, int width, int height, Text message, TextRenderer textRenderer) { throw new UnsupportedOperationException(); }
	public abstract void draw(DrawnTextConsumer textConsumer);
	public void renderWidget(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
	public void onClick(Click click, boolean doubled) { throw new UnsupportedOperationException(); }
	protected void appendClickableNarrations(NarrationMessageBuilder builder) { throw new UnsupportedOperationException(); }
	protected final TextRenderer getTextRenderer() { throw new UnsupportedOperationException(); }
	public void setMessage(Text message) { throw new UnsupportedOperationException(); }
	public AbstractTextWidget onClick(Consumer<Style> clickedStyleConsumer) { throw new UnsupportedOperationException(); }
	public AbstractTextWidget() {}
}
