package net.minecraft.client.gui.widget;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.narration.NarrationMessageBuilder;
import net.minecraft.client.gui.screen.narration.NarrationPart;
import net.minecraft.client.gui.tooltip.Tooltip;
import net.minecraft.client.input.AbstractInput;
import net.minecraft.client.option.SimpleOption;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.ColorHelper;
import org.jspecify.annotations.Nullable;

public class CheckboxWidget extends PressableWidget {
	private static Identifier SELECTED_HIGHLIGHTED_TEXTURE;
	private static Identifier SELECTED_TEXTURE;
	private static Identifier HIGHLIGHTED_TEXTURE;
	private static Identifier TEXTURE;
	private static int CHECKBOX_PADDING;
	private static int CHECKBOX_SIZE;
	private boolean checked;
	private CheckboxWidget.Callback callback;
	private MultilineTextWidget textWidget;
	public CheckboxWidget(int x, int y, int maxWidth, Text message, TextRenderer textRenderer, boolean checked, CheckboxWidget.Callback callback) { throw new UnsupportedOperationException(); }
	public int setMaxWidth(int max, TextRenderer textRenderer) { throw new UnsupportedOperationException(); }
	private int calculateWidth(int max, Text text, TextRenderer textRenderer) { throw new UnsupportedOperationException(); }
	private int calculateHeight(TextRenderer textRenderer) { throw new UnsupportedOperationException(); }
	static int calculateWidth(Text text, TextRenderer textRenderer) { throw new UnsupportedOperationException(); }
	public static CheckboxWidget.Builder builder(Text text, TextRenderer textRenderer) { throw new UnsupportedOperationException(); }
	public static int getCheckboxSize(TextRenderer textRenderer) { throw new UnsupportedOperationException(); }
	public void onPress(AbstractInput input) { throw new UnsupportedOperationException(); }
	public boolean isChecked() { throw new UnsupportedOperationException(); }
	public void appendClickableNarrations(NarrationMessageBuilder builder) { throw new UnsupportedOperationException(); }
	public void drawIcon(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
	public static class Builder {
		private Text message;
		private TextRenderer textRenderer;
		private int maxWidth;
		private int x;
		private int y;
		private CheckboxWidget.Callback callback;
		private boolean checked;
		private SimpleOption<Boolean> option;
		private Tooltip tooltip;
		public Builder(Text message, TextRenderer textRenderer) { throw new UnsupportedOperationException(); }
		public CheckboxWidget.Builder pos(int x, int y) { throw new UnsupportedOperationException(); }
		public CheckboxWidget.Builder callback(CheckboxWidget.Callback callback) { throw new UnsupportedOperationException(); }
		public CheckboxWidget.Builder checked(boolean checked) { throw new UnsupportedOperationException(); }
		public CheckboxWidget.Builder option(SimpleOption<Boolean> option) { throw new UnsupportedOperationException(); }
		public CheckboxWidget.Builder tooltip(Tooltip tooltip) { throw new UnsupportedOperationException(); }
		public CheckboxWidget.Builder maxWidth(int maxWidth) { throw new UnsupportedOperationException(); }
		public CheckboxWidget build() { throw new UnsupportedOperationException(); }
		public Builder() {}
	}
	public interface Callback {
		public static final CheckboxWidget.Callback EMPTY = null;
		void onValueChange(CheckboxWidget checkbox, boolean checked);
	}
	public CheckboxWidget() {}
}
