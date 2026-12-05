package net.minecraft.client.gui.screen;

import com.mojang.authlib.minecraft.BanDetails;
import com.mojang.logging.LogUtils;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.SharedConstants;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.LogoDrawer;
import net.minecraft.client.gui.RotatingCubeMapRenderer;
import net.minecraft.client.gui.screen.multiplayer.MultiplayerScreen;
import net.minecraft.client.gui.screen.multiplayer.MultiplayerWarningScreen;
import net.minecraft.client.gui.screen.option.AccessibilityOptionsScreen;
import net.minecraft.client.gui.screen.option.CreditsAndAttributionScreen;
import net.minecraft.client.gui.screen.option.LanguageOptionsScreen;
import net.minecraft.client.gui.screen.option.OptionsScreen;
import net.minecraft.client.gui.screen.world.CreateWorldScreen;
import net.minecraft.client.gui.screen.world.SelectWorldScreen;
import net.minecraft.client.gui.tooltip.Tooltip;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.PressableTextWidget;
import net.minecraft.client.gui.widget.TextIconButtonWidget;
import net.minecraft.client.realms.gui.screen.RealmsMainScreen;
import net.minecraft.client.realms.gui.screen.RealmsNotificationsScreen;
import net.minecraft.client.resource.language.I18n;
import net.minecraft.client.texture.TextureManager;
import net.minecraft.client.toast.SystemToast;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.server.MinecraftServer;
import net.minecraft.text.Text;
import net.minecraft.util.Util;
import net.minecraft.util.math.ColorHelper;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.gen.GeneratorOptions;
import net.minecraft.world.gen.WorldPresets;
import net.minecraft.world.level.storage.LevelStorage;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.io.IOException;
import java.util.Objects;

public class TitleScreen extends Screen {
	private static Logger LOGGER;
	private static Text NARRATOR_SCREEN_TITLE;
	private static Text COPYRIGHT;
	private static String DEMO_WORLD_NAME;
	private SplashTextRenderer splashText;
	private RealmsNotificationsScreen realmsNotificationGui;
	private boolean doBackgroundFade;
	private long backgroundFadeStart;
	private LogoDrawer logoDrawer;
	public TitleScreen() { throw new UnsupportedOperationException(); }
	public TitleScreen(boolean doBackgroundFade) { throw new UnsupportedOperationException(); }
	public TitleScreen(boolean doBackgroundFade, LogoDrawer logoDrawer) { throw new UnsupportedOperationException(); }
	private boolean isRealmsNotificationsGuiDisplayed() { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public static void registerTextures(TextureManager textureManager) { throw new UnsupportedOperationException(); }
	public boolean shouldPause() { throw new UnsupportedOperationException(); }
	public boolean shouldCloseOnEsc() { throw new UnsupportedOperationException(); }
	private static int BUTTON_SPACING;
	private static int BUTTON_WIDTH_WIDE;
	private static int BUTTON_WIDTH_NORMAL;
	private static int BUTTON_HEIGHT;
	private static int BOTTOM_ROW_OFFSET;
	private static int LANG_BUTTON_X_OFFSET;
	private static int ACCESS_BUTTON_X_OFFSET;
	protected void init() { throw new UnsupportedOperationException(); }
	private int addDevelopmentWidgets(int y, int spacingY) { throw new UnsupportedOperationException(); }
	private int addNormalWidgets(int y, int spacingY) { throw new UnsupportedOperationException(); }
	private Text getMultiplayerDisabledText() { throw new UnsupportedOperationException(); }
	private int addDemoWidgets(int y, int spacingY) { throw new UnsupportedOperationException(); }
	private boolean canReadDemoWorldData() { throw new UnsupportedOperationException(); }
	private static float FADE_DURATION_MS;
	public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
	public void renderBackground(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
	public boolean mouseClicked(Click click, boolean doubled) { throw new UnsupportedOperationException(); }
	public void removed() { throw new UnsupportedOperationException(); }
	public void onDisplayed() { throw new UnsupportedOperationException(); }
	private void onDemoDeletionConfirmed(boolean delete) { throw new UnsupportedOperationException(); }
	public boolean canInterruptOtherScreen() { throw new UnsupportedOperationException(); }
}
