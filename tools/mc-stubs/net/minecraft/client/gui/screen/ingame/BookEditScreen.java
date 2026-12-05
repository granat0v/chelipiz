package net.minecraft.client.gui.screen.ingame;

import com.google.common.collect.Lists;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.Alignment;
import net.minecraft.client.font.DrawnTextConsumer;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.EditBoxWidget;
import net.minecraft.client.gui.widget.PageTurnWidget;
import net.minecraft.client.input.KeyInput;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.WritableBookContentComponent;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.network.packet.c2s.play.BookUpdateC2SPacket;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.text.RawFilteredPair;
import net.minecraft.text.Text;
import net.minecraft.util.Hand;
import java.util.List;
import java.util.ListIterator;
import java.util.Optional;

public class BookEditScreen extends Screen {
	public static int MAX_TEXT_WIDTH;
	public static int MAX_TEXT_HEIGHT;
	public static int WIDTH;
	public static int HEIGHT;
	public static int TEXTURE_WIDTH;
	public static int TEXTURE_HEIGHT;
	private static int EDIT_BOX_MARGIN;
	private static int BUTTON_WIDTH;
	private static int PAGE_TURN_BUTTON_Y_OFFSET;
	private static int PREV_PAGE_BUTTON_X_OFFSET;
	private static int NEXT_PAGE_BUTTON_X_OFFSET;
	private static int PAGE_INDICATOR_Y_OFFSET;
	private static int PAGE_INDICATOR_X_OFFSET;
	private static int MAX_PAGES;
	private static int EDIT_BOX_WIDTH;
	private static int EDIT_BOX_HEIGHT;
	private static int EDIT_BOX_Y;
	private static int EDIT_BOX_MAX_LENGTH;
	private static int TEXT_COLOR_BLACK;
	private static int KEY_PAGE_UP;
	private static int KEY_PAGE_DOWN;
	private static Text TITLE_TEXT;
	private static Text SIGN_BUTTON_TEXT;
	private PlayerEntity player;
	private ItemStack stack;
	private BookSigningScreen signingScreen;
	private int currentPage;
	private List<String> pages;
	private PageTurnWidget nextPageButton;
	private PageTurnWidget previousPageButton;
	private Hand hand;
	private Text pageIndicatorText;
	private EditBoxWidget editBox;
	public BookEditScreen(PlayerEntity player, ItemStack stack, Hand hand, WritableBookContentComponent writableBookContent) { throw new UnsupportedOperationException(); }
	private int countPages() { throw new UnsupportedOperationException(); }
	protected void init() { throw new UnsupportedOperationException(); }
	private int getBookX() { throw new UnsupportedOperationException(); }
	private int getBookY() { throw new UnsupportedOperationException(); }
	private int getButtonsY() { throw new UnsupportedOperationException(); }
	protected void setInitialFocus() { throw new UnsupportedOperationException(); }
	public Text getNarratedTitle() { throw new UnsupportedOperationException(); }
	private Text getPageIndicatorText() { throw new UnsupportedOperationException(); }
	private void openPreviousPage() { throw new UnsupportedOperationException(); }
	private void openNextPage() { throw new UnsupportedOperationException(); }
	private void updatePage() { throw new UnsupportedOperationException(); }
	private void updatePreviousPageButtonVisibility() { throw new UnsupportedOperationException(); }
	private void removeEmptyPages() { throw new UnsupportedOperationException(); }
	private void finalizeBook() { throw new UnsupportedOperationException(); }
	private void writeNbtData() { throw new UnsupportedOperationException(); }
	private void appendNewPage() { throw new UnsupportedOperationException(); }
	public boolean deferSubtitles() { throw new UnsupportedOperationException(); }
	public boolean keyPressed(KeyInput input) { throw new UnsupportedOperationException(); }
	public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
	private void renderPageContent(DrawnTextConsumer drawnTextConsumer) { throw new UnsupportedOperationException(); }
	public void renderBackground(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
	public BookEditScreen() {}
}
