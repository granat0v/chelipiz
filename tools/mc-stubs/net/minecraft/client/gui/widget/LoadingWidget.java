package net.minecraft.client.gui.widget;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.navigation.GuiNavigation;
import net.minecraft.client.gui.navigation.GuiNavigationPath;
import net.minecraft.client.gui.screen.LoadingDisplay;
import net.minecraft.client.gui.screen.narration.NarrationMessageBuilder;
import net.minecraft.client.sound.SoundManager;
import net.minecraft.text.Text;
import net.minecraft.util.Util;
import org.jspecify.annotations.Nullable;

public class LoadingWidget extends ClickableWidget {
	private static int TEXT_COLOR;
	private static int LOADING_TEXT_COLOR;
	private static int LINE_HEIGHT;
	private TextRenderer textRenderer;
	public LoadingWidget(TextRenderer textRenderer, Text message) { throw new UnsupportedOperationException(); }
	protected void renderWidget(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
	protected void appendClickableNarrations(NarrationMessageBuilder builder) { throw new UnsupportedOperationException(); }
	public void playDownSound(SoundManager soundManager) { throw new UnsupportedOperationException(); }
	public boolean isInteractable() { throw new UnsupportedOperationException(); }
	public GuiNavigationPath getNavigationPath(GuiNavigation navigation) { throw new UnsupportedOperationException(); }
	public LoadingWidget() {}
}
