package net.minecraft.client.gui.screen;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.SharedConstants;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.advancement.AdvancementsScreen;
import net.minecraft.client.gui.screen.multiplayer.SocialInteractionsScreen;
import net.minecraft.client.gui.screen.option.OptionsScreen;
import net.minecraft.client.gui.tooltip.Tooltip;
import net.minecraft.client.gui.widget.*;
import net.minecraft.client.option.GameOptions;
import net.minecraft.client.toast.NowPlayingToast;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.dialog.Dialogs;
import net.minecraft.dialog.type.Dialog;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.entry.RegistryEntryList;
import net.minecraft.registry.tag.DialogTags;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.server.ServerLinks;
import net.minecraft.sound.SoundCategory;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.Urls;
import org.jspecify.annotations.Nullable;
import java.net.URI;
import java.util.Optional;
import java.util.function.Supplier;

public class GameMenuScreen extends Screen {
	private static Identifier DRAFT_REPORT_ICON_TEXTURE;
	private static int GRID_COLUMNS;
	private static int BUTTONS_TOP_MARGIN;
	private static int GRID_MARGIN;
	private static int WIDE_BUTTON_WIDTH;
	private static int NORMAL_BUTTON_WIDTH;
	private static Text RETURN_TO_GAME_TEXT;
	private static Text ADVANCEMENTS_TEXT;
	private static Text STATS_TEXT;
	private static Text SEND_FEEDBACK_TEXT;
	private static Text REPORT_BUGS_TEXT;
	private static Text FEEDBACK_TEXT;
	private static Text OPTIONS_TEXT;
	private static Text SHARE_TO_LAN_TEXT;
	private static Text PLAYER_REPORTING_TEXT;
	private static Text GAME_TEXT;
	private static Text PAUSED_TEXT;
	private static Tooltip CUSTOM_OPTIONS_TOOLTIP;
	private boolean showMenu;
	private ButtonWidget exitButton;
	public GameMenuScreen(boolean showMenu) { throw new UnsupportedOperationException(); }
	public boolean shouldShowMenu() { throw new UnsupportedOperationException(); }
	protected void init() { throw new UnsupportedOperationException(); }
	private void initWidgets() { throw new UnsupportedOperationException(); }
	private Optional<? extends RegistryEntry<Dialog>> getCustomOptionsDialog() { throw new UnsupportedOperationException(); }
	static void addFeedbackAndBugsButtons(Screen parentScreen, GridWidget.Adder gridAdder) { throw new UnsupportedOperationException(); }
	private void addFeedbackAndCustomOptionsButtons(MinecraftClient client, RegistryEntry<Dialog> dialog, GridWidget.Adder gridAdder) { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
	public void renderBackground(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
	public boolean shouldShowNowPlayingToast() { throw new UnsupportedOperationException(); }
	private ButtonWidget createButton(Text text, Supplier<Screen> screenSupplier) { throw new UnsupportedOperationException(); }
	private static ButtonWidget createUrlButton(Screen parent, Text text, URI uri) { throw new UnsupportedOperationException(); }
	static class FeedbackScreen extends Screen {
		private static Text TITLE;
		public Screen parent;
		private ThreePartsLayoutWidget layoutWidget;
		public FeedbackScreen(Screen parent) { throw new UnsupportedOperationException(); }
		protected void init() { throw new UnsupportedOperationException(); }
		protected void refreshWidgetPositions() { throw new UnsupportedOperationException(); }
		public void close() { throw new UnsupportedOperationException(); }
		public FeedbackScreen() {}
	}
	public GameMenuScreen() {}
}
