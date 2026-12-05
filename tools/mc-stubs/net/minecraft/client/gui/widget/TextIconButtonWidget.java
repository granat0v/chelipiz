package net.minecraft.client.gui.widget;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.font.DrawnTextConsumer;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ButtonTextures;
import net.minecraft.client.gui.tooltip.Tooltip;
import net.minecraft.util.Identifier;
import org.jspecify.annotations.Nullable;

public abstract class TextIconButtonWidget extends ButtonWidget {
	protected ButtonTextures texture;
	protected int textureWidth;
	protected int textureHeight;
	public TextIconButtonWidget(int width, int height, net.minecraft.text.Text message, int textureWidth, int textureHeight, ButtonTextures textures, ButtonWidget.PressAction onPress, net.minecraft.text.Text tooltip, ButtonWidget.NarrationSupplier narrationSupplier) { throw new UnsupportedOperationException(); }
	protected void drawIcon(DrawContext context, int x, int y) { throw new UnsupportedOperationException(); }
	public static TextIconButtonWidget.Builder builder(net.minecraft.text.Text text, ButtonWidget.PressAction onPress, boolean hideLabel) { throw new UnsupportedOperationException(); }
	public static class Builder {
		private net.minecraft.text.Text text;
		private ButtonWidget.PressAction onPress;
		private boolean hideText;
		private int width;
		private int height;
		private ButtonTextures texture;
		private int textureWidth;
		private int textureHeight;
		private net.minecraft.text.Text tooltip;
		private ButtonWidget.NarrationSupplier narrationSupplier;
		public Builder(net.minecraft.text.Text text, ButtonWidget.PressAction onPress, boolean hideText) { throw new UnsupportedOperationException(); }
		public TextIconButtonWidget.Builder width(int width) { throw new UnsupportedOperationException(); }
		public TextIconButtonWidget.Builder dimension(int width, int height) { throw new UnsupportedOperationException(); }
		public TextIconButtonWidget.Builder texture(Identifier texture, int width, int height) { throw new UnsupportedOperationException(); }
		public TextIconButtonWidget.Builder texture(ButtonTextures texture, int width, int height) { throw new UnsupportedOperationException(); }
		public TextIconButtonWidget.Builder useTextAsTooltip() { throw new UnsupportedOperationException(); }
		public TextIconButtonWidget.Builder narration(ButtonWidget.NarrationSupplier narrationSupplier) { throw new UnsupportedOperationException(); }
		public TextIconButtonWidget build() { throw new UnsupportedOperationException(); }
		public Builder() {}
	}
	public static class IconOnly extends TextIconButtonWidget {
		public IconOnly(int width, int height, net.minecraft.text.Text text, int textureWidth, int textureHeight, ButtonTextures buttonTextures, ButtonWidget.PressAction pressAction, net.minecraft.text.Text tooltip, ButtonWidget.NarrationSupplier narrationSupplier) { throw new UnsupportedOperationException(); }
		public void drawIcon(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
		public IconOnly() {}
	}
	public static class WithText extends TextIconButtonWidget {
		public WithText(int width, int height, net.minecraft.text.Text text, int textureWidth, int textureHeight, ButtonTextures buttonTextures, ButtonWidget.PressAction pressAction, net.minecraft.text.Text tooltip, ButtonWidget.NarrationSupplier narrationSupplier) { throw new UnsupportedOperationException(); }
		public void drawIcon(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
		public WithText() {}
	}
	public TextIconButtonWidget() {}
}
