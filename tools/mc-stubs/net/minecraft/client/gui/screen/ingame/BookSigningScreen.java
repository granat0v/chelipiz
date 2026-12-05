package net.minecraft.client.gui.screen.ingame;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.client.input.KeyInput;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.network.packet.c2s.play.BookUpdateC2SPacket;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.Hand;
import net.minecraft.util.StringHelper;
import java.util.List;
import java.util.Optional;

public class BookSigningScreen extends Screen {
	private static Text EDIT_TITLE_TEXT;
	private static Text FINALIZE_WARNING_TEXT;
	private static Text TITLE_TEXT;
	private static Text TITLE_BOX_TEXT;
	private static int BOOK_WIDTH;
	private static int BOOK_Y;
	private static int TITLE_FIELD_WIDTH;
	private static int TITLE_FIELD_Y;
	private static int TITLE_FIELD_MAX_LENGTH;
	private static int BUTTON_Y;
	private static int BUTTON_WIDTH;
	private static int BUTTON_HEIGHT;
	private static int EDIT_TITLE_Y;
	private static int BYLINE_Y;
	private static int WARNING_Y;
	private static int TEXT_COLOR_BLACK;
	private static int TEXTURE_SIZE;
	private static int OFFHAND_SLOT;
	private BookEditScreen editScreen;
	private PlayerEntity player;
	private List<String> pages;
	private Hand hand;
	private Text bylineText;
	private TextFieldWidget bookTitleTextField;
	private String bookTitle;
	public BookSigningScreen(BookEditScreen editScreen, PlayerEntity player, Hand hand, List<String> pages) { throw new UnsupportedOperationException(); }
	protected void init() { throw new UnsupportedOperationException(); }
	protected void setInitialFocus() { throw new UnsupportedOperationException(); }
	private void onFinalize() { throw new UnsupportedOperationException(); }
	public boolean deferSubtitles() { throw new UnsupportedOperationException(); }
	public boolean keyPressed(KeyInput input) { throw new UnsupportedOperationException(); }
	public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
	public void renderBackground(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
	public BookSigningScreen() {}
}
