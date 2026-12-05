package net.minecraft.client.gui.screen;

import com.google.common.annotations.VisibleForTesting;
import com.google.common.collect.Lists;
import com.mojang.logging.LogUtils;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.SharedConstants;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.*;
import net.minecraft.client.gui.navigation.GuiNavigation;
import net.minecraft.client.gui.navigation.GuiNavigationPath;
import net.minecraft.client.gui.navigation.Navigable;
import net.minecraft.client.gui.navigation.NavigationDirection;
import net.minecraft.client.gui.screen.narration.NarrationMessageBuilder;
import net.minecraft.client.gui.screen.narration.NarrationPart;
import net.minecraft.client.gui.screen.narration.ScreenNarrator;
import net.minecraft.client.gui.widget.ClickableWidget;
import net.minecraft.client.gui.widget.CyclingButtonWidget;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.option.NarratorMode;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.network.packet.c2s.common.CustomClickActionC2SPacket;
import net.minecraft.server.command.CommandManager;
import net.minecraft.sound.MusicSound;
import net.minecraft.text.ClickEvent;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;
import net.minecraft.util.crash.CrashReport;
import net.minecraft.util.crash.CrashReportSection;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.net.URI;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

public abstract class Screen extends AbstractParentElement implements Drawable {
	private static Logger LOGGER;
	private static Text SCREEN_USAGE_TEXT;
	private static int CHAR_COLON;
	private static int CHAR_SLASH;
	private static int CHAR_UNDERSCORE;
	private static int CHAR_DASH;
	private static int CHAR_DOT;
	private static int CHAR_LOWERCASE_A;
	private static int CHAR_LOWERCASE_Z;
	private static int CHAR_DIGIT_0;
	private static int CHAR_DIGIT_9;
	public static Identifier MENU_BACKGROUND_TEXTURE;
	public static Identifier HEADER_SEPARATOR_TEXTURE;
	public static Identifier FOOTER_SEPARATOR_TEXTURE;
	private static Identifier INWORLD_MENU_BACKGROUND_TEXTURE;
	public static Identifier INWORLD_HEADER_SEPARATOR_TEXTURE;
	public static Identifier INWORLD_FOOTER_SEPARATOR_TEXTURE;
	private static int BACKGROUND_TEXTURE_SIZE;
	protected static float TOOLTIP_FADE_DURATION_MS;
	protected Text title;
	private List<Element> children;
	private List<Selectable> selectables;
	protected MinecraftClient client;
	private boolean screenInitialized;
	public int width;
	public int height;
	private List<Drawable> drawables;
	protected TextRenderer textRenderer;
	private static long SCREEN_INIT_NARRATION_DELAY;
	private static long NARRATOR_MODE_CHANGE_DELAY;
	private static long MOUSE_MOVE_NARRATION_DELAY;
	private static long MOUSE_PRESS_SCROLL_NARRATION_DELAY;
	private static long KEY_PRESS_NARRATION_DELAY;
	private ScreenNarrator narrator;
	private long elementNarrationStartTime;
	private long screenNarrationStartTime;
	protected CyclingButtonWidget<NarratorMode> narratorToggleButton;
	private Selectable selected;
	protected Executor executor;
	public Screen(Text title) { throw new UnsupportedOperationException(); }
	public Screen(MinecraftClient minecraftClient, TextRenderer textRenderer, Text text) { throw new UnsupportedOperationException(); }
	public Text getTitle() { throw new UnsupportedOperationException(); }
	public Text getNarratedTitle() { throw new UnsupportedOperationException(); }
	public final void renderWithTooltip(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
	public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
	public boolean keyPressed(KeyInput input) { throw new UnsupportedOperationException(); }
	private GuiNavigation.Tab getTabNavigation(boolean forward) { throw new UnsupportedOperationException(); }
	private GuiNavigation.Arrow getArrowNavigation(NavigationDirection direction) { throw new UnsupportedOperationException(); }
	protected void setInitialFocus() { throw new UnsupportedOperationException(); }
	protected void setInitialFocus(Element element) { throw new UnsupportedOperationException(); }
	public void blur() { throw new UnsupportedOperationException(); }
	protected void switchFocus(GuiNavigationPath path) { throw new UnsupportedOperationException(); }
	public boolean shouldCloseOnEsc() { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	protected <T extends Element & Drawable & Selectable>T addDrawableChild(T drawableElement) { throw new UnsupportedOperationException(); }
	protected <T extends Drawable>T addDrawable(T drawable) { throw new UnsupportedOperationException(); }
	protected <T extends Element & Selectable>T addSelectableChild(T child) { throw new UnsupportedOperationException(); }
	protected void remove(Element child) { throw new UnsupportedOperationException(); }
	protected void clearChildren() { throw new UnsupportedOperationException(); }
	public static List<Text> getTooltipFromItem(MinecraftClient client, ItemStack stack) { throw new UnsupportedOperationException(); }
	protected void insertText(String text, boolean override) { throw new UnsupportedOperationException(); }
	protected static void handleClickEvent(ClickEvent clickEvent, MinecraftClient client, Screen screenAfterRun) { throw new UnsupportedOperationException(); }
	protected static void handleBasicClickEvent(ClickEvent clickEvent, MinecraftClient client, Screen screenAfterRun) { throw new UnsupportedOperationException(); }
	protected static boolean handleOpenUri(MinecraftClient client, Screen screen, URI uri) { throw new UnsupportedOperationException(); }
	protected static void handleRunCommand(ClientPlayerEntity player, String command, Screen screenAfterRun) { throw new UnsupportedOperationException(); }
	public final void init(int width, int height) { throw new UnsupportedOperationException(); }
	protected void clearAndInit() { throw new UnsupportedOperationException(); }
	protected void setWidgetAlpha(float alpha) { throw new UnsupportedOperationException(); }
	public List<? extends Element> children() { throw new UnsupportedOperationException(); }
	protected void init() { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public void removed() { throw new UnsupportedOperationException(); }
	public void onDisplayed() { throw new UnsupportedOperationException(); }
	public void renderBackground(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
	protected void applyBlur(DrawContext context) { throw new UnsupportedOperationException(); }
	protected void renderPanoramaBackground(DrawContext context, float deltaTicks) { throw new UnsupportedOperationException(); }
	protected void renderDarkening(DrawContext context) { throw new UnsupportedOperationException(); }
	protected void renderDarkening(DrawContext context, int x, int y, int width, int height) { throw new UnsupportedOperationException(); }
	public static void renderBackgroundTexture(DrawContext context, Identifier texture, int x, int y, float u, float v, int width, int height) { throw new UnsupportedOperationException(); }
	public void renderInGameBackground(DrawContext context) { throw new UnsupportedOperationException(); }
	public boolean shouldPause() { throw new UnsupportedOperationException(); }
	public boolean deferSubtitles() { throw new UnsupportedOperationException(); }
	protected boolean allowRotatingPanorama() { throw new UnsupportedOperationException(); }
	public boolean keepOpenThroughPortal() { throw new UnsupportedOperationException(); }
	protected void refreshWidgetPositions() { throw new UnsupportedOperationException(); }
	public void resize(int width, int height) { throw new UnsupportedOperationException(); }
	public void addCrashReportSection(CrashReport report) { throw new UnsupportedOperationException(); }
	protected boolean isValidCharacterForName(String name, int codepoint, int cursorPos) { throw new UnsupportedOperationException(); }
	public boolean isMouseOver(double mouseX, double mouseY) { throw new UnsupportedOperationException(); }
	public void onFilesDropped(List<Path> paths) { throw new UnsupportedOperationException(); }
	private void setScreenNarrationDelay(long delayMs, boolean restartElementNarration) { throw new UnsupportedOperationException(); }
	private void setElementNarrationDelay(long delayMs) { throw new UnsupportedOperationException(); }
	private void setElementNarrationStartTime(long startTimeMs) { throw new UnsupportedOperationException(); }
	public void applyMouseMoveNarratorDelay() { throw new UnsupportedOperationException(); }
	public void applyMousePressScrollNarratorDelay() { throw new UnsupportedOperationException(); }
	public void applyKeyPressNarratorDelay() { throw new UnsupportedOperationException(); }
	private boolean isNarratorActive() { throw new UnsupportedOperationException(); }
	public void updateNarrator() { throw new UnsupportedOperationException(); }
	public void narrateScreenIfNarrationEnabled(boolean onlyChangedNarrations) { throw new UnsupportedOperationException(); }
	private void narrateScreen(boolean onlyChangedNarrations) { throw new UnsupportedOperationException(); }
	protected boolean hasUsageText() { throw new UnsupportedOperationException(); }
	protected void addScreenNarrations(NarrationMessageBuilder messageBuilder) { throw new UnsupportedOperationException(); }
	protected void addElementNarrations(NarrationMessageBuilder builder) { throw new UnsupportedOperationException(); }
	protected Text getUsageNarrationText() { throw new UnsupportedOperationException(); }
	public static Screen.SelectedElementNarrationData findSelectedElementData(List<? extends Selectable> selectables, Selectable currentSelected) { throw new UnsupportedOperationException(); }
	public void refreshNarrator(boolean previouslyDisabled) { throw new UnsupportedOperationException(); }
	public TextRenderer getTextRenderer() { throw new UnsupportedOperationException(); }
	public boolean showsStatusEffects() { throw new UnsupportedOperationException(); }
	public boolean canInterruptOtherScreen() { throw new UnsupportedOperationException(); }
	public ScreenRect getNavigationFocus() { throw new UnsupportedOperationException(); }
	public MusicSound getMusic() { throw new UnsupportedOperationException(); }
	public record SelectedElementNarrationData(Selectable selectable, int index, Selectable.SelectionType selectType) {
	}
	public Screen() {}
}
