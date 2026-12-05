package net.minecraft.client.gui.screen;

import com.google.common.collect.ImmutableList;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.font.Alignment;
import net.minecraft.client.font.DrawnTextConsumer;
import net.minecraft.client.font.MultilineText;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.text.Text;
import net.minecraft.text.Texts;
import java.util.List;

public class GraphicsWarningScreen extends Screen {
	private static int BUTTON_PADDING;
	private static int BUTTON_MARGIN;
	private static int BUTTON_HEIGHT;
	private static int LINE_HEIGHT;
	private static int TITLE_Y_OFFSET;
	private Text narrationMessage;
	private List<Text> message;
	private ImmutableList<ChoiceButton> choiceButtons;
	private MultilineText lines;
	private int linesY;
	private int buttonWidth;
	public GraphicsWarningScreen(Text title, List<Text> messages, ImmutableList<ChoiceButton> choiceButtons) { throw new UnsupportedOperationException(); }
	public Text getNarratedTitle() { throw new UnsupportedOperationException(); }
	public void init() { throw new UnsupportedOperationException(); }
	public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
	public boolean shouldCloseOnEsc() { throw new UnsupportedOperationException(); }
	public static final class ChoiceButton {
		public Text message;
		public ButtonWidget.PressAction pressAction;
		public ChoiceButton(Text message, ButtonWidget.PressAction pressAction) { throw new UnsupportedOperationException(); }
		public ChoiceButton() {}
	}
	public GraphicsWarningScreen() {}
}
