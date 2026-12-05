package net.minecraft.client.gui.screen.ingame;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.Alignment;
import net.minecraft.client.font.DrawnTextConsumer;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.PageTurnWidget;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.WritableBookContentComponent;
import net.minecraft.component.type.WrittenBookContentComponent;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.text.*;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import org.jspecify.annotations.Nullable;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class BookScreen extends Screen {
	public static int PAGE_INDICATOR_Y_OFFSET;
	public static int TEXT_X_OFFSET;
	public static int TEXT_Y_OFFSET;
	private static int TEXTURE_WIDTH;
	private static int TEXTURE_HEIGHT;
	private static int PAGE_INDICATOR_X_OFFSET;
	private static int PAGE_TURN_BUTTON_Y_OFFSET;
	private static int PREV_PAGE_BUTTON_X_OFFSET;
	private static int NEXT_PAGE_BUTTON_X_OFFSET;
	private static int CLOSE_BUTTON_WIDTH;
	private static int LINE_HEIGHT;
	private static int KEY_PAGE_UP;
	private static int KEY_PAGE_DOWN;
	private static int LEFT_MOUSE_BUTTON;
	private static Text TITLE_TEXT;
	private static Style TEXT_STYLE;
	public static BookScreen.Contents EMPTY_PROVIDER;
	public static Identifier BOOK_TEXTURE;
	protected static int MAX_TEXT_WIDTH;
	protected static int MAX_TEXT_HEIGHT;
	protected static int WIDTH;
	protected static int HEIGHT;
	private BookScreen.Contents contents;
	private int pageIndex;
	private List<OrderedText> cachedPage;
	private int cachedPageIndex;
	private Text pageIndexText;
	private PageTurnWidget nextPageButton;
	private PageTurnWidget previousPageButton;
	private boolean pageTurnSound;
	public BookScreen(BookScreen.Contents pageProvider) { throw new UnsupportedOperationException(); }
	public BookScreen() { throw new UnsupportedOperationException(); }
	public BookScreen(BookScreen.Contents contents, boolean playPageTurnSound) { throw new UnsupportedOperationException(); }
	public void setPageProvider(BookScreen.Contents pageProvider) { throw new UnsupportedOperationException(); }
	public boolean setPage(int index) { throw new UnsupportedOperationException(); }
	protected boolean jumpToPage(int page) { throw new UnsupportedOperationException(); }
	protected void init() { throw new UnsupportedOperationException(); }
	public Text getNarratedTitle() { throw new UnsupportedOperationException(); }
	private Text getPageIndicatorText() { throw new UnsupportedOperationException(); }
	protected void addCloseButton() { throw new UnsupportedOperationException(); }
	protected void addPageButtons() { throw new UnsupportedOperationException(); }
	private int getPageCount() { throw new UnsupportedOperationException(); }
	protected void goToPreviousPage() { throw new UnsupportedOperationException(); }
	protected void goToNextPage() { throw new UnsupportedOperationException(); }
	private void updatePageButtons() { throw new UnsupportedOperationException(); }
	public boolean keyPressed(KeyInput input) { throw new UnsupportedOperationException(); }
	public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
	private void renderPageContent(DrawnTextConsumer drawer, boolean clickMode) { throw new UnsupportedOperationException(); }
	public void renderBackground(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
	private int getBookX() { throw new UnsupportedOperationException(); }
	private int getBookY() { throw new UnsupportedOperationException(); }
	protected int getCloseButtonY() { throw new UnsupportedOperationException(); }
	public boolean mouseClicked(Click click, boolean doubled) { throw new UnsupportedOperationException(); }
	protected boolean handleClickEvent(ClickEvent clickEvent) { throw new UnsupportedOperationException(); }
	protected void closeScreen() { throw new UnsupportedOperationException(); }
	public boolean deferSubtitles() { throw new UnsupportedOperationException(); }
	public record Contents(List<Text> pages) {
		public int getPageCount() { throw new UnsupportedOperationException(); }
		public Text getPage(int index) { throw new UnsupportedOperationException(); }
		public static BookScreen.Contents create(ItemStack stack) { throw new UnsupportedOperationException(); }
	}
}
