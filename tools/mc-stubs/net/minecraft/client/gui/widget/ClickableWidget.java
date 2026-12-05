package net.minecraft.client.gui.widget;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.DrawnTextConsumer;
import net.minecraft.client.gui.*;
import net.minecraft.client.gui.cursor.StandardCursors;
import net.minecraft.client.gui.navigation.GuiNavigation;
import net.minecraft.client.gui.navigation.GuiNavigationPath;
import net.minecraft.client.gui.screen.narration.NarrationMessageBuilder;
import net.minecraft.client.gui.screen.narration.NarrationPart;
import net.minecraft.client.gui.tooltip.Tooltip;
import net.minecraft.client.gui.tooltip.TooltipState;
import net.minecraft.client.input.MouseInput;
import net.minecraft.client.sound.PositionedSoundInstance;
import net.minecraft.client.sound.SoundManager;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.MutableText;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.text.Texts;
import org.jspecify.annotations.Nullable;
import java.time.Duration;
import java.util.function.Consumer;

public abstract class ClickableWidget implements Drawable, Element, Widget, Selectable {
	protected int width;
	protected int height;
	public int x;
	private int y;
	protected Text message;
	protected boolean hovered;
	public boolean active;
	public boolean visible;
	protected float alpha;
	private int navigationOrder;
	private boolean focused;
	private TooltipState tooltip;
	public ClickableWidget(int x, int y, int width, int height, Text message) { throw new UnsupportedOperationException(); }
	public int getHeight() { throw new UnsupportedOperationException(); }
	public final void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
	protected void setCursor(DrawContext context) { throw new UnsupportedOperationException(); }
	public void setTooltip(Tooltip tooltip) { throw new UnsupportedOperationException(); }
	public void setTooltipDelay(Duration tooltipDelay) { throw new UnsupportedOperationException(); }
	protected MutableText getNarrationMessage() { throw new UnsupportedOperationException(); }
	public static MutableText getNarrationMessage(Text message) { throw new UnsupportedOperationException(); }
	protected abstract void renderWidget(DrawContext context, int mouseX, int mouseY, float deltaTicks);
	protected void drawTextWithMargin(DrawnTextConsumer drawer, Text text, int marginX) { throw new UnsupportedOperationException(); }
	public void onClick(Click click, boolean doubled) { throw new UnsupportedOperationException(); }
	public void onRelease(Click click) { throw new UnsupportedOperationException(); }
	protected void onDrag(Click click, double offsetX, double offsetY) { throw new UnsupportedOperationException(); }
	public boolean mouseClicked(Click click, boolean doubled) { throw new UnsupportedOperationException(); }
	public boolean mouseReleased(Click click) { throw new UnsupportedOperationException(); }
	protected boolean isValidClickButton(MouseInput input) { throw new UnsupportedOperationException(); }
	public boolean mouseDragged(Click click, double offsetX, double offsetY) { throw new UnsupportedOperationException(); }
	public GuiNavigationPath getNavigationPath(GuiNavigation navigation) { throw new UnsupportedOperationException(); }
	public boolean isMouseOver(double mouseX, double mouseY) { throw new UnsupportedOperationException(); }
	public void playDownSound(SoundManager soundManager) { throw new UnsupportedOperationException(); }
	public static void playClickSound(SoundManager soundManager) { throw new UnsupportedOperationException(); }
	public int getWidth() { throw new UnsupportedOperationException(); }
	public void setWidth(int width) { throw new UnsupportedOperationException(); }
	public void setHeight(int height) { throw new UnsupportedOperationException(); }
	public void setAlpha(float alpha) { throw new UnsupportedOperationException(); }
	public float getAlpha() { throw new UnsupportedOperationException(); }
	public void setMessage(Text message) { throw new UnsupportedOperationException(); }
	public Text getMessage() { throw new UnsupportedOperationException(); }
	public boolean isFocused() { throw new UnsupportedOperationException(); }
	public boolean isHovered() { throw new UnsupportedOperationException(); }
	public boolean isSelected() { throw new UnsupportedOperationException(); }
	public boolean isInteractable() { throw new UnsupportedOperationException(); }
	public void setFocused(boolean focused) { throw new UnsupportedOperationException(); }
	public Selectable.SelectionType getType() { throw new UnsupportedOperationException(); }
	public final void appendNarrations(NarrationMessageBuilder builder) { throw new UnsupportedOperationException(); }
	protected abstract void appendClickableNarrations(NarrationMessageBuilder builder);
	protected void appendDefaultNarrations(NarrationMessageBuilder builder) { throw new UnsupportedOperationException(); }
	public int getX() { throw new UnsupportedOperationException(); }
	public void setX(int x) { throw new UnsupportedOperationException(); }
	public int getY() { throw new UnsupportedOperationException(); }
	public void setY(int y) { throw new UnsupportedOperationException(); }
	public int getRight() { throw new UnsupportedOperationException(); }
	public int getBottom() { throw new UnsupportedOperationException(); }
	public void forEachChild(Consumer<ClickableWidget> consumer) { throw new UnsupportedOperationException(); }
	public void setDimensions(int width, int height) { throw new UnsupportedOperationException(); }
	public ScreenRect getNavigationFocus() { throw new UnsupportedOperationException(); }
	private boolean isInBounds(double x, double y) { throw new UnsupportedOperationException(); }
	public void setDimensionsAndPosition(int width, int height, int x, int y) { throw new UnsupportedOperationException(); }
	public int getNavigationOrder() { throw new UnsupportedOperationException(); }
	public void setNavigationOrder(int navigationOrder) { throw new UnsupportedOperationException(); }
	public abstract static class InactivityIndicatingWidget extends ClickableWidget {
		private Text inactiveMessage;
		public static Text makeInactive(Text text) { throw new UnsupportedOperationException(); }
		public InactivityIndicatingWidget(int i, int j, int k, int l, Text text) { throw new UnsupportedOperationException(); }
		public Text getMessage() { throw new UnsupportedOperationException(); }
		public void setMessage(Text message) { throw new UnsupportedOperationException(); }
		public InactivityIndicatingWidget() {}
	}
	public ClickableWidget() {}
}
