package net.minecraft.client.gui.screen.multiplayer;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ConfirmLinkScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.ClickableWidget;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.client.gui.widget.ThreePartsLayoutWidget;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.client.network.ServerInfo;
import net.minecraft.client.network.SocialInteractionsManager;
import net.minecraft.client.util.NarratorManager;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.Identifier;
import net.minecraft.util.Urls;
import org.jspecify.annotations.Nullable;
import java.util.Collection;
import java.util.Locale;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

public class SocialInteractionsScreen extends Screen {
	private static Text TITLE;
	private static Identifier BACKGROUND_TEXTURE;
	private static Identifier SEARCH_ICON_TEXTURE;
	private static Text ALL_TAB_TITLE;
	private static Text HIDDEN_TAB_TITLE;
	private static Text BLOCKED_TAB_TITLE;
	private static Text SELECTED_ALL_TAB_TITLE;
	private static Text SELECTED_HIDDEN_TAB_TITLE;
	private static Text SELECTED_BLOCKED_TAB_TITLE;
	private static Text SEARCH_TEXT;
	static Text EMPTY_SEARCH_TEXT;
	private static Text EMPTY_HIDDEN_TEXT;
	private static Text EMPTY_BLOCKED_TEXT;
	private static Text BLOCKING_TEXT;
	private static int PADDING;
	private static int SEARCH_BOX_WIDTH;
	private static int HEADER_HEIGHT;
	private static int TABS_HEIGHT;
	private static int SEARCH_MAX_LENGTH;
	public static int PLAYER_LIST_Y;
	public static int TABS_Y;
	private static int SCREEN_WIDTH;
	private static int BUTTON_HEIGHT;
	private static int ROW_HEIGHT;
	private static int TAB_BUTTONS_Y;
	private static int SEARCH_BOX_Y;
	private static int SEARCH_ICON_OFFSET_X;
	private static int SEARCH_ICON_Y;
	private static int SEARCH_ICON_SIZE;
	private static int SEARCH_BOX_OFFSET_X;
	private ThreePartsLayoutWidget layout;
	private Screen parent;
	public SocialInteractionsPlayerListWidget playerList;
	public TextFieldWidget searchBox;
	private String currentSearch;
	private Tab currentTab;
	private ButtonWidget allTabButton;
	private ButtonWidget hiddenTabButton;
	private ButtonWidget blockedTabButton;
	private ButtonWidget blockingButton;
	private Text serverLabel;
	private int playerCount;
	public SocialInteractionsScreen() { throw new UnsupportedOperationException(); }
	public SocialInteractionsScreen(Screen parent) { throw new UnsupportedOperationException(); }
	private int getScreenHeight() { throw new UnsupportedOperationException(); }
	private int getPlayerListBottom() { throw new UnsupportedOperationException(); }
	private int getSearchBoxX() { throw new UnsupportedOperationException(); }
	public Text getNarratedTitle() { throw new UnsupportedOperationException(); }
	protected void init() { throw new UnsupportedOperationException(); }
	public void onDisplayed() { throw new UnsupportedOperationException(); }
	protected void refreshWidgetPositions() { throw new UnsupportedOperationException(); }
	protected void setInitialFocus() { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	private void setCurrentTab(Tab tab) { throw new UnsupportedOperationException(); }
	public void renderBackground(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
	public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
	public boolean keyPressed(KeyInput input) { throw new UnsupportedOperationException(); }
	public boolean shouldPause() { throw new UnsupportedOperationException(); }
	private void onSearchChange(String newSearch) { throw new UnsupportedOperationException(); }
	private void updateServerLabel(MinecraftClient mc) { throw new UnsupportedOperationException(); }
	public void setPlayerOnline(PlayerListEntry player) { throw new UnsupportedOperationException(); }
	public void setPlayerOffline(UUID uuid) { throw new UnsupportedOperationException(); }
	public enum Tab {
		ALL, HIDDEN, BLOCKED;
	}
}
