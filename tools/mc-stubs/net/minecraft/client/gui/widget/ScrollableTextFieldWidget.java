package net.minecraft.client.gui.widget;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ButtonTextures;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.sound.SoundManager;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public abstract class ScrollableTextFieldWidget extends ScrollableWidget {
	private static ButtonTextures TEXTURES;
	private static int PADDING;
	public static int MIN_HEIGHT;
	private boolean hasBackground;
	private boolean hasOverlay;
	public ScrollableTextFieldWidget(int i, int j, int k, int l, Text text) { throw new UnsupportedOperationException(); }
	public ScrollableTextFieldWidget(int x, int y, int width, int height, Text message, boolean hasBackground, boolean hasOverlay) { throw new UnsupportedOperationException(); }
	public boolean mouseClicked(Click click, boolean doubled) { throw new UnsupportedOperationException(); }
	public boolean keyPressed(KeyInput input) { throw new UnsupportedOperationException(); }
	public void renderWidget(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
	protected void renderOverlay(DrawContext context) { throw new UnsupportedOperationException(); }
	protected int getTextMargin() { throw new UnsupportedOperationException(); }
	protected int getPadding() { throw new UnsupportedOperationException(); }
	public boolean isMouseOver(double mouseX, double mouseY) { throw new UnsupportedOperationException(); }
	protected int getScrollbarX() { throw new UnsupportedOperationException(); }
	protected int getContentsHeightWithPadding() { throw new UnsupportedOperationException(); }
	protected void drawBox(DrawContext context) { throw new UnsupportedOperationException(); }
	protected void draw(DrawContext context, int x, int y, int width, int height) { throw new UnsupportedOperationException(); }
	protected boolean isVisible(int textTop, int textBottom) { throw new UnsupportedOperationException(); }
	protected abstract int getContentsHeight();
	protected abstract void renderContents(DrawContext context, int mouseX, int mouseY, float deltaTicks);
	protected int getTextX() { throw new UnsupportedOperationException(); }
	protected int getTextY() { throw new UnsupportedOperationException(); }
	public void playDownSound(SoundManager soundManager) { throw new UnsupportedOperationException(); }
	public ScrollableTextFieldWidget() {}
}
