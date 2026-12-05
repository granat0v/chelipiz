package net.minecraft.client.gui.widget;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.text.MutableText;
import net.minecraft.util.Identifier;

public class LockButtonWidget extends ButtonWidget {
	private static int BUTTON_SIZE;
	private boolean locked;
	public LockButtonWidget(int x, int y, ButtonWidget.PressAction action) { throw new UnsupportedOperationException(); }
	protected MutableText getNarrationMessage() { throw new UnsupportedOperationException(); }
	public boolean isLocked() { throw new UnsupportedOperationException(); }
	public void setLocked(boolean locked) { throw new UnsupportedOperationException(); }
	public void drawIcon(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
	enum Icon {
		LOCKED, LOCKED_HOVER, LOCKED_DISABLED, UNLOCKED, UNLOCKED_HOVER, UNLOCKED_DISABLED;
		Icon() {}
		public Identifier texture;
		Icon(Identifier texture) { throw new UnsupportedOperationException(); }
	}
	public LockButtonWidget() {}
}
