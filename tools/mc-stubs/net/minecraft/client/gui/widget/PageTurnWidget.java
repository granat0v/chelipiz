package net.minecraft.client.gui.widget;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.sound.PositionedSoundInstance;
import net.minecraft.client.sound.SoundManager;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Identifier;

public class PageTurnWidget extends ButtonWidget {
	private static Identifier PAGE_FORWARD_HIGHLIGHTED_TEXTURE;
	private static Identifier PAGE_FORWARD_TEXTURE;
	private static Identifier PAGE_BACKWARD_HIGHLIGHTED_TEXTURE;
	private static Identifier PAGE_BACKWARD_TEXTURE;
	private static net.minecraft.text.Text NEXT_TEXT;
	private static net.minecraft.text.Text PREVIOUS_TEXT;
	private boolean isNextPageButton;
	private boolean playPageTurnSound;
	public PageTurnWidget(int x, int y, boolean isNextPageButton, ButtonWidget.PressAction action, boolean playPageTurnSound) { throw new UnsupportedOperationException(); }
	public void drawIcon(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
	public void playDownSound(SoundManager soundManager) { throw new UnsupportedOperationException(); }
	public boolean isClickable() { throw new UnsupportedOperationException(); }
	public PageTurnWidget() {}
}
