package net.minecraft.client.gui.widget;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.narration.NarrationMessageBuilder;
import net.minecraft.client.gui.tooltip.Tooltip;
import net.minecraft.client.input.AbstractInput;
import net.minecraft.text.MutableText;
import org.jspecify.annotations.Nullable;
import java.util.function.Supplier;

public abstract class ButtonWidget extends PressableWidget {
	public static int DEFAULT_WIDTH_SMALL;
	public static int DEFAULT_WIDTH;
	public static int DEFAULT_HEIGHT;
	protected static ButtonWidget.NarrationSupplier DEFAULT_NARRATION_SUPPLIER;
	protected ButtonWidget.PressAction onPress;
	protected ButtonWidget.NarrationSupplier narrationSupplier;
	public static ButtonWidget.Builder builder(net.minecraft.text.Text message, ButtonWidget.PressAction onPress) { throw new UnsupportedOperationException(); }
	public ButtonWidget(int x, int y, int width, int height, net.minecraft.text.Text message, ButtonWidget.PressAction onPress, ButtonWidget.NarrationSupplier narrationSupplier) { throw new UnsupportedOperationException(); }
	public void onPress(AbstractInput input) { throw new UnsupportedOperationException(); }
	protected MutableText getNarrationMessage() { throw new UnsupportedOperationException(); }
	public void appendClickableNarrations(NarrationMessageBuilder builder) { throw new UnsupportedOperationException(); }
	public static class Builder {
		private net.minecraft.text.Text message;
		private ButtonWidget.PressAction onPress;
		private Tooltip tooltip;
		private int x;
		private int y;
		private int width;
		private int height;
		private ButtonWidget.NarrationSupplier narrationSupplier;
		public Builder(net.minecraft.text.Text message, ButtonWidget.PressAction onPress) { throw new UnsupportedOperationException(); }
		public ButtonWidget.Builder position(int x, int y) { throw new UnsupportedOperationException(); }
		public ButtonWidget.Builder width(int width) { throw new UnsupportedOperationException(); }
		public ButtonWidget.Builder size(int width, int height) { throw new UnsupportedOperationException(); }
		public ButtonWidget.Builder dimensions(int x, int y, int width, int height) { throw new UnsupportedOperationException(); }
		public ButtonWidget.Builder tooltip(Tooltip tooltip) { throw new UnsupportedOperationException(); }
		public ButtonWidget.Builder narrationSupplier(ButtonWidget.NarrationSupplier narrationSupplier) { throw new UnsupportedOperationException(); }
		public ButtonWidget build() { throw new UnsupportedOperationException(); }
		public Builder() {}
	}
	public interface NarrationSupplier {
		MutableText createNarrationMessage(Supplier<MutableText> textSupplier);
	}
	public interface PressAction {
		void onPress(ButtonWidget button);
	}
	public static class Text extends ButtonWidget {
		public Text(int x, int y, int width, int height, net.minecraft.text.Text text, ButtonWidget.PressAction pressAction, ButtonWidget.NarrationSupplier narrationSupplier) { throw new UnsupportedOperationException(); }
		protected void drawIcon(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
		public Text() {}
	}
	public ButtonWidget() {}
}
