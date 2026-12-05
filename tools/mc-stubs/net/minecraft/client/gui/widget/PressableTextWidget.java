package net.minecraft.client.gui.widget;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.text.Style;
import net.minecraft.text.Texts;
import net.minecraft.util.math.MathHelper;

public class PressableTextWidget extends ButtonWidget {
	private static int BASE_TEXT_COLOR;
	private TextRenderer textRenderer;
	private net.minecraft.text.Text text;
	private net.minecraft.text.Text hoverText;
	public PressableTextWidget(int x, int y, int width, int height, net.minecraft.text.Text text, ButtonWidget.PressAction onPress, TextRenderer textRenderer) { throw new UnsupportedOperationException(); }
	public void drawIcon(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
	public PressableTextWidget() {}
}
