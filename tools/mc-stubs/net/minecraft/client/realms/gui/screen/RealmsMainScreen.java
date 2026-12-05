package net.minecraft.client.realms.gui.screen;

import com.google.common.collect.Lists;
import com.google.common.util.concurrent.RateLimiter;
import com.mojang.logging.LogUtils;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.SharedConstants;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.PlayerSkinDrawer;
import net.minecraft.client.gui.ScreenRect;
import net.minecraft.client.gui.screen.ButtonTextures;
import net.minecraft.client.gui.screen.ConfirmLinkScreen;
import net.minecraft.client.gui.screen.PopupScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.tooltip.ProfilesTooltipComponent;
import net.minecraft.client.gui.tooltip.Tooltip;
import net.minecraft.client.gui.tooltip.TooltipState;
import net.minecraft.client.gui.widget.*;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.realms.Ping;
import net.minecraft.client.realms.RealmsAvailability;
import net.minecraft.client.realms.RealmsClient;
import net.minecraft.client.realms.RealmsPeriodicCheckers;
import net.minecraft.client.realms.dto.*;
import net.minecraft.client.realms.exception.RealmsServiceException;
import net.minecraft.client.realms.gui.RealmsPopups;
import net.minecraft.client.realms.task.RealmsPrepareConnectionTask;
import net.minecraft.client.realms.util.PeriodicRunnerFactory;
import net.minecraft.client.realms.util.RealmsPersistence;
import net.minecraft.client.realms.util.RealmsServerFilterer;
import net.minecraft.client.realms.util.RealmsUtil;
import net.minecraft.client.sound.PositionedSoundInstance;
import net.minecraft.client.texture.PlayerSkinCache;
import net.minecraft.component.type.ProfileComponent;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.Identifier;
import net.minecraft.util.Urls;
import net.minecraft.util.Util;
import net.minecraft.world.GameMode;
import org.apache.commons.lang3.StringUtils;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;
import java.util.function.Supplier;

public class RealmsMainScreen extends RealmsScreen {
	static Identifier INFO_ICON_TEXTURE;
	static Identifier NEW_REALM_ICON_TEXTURE;
	static Identifier EXPIRED_STATUS_TEXTURE;
	static Identifier EXPIRES_SOON_STATUS_TEXTURE;
	static Identifier OPEN_STATUS_TEXTURE;
	static Identifier CLOSED_STATUS_TEXTURE;
	private static Identifier INVITE_ICON_TEXTURE;
	private static Identifier NEWS_ICON_TEXTURE;
	public static Identifier HARDCORE_ICON_TEXTURE;
	static Logger LOGGER;
	private static Identifier NO_REALMS_TEXTURE;
	private static Text MENU_TEXT;
	private static Text LOADING_TEXT;
	static Text UNINITIALIZED_TEXT;
	static Text EXPIRED_LIST_TEXT;
	private static Text EXPIRED_RENEW_TEXT;
	static Text EXPIRED_TRIAL_TEXT;
	private static Text PLAY_TEXT;
	private static Text LEAVE_TEXT;
	private static Text CONFIGURE_TEXT;
	static Text EXPIRED_TEXT;
	static Text EXPIRES_SOON_TEXT;
	static Text EXPIRES_IN_A_DAY_TEXT;
	static Text OPEN_TEXT;
	static Text CLOSED_TEXT;
	static Text UNINITIALIZED_BUTTON_NARRATION;
	private static Text NO_REALMS_TEXT;
	private static Text NO_PENDING_TOOLTIP;
	private static Text PENDING_TOOLTIP;
	private static Text INCOMPATIBLE_POPUP_TITLE;
	private static Text INCOMPATIBLE_RELEASE_TYPE_MESSAGE;
	private static int BUTTON_WIDTH;
	private static int PERIODIC_CHECK_INTERVAL_SECONDS;
	private static int BOTTOM_BUTTON_COUNT;
	private static int SERVER_LIST_WIDTH;
	private static int EDGE_PADDING;
	private static int LIST_ENTRY_HEIGHT;
	private static int ICON_PADDING;
	private static int NEW_REALM_ICON_WIDTH;
	private static int NEW_REALM_ICON_HEIGHT;
	private static int HEADER_SIDE_WIDTH;
	private static boolean GAME_ON_SNAPSHOT;
	private static boolean showingSnapshotRealms;
	private CompletableFuture<RealmsAvailability.Info> availabilityInfo;
	private PeriodicRunnerFactory.RunnersManager periodicRunnersManager;
	private Set<UUID> seenNotifications;
	private static boolean regionsPinged;
	private RateLimiter rateLimiter;
	private Screen parent;
	private ButtonWidget playButton;
	private ButtonWidget backButton;
	private ButtonWidget renewButton;
	private ButtonWidget configureButton;
	private ButtonWidget leaveButton;
	public RealmsMainScreen.RealmSelectionList realmSelectionList;
	public RealmsServerFilterer serverFilterer;
	public List<RealmsServer> availableSnapshotServers;
	public RealmsServerPlayerList onlinePlayers;
	private boolean trialAvailable;
	private String newsLink;
	public List<RealmsNotification> notifications;
	private ButtonWidget purchaseButton;
	private RealmsMainScreen.NotificationButtonWidget inviteButton;
	private RealmsMainScreen.NotificationButtonWidget newsButton;
	private RealmsMainScreen.LoadStatus loadStatus;
	private ThreePartsLayoutWidget layout;
	public RealmsMainScreen(Screen parent) { throw new UnsupportedOperationException(); }
	public void init() { throw new UnsupportedOperationException(); }
	public static boolean isSnapshotRealmsEligible() { throw new UnsupportedOperationException(); }
	protected void refreshWidgetPositions() { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	private void updateLoadStatus() { throw new UnsupportedOperationException(); }
	private void onLoadStatusChange(RealmsMainScreen.LoadStatus loadStatus) { throw new UnsupportedOperationException(); }
	private ThreePartsLayoutWidget makeLayoutFor(RealmsMainScreen.LoadStatus loadStatus) { throw new UnsupportedOperationException(); }
	private LayoutWidget makeHeader() { throw new UnsupportedOperationException(); }
	private LayoutWidget makeInnerLayout(RealmsMainScreen.LoadStatus loadStatus) { throw new UnsupportedOperationException(); }
	private DirectionalLayoutWidget makeNoRealmsLayout() { throw new UnsupportedOperationException(); }
	void refreshButtons() { throw new UnsupportedOperationException(); }
	private boolean shouldRenewButtonBeActive(RealmsServer server) { throw new UnsupportedOperationException(); }
	private boolean shouldConfigureButtonBeActive(RealmsServer server) { throw new UnsupportedOperationException(); }
	private boolean shouldLeaveButtonBeActive(RealmsServer server) { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public static void resetPendingInvitesCount() { throw new UnsupportedOperationException(); }
	public static void resetServerList() { throw new UnsupportedOperationException(); }
	private void resetPeriodicCheckers() { throw new UnsupportedOperationException(); }
	private PeriodicRunnerFactory.RunnersManager createPeriodicRunnersManager(RealmsPeriodicCheckers periodicCheckers) { throw new UnsupportedOperationException(); }
	void markAsSeen(Collection<RealmsNotification> notifications) { throw new UnsupportedOperationException(); }
	private static <T>void request(RealmsMainScreen.Request<T> request, Consumer<T> resultConsumer) { throw new UnsupportedOperationException(); }
	private void refresh() { throw new UnsupportedOperationException(); }
	private void pingRegions() { throw new UnsupportedOperationException(); }
	private List<Long> getOwnedNonExpiredWorldIds() { throw new UnsupportedOperationException(); }
	private void onRenew(RealmsServer realmsServer) { throw new UnsupportedOperationException(); }
	private void configureClicked(RealmsServer serverData) { throw new UnsupportedOperationException(); }
	private void leaveClicked(RealmsServer selectedServer) { throw new UnsupportedOperationException(); }
	private RealmsServer getSelectedServer() { throw new UnsupportedOperationException(); }
	private void leaveServer(RealmsServer server) { throw new UnsupportedOperationException(); }
	void dismissNotification(UUID notification) { throw new UnsupportedOperationException(); }
	public void removeSelection() { throw new UnsupportedOperationException(); }
	public Text getNarratedTitle() { throw new UnsupportedOperationException(); }
	public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
	private void showBuyRealmsScreen() { throw new UnsupportedOperationException(); }
	public static void play(RealmsServer serverData, Screen parent) { throw new UnsupportedOperationException(); }
	public static void play(RealmsServer server, Screen parent, boolean needsPreparation) { throw new UnsupportedOperationException(); }
	private static void showCompatibilityScreen(RealmsServer server, Screen parent, Text title, Text description, Text confirmText) { throw new UnsupportedOperationException(); }
	private static void showNeedsUpgradeScreen(RealmsServer serverData, Screen parent) { throw new UnsupportedOperationException(); }
	public static Text getVersionText(String version, boolean compatible) { throw new UnsupportedOperationException(); }
	public static Text getVersionText(String version, int color) { throw new UnsupportedOperationException(); }
	public static Text getGameModeText(int id, boolean hardcore) { throw new UnsupportedOperationException(); }
	static boolean isSelfOwnedServer(RealmsServer server) { throw new UnsupportedOperationException(); }
	private boolean isOwnedNotExpired(RealmsServer serverData) { throw new UnsupportedOperationException(); }
	private void drawEnvironmentText(DrawContext context, String text, int color) { throw new UnsupportedOperationException(); }
	static class CrossButton extends TexturedButtonWidget {
		private static ButtonTextures TEXTURES;
		public CrossButton(ButtonWidget.PressAction onPress, net.minecraft.text.Text tooltip) { throw new UnsupportedOperationException(); }
		public CrossButton() {}
	}
	abstract class Entry extends AlwaysSelectedEntryListWidget.Entry<RealmsMainScreen.Entry> {
		protected static int STATUS_ICON_MARGIN_RIGHT;
		private static int PLAYER_HEAD_SIZE;
		protected static int STATUS_ICON_OFFSET_X;
		protected static int STATUS_ICON_OFFSET_Y;
		protected void renderStatusIcon(RealmsServer server, DrawContext context, int x, int y, int mouseX, int mouseY) { throw new UnsupportedOperationException(); }
		private void drawTextureWithTooltip(DrawContext context, int x, int y, int mouseX, int mouseY, Identifier texture, Supplier<Text> tooltip) { throw new UnsupportedOperationException(); }
		protected void drawServerNameAndVersion(DrawContext context, int y, int x, int width, int color, RealmsServer server) { throw new UnsupportedOperationException(); }
		protected void drawDescription(DrawContext context, int y, int x, int width, RealmsServer server) { throw new UnsupportedOperationException(); }
		protected void drawOwnerOrExpiredText(DrawContext context, int y, int x, RealmsServer server) { throw new UnsupportedOperationException(); }
		protected void drawTrimmedText(DrawContext context, String string, int left, int y, int right, int color) { throw new UnsupportedOperationException(); }
		protected int getVersionRight(int x, int width, Text version) { throw new UnsupportedOperationException(); }
		protected int getGameModeRight(int x, int width, Text gameMode) { throw new UnsupportedOperationException(); }
		protected int drawGameMode(RealmsServer server, DrawContext context, int x, int entryWidth, int y) { throw new UnsupportedOperationException(); }
		protected int getNameY(int y) { throw new UnsupportedOperationException(); }
		protected int getTextHeight() { throw new UnsupportedOperationException(); }
		protected int getNameX(int x) { throw new UnsupportedOperationException(); }
		protected int getDescriptionY(int y) { throw new UnsupportedOperationException(); }
		protected int getStatusY(int y) { throw new UnsupportedOperationException(); }
	}
	static enum LoadStatus {
		LOADING, NO_REALMS, LIST;
	}
	static class NotificationButtonWidget extends TextIconButtonWidget.IconOnly {
		private static Identifier[] TEXTURES;
		private static int UNLIMITED_NOTIFICATIONS;
		private static int SIZE;
		private static int TEXTURE_SIZE;
		private int notificationCount;
		public NotificationButtonWidget(net.minecraft.text.Text message, Identifier texture, ButtonWidget.PressAction onPress, net.minecraft.text.Text tooltip) { throw new UnsupportedOperationException(); }
		int getNotificationCount() { throw new UnsupportedOperationException(); }
		public void setNotificationCount(int notificationCount) { throw new UnsupportedOperationException(); }
		public void drawIcon(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
		private void render(DrawContext context) { throw new UnsupportedOperationException(); }
		public NotificationButtonWidget() {}
	}
	class ParentRealmSelectionListEntry extends RealmsMainScreen.Entry {
		private RealmsServer server;
		private TooltipState tooltip;
		public ParentRealmSelectionListEntry(RealmsServer server) { throw new UnsupportedOperationException(); }
		public void render(DrawContext context, int mouseX, int mouseY, boolean hovered, float deltaTicks) { throw new UnsupportedOperationException(); }
		public Text getNarration() { throw new UnsupportedOperationException(); }
		public ParentRealmSelectionListEntry() {}
	}
	class RealmSelectionList extends AlwaysSelectedEntryListWidget<RealmsMainScreen.Entry> {
		public RealmSelectionList() { throw new UnsupportedOperationException(); }
		public void setSelected(RealmsMainScreen.Entry entry) { throw new UnsupportedOperationException(); }
		public int getRowWidth() { throw new UnsupportedOperationException(); }
		void refresh(RealmsMainScreen mainScreen) { throw new UnsupportedOperationException(); }
		private void addVisitEntries(RealmsNotification.VisitUrl url, RealmsMainScreen mainScreen, RealmsMainScreen.Entry selectedEntry) { throw new UnsupportedOperationException(); }
		private void addServerEntries(RealmsMainScreen.Entry selectedEntry) { throw new UnsupportedOperationException(); }
	}
	class RealmSelectionListEntry extends RealmsMainScreen.Entry {
		private static Text ONLINE_PLAYERS_TEXT;
		private static int FONT_HEIGHT;
		private static int PLAYER_ICON_SPACING;
		private static int TEXT_OFFSET_FROM_ICON;
		public RealmsServer server;
		private TooltipState tooltip;
		public RealmSelectionListEntry(RealmsServer server) { throw new UnsupportedOperationException(); }
		public void render(DrawContext context, int mouseX, int mouseY, boolean hovered, float deltaTicks) { throw new UnsupportedOperationException(); }
		private boolean drawPlayers(DrawContext context, int top, int left, int width, int height, int mouseX, int mouseY, float tickProgress) { throw new UnsupportedOperationException(); }
		private void play() { throw new UnsupportedOperationException(); }
		private void createRealm() { throw new UnsupportedOperationException(); }
		public boolean mouseClicked(Click click, boolean doubled) { throw new UnsupportedOperationException(); }
		public boolean keyPressed(KeyInput input) { throw new UnsupportedOperationException(); }
		public Text getNarration() { throw new UnsupportedOperationException(); }
		public RealmsServer getRealmsServer() { throw new UnsupportedOperationException(); }
		public RealmSelectionListEntry() {}
	}
	interface Request<T> {
		T request(RealmsClient client) throws RealmsServiceException;
	}
	class SnapshotEntry extends RealmsMainScreen.Entry {
		private static Text START_TEXT;
		private static int SNAPSHOT_TEXT_OFFSET_Y;
		private TooltipState tooltip;
		private RealmsServer server;
		public SnapshotEntry(RealmsServer server) { throw new UnsupportedOperationException(); }
		public void render(DrawContext context, int mouseX, int mouseY, boolean hovered, float deltaTicks) { throw new UnsupportedOperationException(); }
		public boolean mouseClicked(Click click, boolean doubled) { throw new UnsupportedOperationException(); }
		public boolean keyPressed(KeyInput input) { throw new UnsupportedOperationException(); }
		private void showPopup() { throw new UnsupportedOperationException(); }
		public Text getNarration() { throw new UnsupportedOperationException(); }
		public SnapshotEntry() {}
	}
	class VisitUrlNotification extends RealmsMainScreen.Entry {
		private static int NOTIFICATION_ICON_WIDTH;
		public static int NOTIFICATION_ICON_MARGIN;
		public static int NOTIFICATION_BUTTON_WIDTH;
		private Text message;
		private List<ClickableWidget> gridChildren;
		private RealmsMainScreen.CrossButton dismissButton;
		private MultilineTextWidget textWidget;
		private GridWidget grid;
		private SimplePositioningWidget textGrid;
		private ButtonWidget urlButton;
		private int width;
		public VisitUrlNotification(RealmsMainScreen parent, int lines, Text message, RealmsNotification.VisitUrl url) { throw new UnsupportedOperationException(); }
		public boolean keyPressed(KeyInput input) { throw new UnsupportedOperationException(); }
		private void setWidth() { throw new UnsupportedOperationException(); }
		private void updateWidth(int width) { throw new UnsupportedOperationException(); }
		public static int getTextWidth(int width) { throw new UnsupportedOperationException(); }
		public void render(DrawContext context, int mouseX, int mouseY, boolean hovered, float deltaTicks) { throw new UnsupportedOperationException(); }
		public boolean mouseClicked(Click click, boolean doubled) { throw new UnsupportedOperationException(); }
		public Text getMessage() { throw new UnsupportedOperationException(); }
		public Text getNarration() { throw new UnsupportedOperationException(); }
		public VisitUrlNotification() {}
	}
	public RealmsMainScreen() {}
}
