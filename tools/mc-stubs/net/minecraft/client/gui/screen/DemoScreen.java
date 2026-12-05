package net.minecraft.client.gui.screen;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.font.Alignment;
import net.minecraft.client.font.DrawnTextConsumer;
import net.minecraft.client.font.MultilineText;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.option.GameOptions;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.Urls;
import net.minecraft.util.Util;

public class DemoScreen extends Screen {
	private static Identifier DEMO_BG;
	private static int DEMO_BG_WIDTH;
	private static int DEMO_BG_HEIGHT;
	private static int PANEL_WIDTH;
	private static int PANEL_HEIGHT;
	private static int PANEL_TEXT_PADDING;
	private static int PANEL_TITLE_PADDING;
	private static int MOVEMENT_LINE_HEIGHT;
	private static int FULL_TEXT_LINE_HEIGHT;
	private static int FULL_TEXT_GAP;
	private static int FULL_TEXT_MAX_WIDTH;
	private static int BUTTON_WIDTH;
	private static int BUTTON_HEIGHT;
	private static int BUTTON_Y_OFFSET;
	private static int BUTTON_Y_FROM_CENTER;
	private static int BUTTON_LEFT_X_OFFSET;
	private static int BUTTON_RIGHT_X_OFFSET;
	private static int TEXT_COLOR;
	private static int MOVEMENT_TEXT_COLOR;
	private MultilineText movementText;
	private MultilineText fullWrappedText;
	public DemoScreen() { throw new UnsupportedOperationException(); }
	protected void init() { throw new UnsupportedOperationException(); }
	private Text applyTextStyle(MutableText text) { throw new UnsupportedOperationException(); }
	public void renderBackground(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
	public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
}
