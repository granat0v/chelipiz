package net.minecraft.client.gui.screen;

import com.google.common.collect.Lists;
import it.unimi.dsi.fastutil.booleans.BooleanConsumer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.font.Alignment;
import net.minecraft.client.font.DrawnTextConsumer;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.text.ClickEvent;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.Identifier;
import org.jspecify.annotations.Nullable;
import java.util.List;

public class DeathScreen extends Screen {
	private static int BUTTON_COLUMNS;
	private static Identifier DRAFT_REPORT_ICON_TEXTURE;
	private static int BUTTONS_ENABLE_DELAY;
	private static int TITLE_SCALE;
	private static int TITLE_Y;
	private static int MESSAGE_Y;
	private static int SCORE_Y;
	private int ticksSinceDeath;
	private Text message;
	private boolean isHardcore;
	private ClientPlayerEntity decedent;
	private Text scoreText;
	private List<ButtonWidget> buttons;
	private ButtonWidget titleScreenButton;
	public DeathScreen(Text message, boolean isHardcore, ClientPlayerEntity decedent) { throw new UnsupportedOperationException(); }
	protected void init() { throw new UnsupportedOperationException(); }
	public boolean shouldCloseOnEsc() { throw new UnsupportedOperationException(); }
	private void onTitleScreenButtonClicked() { throw new UnsupportedOperationException(); }
	private void quitLevel() { throw new UnsupportedOperationException(); }
	public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
	private void drawTitles(DrawnTextConsumer drawer) { throw new UnsupportedOperationException(); }
	public void renderBackground(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
	static void fillBackgroundGradient(DrawContext context, int width, int height) { throw new UnsupportedOperationException(); }
	public boolean mouseClicked(Click click, boolean doubled) { throw new UnsupportedOperationException(); }
	public boolean shouldPause() { throw new UnsupportedOperationException(); }
	public boolean keepOpenThroughPortal() { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	private void setButtonsActive(boolean active) { throw new UnsupportedOperationException(); }
	public static class TitleScreenConfirmScreen extends ConfirmScreen {
		public TitleScreenConfirmScreen(BooleanConsumer callback, Text title, Text message, Text yesText, Text noText) { throw new UnsupportedOperationException(); }
		public void renderBackground(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
		public TitleScreenConfirmScreen() {}
	}
	public DeathScreen() {}
}
