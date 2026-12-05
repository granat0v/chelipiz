package net.minecraft.client.gui.widget;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.DrawnTextConsumer;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ButtonTextures;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.narration.NarrationMessageBuilder;
import net.minecraft.client.gui.screen.narration.NarrationPart;
import net.minecraft.client.gui.tab.Tab;
import net.minecraft.client.gui.tab.TabManager;
import net.minecraft.client.sound.SoundManager;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class TabButtonWidget extends ClickableWidget.InactivityIndicatingWidget {
	private static ButtonTextures TAB_BUTTON_TEXTURES;
	private static int TEXT_PADDING;
	private static int LEFT_PADDING;
	private static int RIGHT_PADDING;
	private static int CONTENT_PADDING;
	private static int LINE_HEIGHT;
	private TabManager tabManager;
	private Tab tab;
	public TabButtonWidget(TabManager tabManager, Tab tab, int width, int height) { throw new UnsupportedOperationException(); }
	private static int TEXT_COLOR_ACTIVE;
	private static int TEXT_COLOR_INACTIVE;
	public void renderWidget(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
	protected void renderBackgroundTexture(DrawContext context, int left, int top, int right, int bottom) { throw new UnsupportedOperationException(); }
	private void drawMessage(DrawnTextConsumer textConsumer) { throw new UnsupportedOperationException(); }
	private void drawCurrentTabLine(DrawContext context, TextRenderer textRenderer, int color) { throw new UnsupportedOperationException(); }
	protected void appendClickableNarrations(NarrationMessageBuilder builder) { throw new UnsupportedOperationException(); }
	public void playDownSound(SoundManager soundManager) { throw new UnsupportedOperationException(); }
	public Tab getTab() { throw new UnsupportedOperationException(); }
	public boolean isCurrentTab() { throw new UnsupportedOperationException(); }
	public TabButtonWidget() {}
}
