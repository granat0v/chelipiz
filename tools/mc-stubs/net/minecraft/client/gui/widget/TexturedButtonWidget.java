package net.minecraft.client.gui.widget;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ButtonTextures;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.util.Identifier;

public class TexturedButtonWidget extends ButtonWidget {
	protected ButtonTextures textures;
	public TexturedButtonWidget(int x, int y, int width, int height, ButtonTextures textures, ButtonWidget.PressAction pressAction) { throw new UnsupportedOperationException(); }
	public TexturedButtonWidget(int width, int height, ButtonTextures textures, ButtonWidget.PressAction pressAction, net.minecraft.text.Text text) { throw new UnsupportedOperationException(); }
	public TexturedButtonWidget(int x, int y, int width, int height, ButtonTextures textures, ButtonWidget.PressAction pressAction, net.minecraft.text.Text text) { throw new UnsupportedOperationException(); }
	public void drawIcon(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
	public TexturedButtonWidget() {}
}
