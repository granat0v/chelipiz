package net.minecraft.client.gui.screen;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.font.Alignment;
import net.minecraft.client.font.DrawnTextConsumer;
import net.minecraft.client.font.MultilineText;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.text.Text;
import net.minecraft.util.math.MathHelper;

public class NoticeScreen extends Screen {
	private static int NOTICE_TEXT_Y;
	private static int BUTTON_WIDTH;
	private static int BUTTON_HEIGHT;
	private static int LINE_HEIGHT;
	private Text notice;
	private MultilineText noticeLines;
	private Runnable actionHandler;
	private Text buttonText;
	private boolean shouldCloseOnEsc;
	public NoticeScreen(Runnable actionHandler, Text title, Text notice) { throw new UnsupportedOperationException(); }
	public NoticeScreen(Runnable actionHandler, Text title, Text notice, Text buttonText, boolean shouldCloseOnEsc) { throw new UnsupportedOperationException(); }
	public Text getNarratedTitle() { throw new UnsupportedOperationException(); }
	protected void init() { throw new UnsupportedOperationException(); }
	public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
	public boolean shouldCloseOnEsc() { throw new UnsupportedOperationException(); }
	public NoticeScreen() {}
}
