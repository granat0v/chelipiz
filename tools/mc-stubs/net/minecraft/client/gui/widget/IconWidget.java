package net.minecraft.client.gui.widget;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.navigation.GuiNavigation;
import net.minecraft.client.gui.navigation.GuiNavigationPath;
import net.minecraft.client.gui.screen.narration.NarrationMessageBuilder;
import net.minecraft.client.sound.SoundManager;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.util.Identifier;
import org.jspecify.annotations.Nullable;

public abstract class IconWidget extends ClickableWidget {
	public IconWidget(int x, int y, int width, int height) { throw new UnsupportedOperationException(); }
	public static IconWidget create(int width, int height, Identifier texture, int textureWidth, int textureHeight) { throw new UnsupportedOperationException(); }
	public static IconWidget create(int width, int height, Identifier texture) { throw new UnsupportedOperationException(); }
	protected void appendClickableNarrations(NarrationMessageBuilder builder) { throw new UnsupportedOperationException(); }
	public void playDownSound(SoundManager soundManager) { throw new UnsupportedOperationException(); }
	public boolean isInteractable() { throw new UnsupportedOperationException(); }
	public abstract void setTexture(Identifier texture);
	public GuiNavigationPath getNavigationPath(GuiNavigation navigation) { throw new UnsupportedOperationException(); }
	static class Simple extends IconWidget {
		private Identifier texture;
		public Simple(int x, int y, int width, int height, Identifier texture) { throw new UnsupportedOperationException(); }
		public void renderWidget(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
		public void setTexture(Identifier texture) { throw new UnsupportedOperationException(); }
		public Simple() {}
	}
	static class Texture extends IconWidget {
		private Identifier texture;
		private int textureWidth;
		private int textureHeight;
		public Texture(int x, int y, int width, int height, Identifier texture, int textureWidth, int textureHeight) { throw new UnsupportedOperationException(); }
		protected void renderWidget(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
		public void setTexture(Identifier texture) { throw new UnsupportedOperationException(); }
		public Texture() {}
	}
	public IconWidget() {}
}
