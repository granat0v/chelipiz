package net.minecraft.client.gui.screen;

import com.mojang.text2speech.Narrator;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.LogoDrawer;
import net.minecraft.client.gui.screen.option.AccessibilityOptionsScreen;
import net.minecraft.client.gui.screen.option.LanguageOptionsScreen;
import net.minecraft.client.gui.widget.*;
import net.minecraft.client.option.GameOptions;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.sound.SoundCategory;
import net.minecraft.text.Text;
import net.minecraft.util.Util;
import net.minecraft.util.math.MathHelper;
import org.jspecify.annotations.Nullable;

public class AccessibilityOnboardingScreen extends Screen {
	private static Text TITLE_TEXT;
	private static Text NARRATOR_PROMPT;
	private static int WIDGET_MARGIN;
	private static int NARRATOR_PROMPT_TICKS;
	private static float CLOSE_FADE_DURATION_MS;
	private static float OPEN_FADE_DURATION_MS;
	private static int CONTENT_WIDTH;
	private static int LOGO_Y_MARGIN;
	private static int LAYOUT_HEADER_HEIGHT;
	private LogoDrawer logoDrawer;
	private GameOptions gameOptions;
	private boolean isNarratorUsable;
	private Runnable onClose;
	private ThreePartsLayoutWidget layout;
	private CyclingButtonWidget<?> narratorToggleButton;
	private boolean narratorPrompted;
	private float narratorPromptTimer;
	private float fadeTime;
	private boolean fading;
	private float closeTime;
	public AccessibilityOnboardingScreen(GameOptions gameOptions, Runnable onClose) { throw new UnsupportedOperationException(); }
	public void init() { throw new UnsupportedOperationException(); }
	protected void refreshWidgetPositions() { throw new UnsupportedOperationException(); }
	protected void setInitialFocus() { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
	protected boolean allowRotatingPanorama() { throw new UnsupportedOperationException(); }
	private void setScreen(Screen screen) { throw new UnsupportedOperationException(); }
	private void saveAndRun(boolean dontShowAgain, Runnable callback) { throw new UnsupportedOperationException(); }
	private void tickNarratorPrompt() { throw new UnsupportedOperationException(); }
	public AccessibilityOnboardingScreen() {}
}
