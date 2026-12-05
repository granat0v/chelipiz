package net.minecraft.client.gui.screen;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.widget.*;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.Identifier;
import org.jspecify.annotations.Nullable;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public class PopupScreen extends Screen {
	private static Identifier BACKGROUND_TEXTURE;
	private static int VERTICAL_SPACING;
	private static int MARGIN_WIDTH;
	private static int BUTTON_HORIZONTAL_SPACING;
	private static int IMAGE_WIDTH;
	private static int IMAGE_HEIGHT;
	private static int DEFAULT_WIDTH;
	private static int MAX_BUTTON_WIDTH;
	private Screen backgroundScreen;
	private Identifier image;
	private Text message;
	private List<PopupScreen.Button> buttons;
	private Runnable onClosed;
	private int innerWidth;
	private DirectionalLayoutWidget layout;
	public PopupScreen(Screen backgroundScreen, int width, Identifier image, Text title, Text message, List<PopupScreen.Button> buttons, Runnable onClosed) { throw new UnsupportedOperationException(); }
	public void onDisplayed() { throw new UnsupportedOperationException(); }
	protected void init() { throw new UnsupportedOperationException(); }
	private DirectionalLayoutWidget createButtonLayout() { throw new UnsupportedOperationException(); }
	protected void refreshWidgetPositions() { throw new UnsupportedOperationException(); }
	public void renderBackground(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
	public Text getNarratedTitle() { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	public static class Builder {
		private Screen backgroundScreen;
		private Text title;
		private Text message;
		private int width;
		private Identifier image;
		private List<PopupScreen.Button> buttons;
		private Runnable onClosed;
		public Builder(Screen backgroundScreen, Text title) { throw new UnsupportedOperationException(); }
		public PopupScreen.Builder width(int width) { throw new UnsupportedOperationException(); }
		public PopupScreen.Builder image(Identifier image) { throw new UnsupportedOperationException(); }
		public PopupScreen.Builder message(Text message) { throw new UnsupportedOperationException(); }
		public PopupScreen.Builder button(Text message, Consumer<PopupScreen> action) { throw new UnsupportedOperationException(); }
		public PopupScreen.Builder onClosed(Runnable onClosed) { throw new UnsupportedOperationException(); }
		public PopupScreen build() { throw new UnsupportedOperationException(); }
		public Builder() {}
	}
	record Button(Text message, Consumer<PopupScreen> action) {
	}
	public PopupScreen() {}
}
