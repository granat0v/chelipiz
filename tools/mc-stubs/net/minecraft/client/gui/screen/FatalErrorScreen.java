package net.minecraft.client.gui.screen;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.text.Text;

public class FatalErrorScreen extends Screen {
	private static int BUTTON_WIDTH;
	private static int BUTTON_HEIGHT;
	private static int BUTTON_Y;
	private static int TITLE_Y;
	private static int MESSAGE_Y;
	private static int GRADIENT_TOP_COLOR;
	private static int GRADIENT_BOTTOM_COLOR;
	private Text message;
	public FatalErrorScreen(Text title, Text message) { throw new UnsupportedOperationException(); }
	protected void init() { throw new UnsupportedOperationException(); }
	public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
	public void renderBackground(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
	public boolean shouldCloseOnEsc() { throw new UnsupportedOperationException(); }
	public FatalErrorScreen() {}
}
