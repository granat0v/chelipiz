package net.minecraft.client.gui.widget;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.cursor.StandardCursors;
import net.minecraft.client.gui.navigation.GuiNavigationType;
import net.minecraft.client.gui.screen.narration.NarrationMessageBuilder;
import net.minecraft.client.gui.screen.narration.NarrationPart;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.sound.SoundManager;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.ColorHelper;
import net.minecraft.util.math.MathHelper;

public abstract class SliderWidget extends ClickableWidget.InactivityIndicatingWidget {
	private static Identifier TEXTURE;
	private static Identifier HIGHLIGHTED_TEXTURE;
	private static Identifier HANDLE_TEXTURE;
	private static Identifier HANDLE_HIGHLIGHTED_TEXTURE;
	protected static int TEXT_MARGIN;
	public static int DEFAULT_HEIGHT;
	protected static int HANDLE_WIDTH;
	private static int HANDLE_HALF_WIDTH;
	protected double value;
	protected boolean sliderFocused;
	private boolean dragging;
	public SliderWidget(int x, int y, int width, int height, Text text, double value) { throw new UnsupportedOperationException(); }
	private Identifier getTexture() { throw new UnsupportedOperationException(); }
	private Identifier getHandleTexture() { throw new UnsupportedOperationException(); }
	protected MutableText getNarrationMessage() { throw new UnsupportedOperationException(); }
	public void appendClickableNarrations(NarrationMessageBuilder builder) { throw new UnsupportedOperationException(); }
	public void renderWidget(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
	public void onClick(Click click, boolean doubled) { throw new UnsupportedOperationException(); }
	public void setFocused(boolean focused) { throw new UnsupportedOperationException(); }
	public boolean keyPressed(KeyInput input) { throw new UnsupportedOperationException(); }
	private void setValueFromMouse(Click click) { throw new UnsupportedOperationException(); }
	protected void setValue(double value) { throw new UnsupportedOperationException(); }
	protected void onDrag(Click click, double offsetX, double offsetY) { throw new UnsupportedOperationException(); }
	public void playDownSound(SoundManager soundManager) { throw new UnsupportedOperationException(); }
	public void onRelease(Click click) { throw new UnsupportedOperationException(); }
	protected abstract void updateMessage();
	protected abstract void applyValue();
	public SliderWidget() {}
}
