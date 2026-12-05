package net.minecraft.client.option;

import com.google.common.base.MoreObjects;
import com.google.common.base.Splitter;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import com.google.common.io.Files;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.reflect.TypeToken;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.datafixers.util.Pair;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.Codec;
import com.mojang.serialization.JsonOps;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.SharedConstants;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.hud.ChatHud;
import net.minecraft.client.gui.screen.option.GameOptionsScreen;
import net.minecraft.client.gui.tooltip.Tooltip;
import net.minecraft.client.input.SystemKeycodes;
import net.minecraft.client.render.ChunkBuilderMode;
import net.minecraft.client.render.WorldRenderer;
import net.minecraft.client.resource.VideoWarningManager;
import net.minecraft.client.sound.*;
import net.minecraft.client.tutorial.TutorialStep;
import net.minecraft.client.util.InputUtil;
import net.minecraft.client.util.Window;
import net.minecraft.datafixer.DataFixTypes;
import net.minecraft.entity.player.PlayerModelPart;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtElement;
import net.minecraft.nbt.NbtString;
import net.minecraft.network.message.ChatVisibility;
import net.minecraft.network.packet.c2s.common.SyncedClientOptions;
import net.minecraft.particle.ParticlesMode;
import net.minecraft.resource.ResourcePackManager;
import net.minecraft.resource.ResourcePackProfile;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.Arm;
import net.minecraft.util.JsonHelper;
import net.minecraft.util.LenientJsonParser;
import net.minecraft.util.Util;
import net.minecraft.util.math.ColorHelper;
import net.minecraft.util.math.MathHelper;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class GameOptions {
	static Logger LOGGER;
	static Gson GSON;
	private static TypeToken<List<String>> STRING_LIST_TYPE;
	public static int CHUNK_SECTION_SIZE;
	public static int RENDER_DISTANCE_NEAR;
	public static int RENDER_DISTANCE_NORMAL;
	public static int RENDER_DISTANCE_FAR;
	private static int KEY_SPACE;
	private static Splitter COLON_SPLITTER;
	public static String EMPTY_STRING;
	private static Text DARK_MOJANG_STUDIOS_BACKGROUND_COLOR_TOOLTIP;
	private SimpleOption<Boolean> monochromeLogo;
	private static Text HIDE_LIGHTNING_FLASHES_TOOLTIP;
	private SimpleOption<Boolean> hideLightningFlashes;
	private static Text HIDE_SPLASH_TEXTS_TOOLTIP;
	private SimpleOption<Boolean> hideSplashTexts;
	private SimpleOption<Double> mouseSensitivity;
	private SimpleOption<Integer> viewDistance;
	private SimpleOption<Integer> simulationDistance;
	private int serverViewDistance;
	private SimpleOption<Double> entityDistanceScaling;
	public static int MAX_FPS_LIMIT;
	private SimpleOption<Integer> maxFps;
	private boolean applyingGraphicsMode;
	private SimpleOption<GraphicsMode> preset;
	private static Text INACTIVITY_FPS_LIMIT_MINIMIZED_TOOLTIP;
	private static Text INACTIVITY_FPS_LIMIT_AFK_TOOLTIP;
	private SimpleOption<InactivityFpsLimit> inactivityFpsLimit;
	private SimpleOption<CloudRenderMode> cloudRenderMode;
	private SimpleOption<Integer> cloudRenderDistance;
	private static Text WEATHER_RADIUS_TOOLTIP;
	private SimpleOption<Integer> weatherRadius;
	private static Text CUTOUT_LEAVES_TOOLTIP;
	private SimpleOption<Boolean> cutoutLeaves;
	private static Text VIGNETTE_TOOLTIP;
	private SimpleOption<Boolean> vignette;
	private static Text IMPROVED_TRANSPARENCY_TOOLTIP;
	private SimpleOption<Boolean> improvedTransparency;
	private SimpleOption<Boolean> ao;
	private static Text CHUNK_FADE_TOOLTIP;
	private SimpleOption<Double> chunkFade;
	private static Text NONE_CHUNK_BUILDER_MODE_TOOLTIP;
	private static Text BY_PLAYER_CHUNK_BUILDER_MODE_TOOLTIP;
	private static Text NEARBY_CHUNK_BUILDER_MODE_TOOLTIP;
	private SimpleOption<ChunkBuilderMode> chunkBuilderMode;
	public List<String> resourcePacks;
	public List<String> incompatibleResourcePacks;
	private SimpleOption<ChatVisibility> chatVisibility;
	private SimpleOption<Double> chatOpacity;
	private SimpleOption<Double> chatLineSpacing;
	private static Text MENU_BACKGROUND_BLURRINESS_TOOLTIP;
	private static int DEFAULT_MENU_BACKGROUND_BLURRINESS;
	private SimpleOption<Integer> menuBackgroundBlurriness;
	private SimpleOption<Double> textBackgroundOpacity;
	private SimpleOption<Double> panoramaSpeed;
	private static Text HIGH_CONTRAST_TOOLTIP;
	private SimpleOption<Boolean> highContrast;
	private static Text HIGH_CONTRAST_BLOCK_OUTLINE_TOOLTIP;
	private SimpleOption<Boolean> highContrastBlockOutline;
	private SimpleOption<Boolean> narratorHotkey;
	public String fullscreenResolution;
	public boolean hideServerAddress;
	public boolean advancedItemTooltips;
	public boolean pauseOnLostFocus;
	private Set<PlayerModelPart> enabledPlayerModelParts;
	private SimpleOption<Arm> mainArm;
	public int overrideWidth;
	public int overrideHeight;
	private SimpleOption<Double> chatScale;
	private SimpleOption<Double> chatWidth;
	private SimpleOption<Double> chatHeightUnfocused;
	private SimpleOption<Double> chatHeightFocused;
	private SimpleOption<Double> chatDelay;
	private static Text NOTIFICATION_DISPLAY_TIME_TOOLTIP;
	private SimpleOption<Double> notificationDisplayTime;
	private SimpleOption<Integer> mipmapLevels;
	private static Text MAX_ANISOTROPY_TOOLTIP;
	private SimpleOption<Integer> maxAnisotropy;
	private static Text TEXTURE_FILTERING_NONE_TOOLTIP;
	private static Text TEXTURE_FILTERING_RGSS_TOOLTIP;
	private static Text TEXTURE_FILTERING_ANISOTROPIC_TOOLTIP;
	private SimpleOption<TextureFilteringMode> textureFiltering;
	private boolean useNativeTransport;
	private SimpleOption<AttackIndicator> attackIndicator;
	public TutorialStep tutorialStep;
	public boolean joinedFirstServer;
	private SimpleOption<Integer> biomeBlendRadius;
	private SimpleOption<Double> mouseWheelSensitivity;
	private SimpleOption<Boolean> rawMouseInput;
	private static Text ALLOW_CURSOR_CHANGES_TOOLTIP;
	private SimpleOption<Boolean> allowCursorChanges;
	public int glDebugVerbosity;
	private SimpleOption<Boolean> autoJump;
	private static Text ROTATE_WITH_MINECART_TOOLTIP;
	private SimpleOption<Boolean> rotateWithMinecart;
	private SimpleOption<Boolean> operatorItemsTab;
	private SimpleOption<Boolean> autoSuggestions;
	private SimpleOption<Boolean> chatColors;
	private SimpleOption<Boolean> chatLinks;
	private SimpleOption<Boolean> chatLinksPrompt;
	private SimpleOption<Boolean> enableVsync;
	private SimpleOption<Boolean> entityShadows;
	private SimpleOption<Boolean> forceUnicodeFont;
	private SimpleOption<Boolean> japaneseGlyphVariants;
	private SimpleOption<Boolean> invertMouseX;
	private SimpleOption<Boolean> invertMouseY;
	private SimpleOption<Boolean> discreteMouseScroll;
	private static Text REALMS_NOTIFICATIONS_TOOLTIP;
	private SimpleOption<Boolean> realmsNotifications;
	private static Text ALLOW_SERVER_LISTING_TOOLTIP;
	private SimpleOption<Boolean> allowServerListing;
	private SimpleOption<Boolean> reducedDebugInfo;
	private Map<SoundCategory, SimpleOption<Double>> soundVolumeLevels;
	private static Text SHOW_SUBTITLES_TOOLTIP;
	private SimpleOption<Boolean> showSubtitles;
	private static Text DIRECTIONAL_AUDIO_ON_TOOLTIP;
	private static Text DIRECTIONAL_AUDIO_OFF_TOOLTIP;
	private SimpleOption<Boolean> directionalAudio;
	private SimpleOption<Boolean> backgroundForChatOnly;
	private SimpleOption<Boolean> touchscreen;
	private SimpleOption<Boolean> fullscreen;
	private SimpleOption<Boolean> bobView;
	private static Text TOGGLE_KEY_TEXT;
	private static Text HOLD_KEY_TEXT;
	private SimpleOption<Boolean> sneakToggled;
	private SimpleOption<Boolean> sprintToggled;
	private SimpleOption<Boolean> attackToggled;
	private SimpleOption<Boolean> useToggled;
	private static Text SPRINT_WINDOW_TOOLTIP;
	private SimpleOption<Integer> sprintWindow;
	public boolean skipMultiplayerWarning;
	private static Text HIDE_MATCHED_NAMES_TOOLTIP;
	private SimpleOption<Boolean> hideMatchedNames;
	private SimpleOption<Boolean> showAutosaveIndicator;
	private static Text ONLY_SHOW_SECURE_CHAT_TOOLTIP;
	private SimpleOption<Boolean> onlyShowSecureChat;
	private static Text CHAT_DRAFTS_TOOLTIP;
	private SimpleOption<Boolean> chatDrafts;
	public KeyBinding forwardKey;
	public KeyBinding leftKey;
	public KeyBinding backKey;
	public KeyBinding rightKey;
	public KeyBinding jumpKey;
	public KeyBinding sneakKey;
	public KeyBinding sprintKey;
	public KeyBinding inventoryKey;
	public KeyBinding swapHandsKey;
	public KeyBinding dropKey;
	public KeyBinding useKey;
	public KeyBinding attackKey;
	public KeyBinding pickItemKey;
	public KeyBinding chatKey;
	public KeyBinding playerListKey;
	public KeyBinding commandKey;
	public KeyBinding socialInteractionsKey;
	public KeyBinding screenshotKey;
	public KeyBinding togglePerspectiveKey;
	public KeyBinding smoothCameraKey;
	public KeyBinding fullscreenKey;
	public KeyBinding advancementsKey;
	public KeyBinding quickActionsKey;
	public KeyBinding toggleGuiKey;
	public KeyBinding toggleSpectatorShaderEffectsKey;
	public KeyBinding[] hotbarKeys;
	public KeyBinding saveToolbarActivatorKey;
	public KeyBinding loadToolbarActivatorKey;
	public KeyBinding spectatorOutlinesKey;
	public KeyBinding spectatorHotbarKey;
	public KeyBinding debugOverlayKey;
	public KeyBinding debugModifierKey;
	public KeyBinding debugCrashKey;
	public KeyBinding debugReloadChunkKey;
	public KeyBinding debugShowHitboxesKey;
	public KeyBinding debugClearChatKey;
	public KeyBinding debugShowChunkBordersKey;
	public KeyBinding debugShowAdvancedTooltipsKey;
	public KeyBinding debugCopyRecreateCommandKey;
	public KeyBinding debugSpectateKey;
	public KeyBinding debugSwitchGameModeKey;
	public KeyBinding debugOptionsKey;
	public KeyBinding debugFocusPauseKey;
	public KeyBinding debugDumpDynamicTexturesKey;
	public KeyBinding debugReloadResourcePacksKey;
	public KeyBinding debugProfilingKey;
	public KeyBinding debugCopyLocationKey;
	public KeyBinding debugDumpVersionKey;
	public KeyBinding debugProfilingChartKey;
	public KeyBinding debugFpsChartsKey;
	public KeyBinding debugNetworkChartsKey;
	public KeyBinding[] debugKeys;
	public KeyBinding[] allKeys;
	protected MinecraftClient client;
	private File optionsFile;
	public boolean hudHidden;
	private Perspective perspective;
	public String lastServer;
	public boolean smoothCameraEnabled;
	private SimpleOption<Integer> fov;
	private static Text TELEMETRY_TOOLTIP;
	private SimpleOption<Boolean> telemetryOptInExtra;
	private static Text SCREEN_EFFECT_SCALE_TOOLTIP;
	private SimpleOption<Double> distortionEffectScale;
	private static Text FOV_EFFECT_SCALE_TOOLTIP;
	private SimpleOption<Double> fovEffectScale;
	private static Text DARKNESS_EFFECT_SCALE_TOOLTIP;
	private SimpleOption<Double> darknessEffectScale;
	private static Text GLINT_SPEED_TOOLTIP;
	private SimpleOption<Double> glintSpeed;
	private static Text GLINT_STRENGTH_TOOLTIP;
	private SimpleOption<Double> glintStrength;
	private static Text DAMAGE_TILT_STRENGTH_TOOLTIP;
	private SimpleOption<Double> damageTiltStrength;
	private SimpleOption<Double> gamma;
	public static int GUI_SCALE_AUTO;
	private static int MAX_SERIALIZABLE_GUI_SCALE;
	private SimpleOption<Integer> guiScale;
	private SimpleOption<ParticlesMode> particles;
	private SimpleOption<NarratorMode> narrator;
	public String language;
	private SimpleOption<String> soundDevice;
	public boolean onboardAccessibility;
	private static Text MUSIC_FREQUENCY_TOOLTIP;
	private SimpleOption<MusicTracker.MusicFrequency> musicFrequency;
	private SimpleOption<MusicToastMode> musicToast;
	public boolean syncChunkWrites;
	public boolean startedCleanly;
	private static void refreshWorldRenderer(Consumer<WorldRenderer> refresher) { throw new UnsupportedOperationException(); }
	public SimpleOption<Boolean> getMonochromeLogo() { throw new UnsupportedOperationException(); }
	public SimpleOption<Boolean> getHideLightningFlashes() { throw new UnsupportedOperationException(); }
	public SimpleOption<Boolean> getHideSplashTexts() { throw new UnsupportedOperationException(); }
	public SimpleOption<Double> getMouseSensitivity() { throw new UnsupportedOperationException(); }
	public SimpleOption<Integer> getViewDistance() { throw new UnsupportedOperationException(); }
	public SimpleOption<Integer> getSimulationDistance() { throw new UnsupportedOperationException(); }
	public SimpleOption<Double> getEntityDistanceScaling() { throw new UnsupportedOperationException(); }
	public SimpleOption<Integer> getMaxFps() { throw new UnsupportedOperationException(); }
	public void applyGraphicsMode(GraphicsMode mode) { throw new UnsupportedOperationException(); }
	public SimpleOption<GraphicsMode> getPreset() { throw new UnsupportedOperationException(); }
	public SimpleOption<InactivityFpsLimit> getInactivityFpsLimit() { throw new UnsupportedOperationException(); }
	public SimpleOption<CloudRenderMode> getCloudRenderMode() { throw new UnsupportedOperationException(); }
	public SimpleOption<Integer> getCloudRenderDistance() { throw new UnsupportedOperationException(); }
	public SimpleOption<Integer> getWeatherRadius() { throw new UnsupportedOperationException(); }
	public SimpleOption<Boolean> getCutoutLeaves() { throw new UnsupportedOperationException(); }
	public SimpleOption<Boolean> getVignette() { throw new UnsupportedOperationException(); }
	public SimpleOption<Boolean> getImprovedTransparency() { throw new UnsupportedOperationException(); }
	public SimpleOption<Boolean> getAo() { throw new UnsupportedOperationException(); }
	public SimpleOption<Double> getChunkFade() { throw new UnsupportedOperationException(); }
	public SimpleOption<ChunkBuilderMode> getChunkBuilderMode() { throw new UnsupportedOperationException(); }
	public void refreshResourcePacks(ResourcePackManager resourcePackManager) { throw new UnsupportedOperationException(); }
	public SimpleOption<ChatVisibility> getChatVisibility() { throw new UnsupportedOperationException(); }
	public SimpleOption<Double> getChatOpacity() { throw new UnsupportedOperationException(); }
	public SimpleOption<Double> getChatLineSpacing() { throw new UnsupportedOperationException(); }
	public SimpleOption<Integer> getMenuBackgroundBlurriness() { throw new UnsupportedOperationException(); }
	public int getMenuBackgroundBlurrinessValue() { throw new UnsupportedOperationException(); }
	public SimpleOption<Double> getTextBackgroundOpacity() { throw new UnsupportedOperationException(); }
	public SimpleOption<Double> getPanoramaSpeed() { throw new UnsupportedOperationException(); }
	public SimpleOption<Boolean> getHighContrast() { throw new UnsupportedOperationException(); }
	public SimpleOption<Boolean> getHighContrastBlockOutline() { throw new UnsupportedOperationException(); }
	public SimpleOption<Boolean> getNarratorHotkey() { throw new UnsupportedOperationException(); }
	public SimpleOption<Arm> getMainArm() { throw new UnsupportedOperationException(); }
	public SimpleOption<Double> getChatScale() { throw new UnsupportedOperationException(); }
	public SimpleOption<Double> getChatWidth() { throw new UnsupportedOperationException(); }
	public SimpleOption<Double> getChatHeightUnfocused() { throw new UnsupportedOperationException(); }
	public SimpleOption<Double> getChatHeightFocused() { throw new UnsupportedOperationException(); }
	public SimpleOption<Double> getChatDelay() { throw new UnsupportedOperationException(); }
	public SimpleOption<Double> getNotificationDisplayTime() { throw new UnsupportedOperationException(); }
	public SimpleOption<Integer> getMipmapLevels() { throw new UnsupportedOperationException(); }
	public SimpleOption<Integer> getMaxAnisotropy() { throw new UnsupportedOperationException(); }
	public int getEffectiveAnisotropy() { throw new UnsupportedOperationException(); }
	public SimpleOption<TextureFilteringMode> getTextureFiltering() { throw new UnsupportedOperationException(); }
	public SimpleOption<AttackIndicator> getAttackIndicator() { throw new UnsupportedOperationException(); }
	public SimpleOption<Integer> getBiomeBlendRadius() { throw new UnsupportedOperationException(); }
	private static double toMouseWheelSensitivityValue(int value) { throw new UnsupportedOperationException(); }
	private static int toMouseWheelSensitivitySliderProgressValue(double value) { throw new UnsupportedOperationException(); }
	public SimpleOption<Double> getMouseWheelSensitivity() { throw new UnsupportedOperationException(); }
	public SimpleOption<Boolean> getRawMouseInput() { throw new UnsupportedOperationException(); }
	public SimpleOption<Boolean> getAllowCursorChanges() { throw new UnsupportedOperationException(); }
	public SimpleOption<Boolean> getAutoJump() { throw new UnsupportedOperationException(); }
	public SimpleOption<Boolean> getRotateWithMinecart() { throw new UnsupportedOperationException(); }
	public SimpleOption<Boolean> getOperatorItemsTab() { throw new UnsupportedOperationException(); }
	public SimpleOption<Boolean> getAutoSuggestions() { throw new UnsupportedOperationException(); }
	public SimpleOption<Boolean> getChatColors() { throw new UnsupportedOperationException(); }
	public SimpleOption<Boolean> getChatLinks() { throw new UnsupportedOperationException(); }
	public SimpleOption<Boolean> getChatLinksPrompt() { throw new UnsupportedOperationException(); }
	public SimpleOption<Boolean> getEnableVsync() { throw new UnsupportedOperationException(); }
	public SimpleOption<Boolean> getEntityShadows() { throw new UnsupportedOperationException(); }
	private static void onFontOptionsChanged() { throw new UnsupportedOperationException(); }
	public SimpleOption<Boolean> getForceUnicodeFont() { throw new UnsupportedOperationException(); }
	private static boolean shouldUseJapaneseGlyphsByDefault() { throw new UnsupportedOperationException(); }
	public SimpleOption<Boolean> getJapaneseGlyphVariants() { throw new UnsupportedOperationException(); }
	public SimpleOption<Boolean> getInvertMouseX() { throw new UnsupportedOperationException(); }
	public SimpleOption<Boolean> getInvertMouseY() { throw new UnsupportedOperationException(); }
	public SimpleOption<Boolean> getDiscreteMouseScroll() { throw new UnsupportedOperationException(); }
	public SimpleOption<Boolean> getRealmsNotifications() { throw new UnsupportedOperationException(); }
	public SimpleOption<Boolean> getAllowServerListing() { throw new UnsupportedOperationException(); }
	public SimpleOption<Boolean> getReducedDebugInfo() { throw new UnsupportedOperationException(); }
	public final float getSoundVolume(SoundCategory category) { throw new UnsupportedOperationException(); }
	public final float getCategorySoundVolume(SoundCategory category) { throw new UnsupportedOperationException(); }
	public final SimpleOption<Double> getSoundVolumeOption(SoundCategory category) { throw new UnsupportedOperationException(); }
	private SimpleOption<Double> createSoundVolumeOption(String key, SoundCategory category) { throw new UnsupportedOperationException(); }
	public SimpleOption<Boolean> getShowSubtitles() { throw new UnsupportedOperationException(); }
	public SimpleOption<Boolean> getDirectionalAudio() { throw new UnsupportedOperationException(); }
	public SimpleOption<Boolean> getBackgroundForChatOnly() { throw new UnsupportedOperationException(); }
	public SimpleOption<Boolean> getTouchscreen() { throw new UnsupportedOperationException(); }
	public SimpleOption<Boolean> getFullscreen() { throw new UnsupportedOperationException(); }
	public SimpleOption<Boolean> getBobView() { throw new UnsupportedOperationException(); }
	public SimpleOption<Boolean> getSneakToggled() { throw new UnsupportedOperationException(); }
	public SimpleOption<Boolean> getSprintToggled() { throw new UnsupportedOperationException(); }
	public SimpleOption<Boolean> getAttackToggled() { throw new UnsupportedOperationException(); }
	public SimpleOption<Boolean> getUseToggled() { throw new UnsupportedOperationException(); }
	public SimpleOption<Integer> getSprintWindow() { throw new UnsupportedOperationException(); }
	public SimpleOption<Boolean> getHideMatchedNames() { throw new UnsupportedOperationException(); }
	public SimpleOption<Boolean> getShowAutosaveIndicator() { throw new UnsupportedOperationException(); }
	public SimpleOption<Boolean> getOnlyShowSecureChat() { throw new UnsupportedOperationException(); }
	public SimpleOption<Boolean> getChatDrafts() { throw new UnsupportedOperationException(); }
	private void onChangeGraphicsOption() { throw new UnsupportedOperationException(); }
	public SimpleOption<Integer> getFov() { throw new UnsupportedOperationException(); }
	public SimpleOption<Boolean> getTelemetryOptInExtra() { throw new UnsupportedOperationException(); }
	public SimpleOption<Double> getDistortionEffectScale() { throw new UnsupportedOperationException(); }
	public SimpleOption<Double> getFovEffectScale() { throw new UnsupportedOperationException(); }
	public SimpleOption<Double> getDarknessEffectScale() { throw new UnsupportedOperationException(); }
	public SimpleOption<Double> getGlintSpeed() { throw new UnsupportedOperationException(); }
	public SimpleOption<Double> getGlintStrength() { throw new UnsupportedOperationException(); }
	public SimpleOption<Double> getDamageTiltStrength() { throw new UnsupportedOperationException(); }
	public SimpleOption<Double> getGamma() { throw new UnsupportedOperationException(); }
	public SimpleOption<Integer> getGuiScale() { throw new UnsupportedOperationException(); }
	public SimpleOption<ParticlesMode> getParticles() { throw new UnsupportedOperationException(); }
	public SimpleOption<NarratorMode> getNarrator() { throw new UnsupportedOperationException(); }
	public SimpleOption<String> getSoundDevice() { throw new UnsupportedOperationException(); }
	public void setAccessibilityOnboarded() { throw new UnsupportedOperationException(); }
	public SimpleOption<MusicTracker.MusicFrequency> getMusicFrequency() { throw new UnsupportedOperationException(); }
	public SimpleOption<MusicToastMode> getMusicToast() { throw new UnsupportedOperationException(); }
	public GameOptions(MinecraftClient client, File optionsFile) { throw new UnsupportedOperationException(); }
	public float getTextBackgroundOpacity(float fallback) { throw new UnsupportedOperationException(); }
	public int getTextBackgroundColor(float fallbackOpacity) { throw new UnsupportedOperationException(); }
	public int getTextBackgroundColor(int fallbackColor) { throw new UnsupportedOperationException(); }
	private void acceptProfiledOptions(GameOptions.OptionVisitor visitor) { throw new UnsupportedOperationException(); }
	private void accept(GameOptions.Visitor visitor) { throw new UnsupportedOperationException(); }
	public void load() { throw new UnsupportedOperationException(); }
	static boolean isTrue(String value) { throw new UnsupportedOperationException(); }
	static boolean isFalse(String value) { throw new UnsupportedOperationException(); }
	private NbtCompound update(NbtCompound nbt) { throw new UnsupportedOperationException(); }
	public void write() { throw new UnsupportedOperationException(); }
	private String getFullscreenResolution() { throw new UnsupportedOperationException(); }
	public SyncedClientOptions getSyncedOptions() { throw new UnsupportedOperationException(); }
	public void sendClientSettings() { throw new UnsupportedOperationException(); }
	public void setPlayerModelPart(PlayerModelPart part, boolean enabled) { throw new UnsupportedOperationException(); }
	public boolean isPlayerModelPartEnabled(PlayerModelPart part) { throw new UnsupportedOperationException(); }
	public CloudRenderMode getCloudRenderModeValue() { throw new UnsupportedOperationException(); }
	public boolean shouldUseNativeTransport() { throw new UnsupportedOperationException(); }
	public void addResourcePackProfilesToManager(ResourcePackManager manager) { throw new UnsupportedOperationException(); }
	public Perspective getPerspective() { throw new UnsupportedOperationException(); }
	public void setPerspective(Perspective perspective) { throw new UnsupportedOperationException(); }
	private static List<String> parseList(String content) { throw new UnsupportedOperationException(); }
	public File getOptionsFile() { throw new UnsupportedOperationException(); }
	public String collectProfiledOptions() { throw new UnsupportedOperationException(); }
	public void setServerViewDistance(int serverViewDistance) { throw new UnsupportedOperationException(); }
	public int getClampedViewDistance() { throw new UnsupportedOperationException(); }
	private static Text getPixelValueText(Text prefix, int value) { throw new UnsupportedOperationException(); }
	private static Text getPercentValueText(Text prefix, double value) { throw new UnsupportedOperationException(); }
	public static Text getGenericValueText(Text prefix, Text value) { throw new UnsupportedOperationException(); }
	public static Text getGenericValueText(Text prefix, int value) { throw new UnsupportedOperationException(); }
	public static Text getGenericValueOrOffText(Text prefix, int value) { throw new UnsupportedOperationException(); }
	private static Text getPercentValueOrOffText(Text prefix, double value) { throw new UnsupportedOperationException(); }
	interface OptionVisitor {
		<T>void accept(String key, SimpleOption<T> option);
	}
	interface Visitor extends GameOptions.OptionVisitor {
		int visitInt(String key, int current);
		boolean visitBoolean(String key, boolean current);
		String visitString(String key, String current);
		float visitFloat(String key, float current);
		<T>T visitObject(String key, T current, Function<String, T> decoder, Function<T, String> encoder);
	}
	public GameOptions() {}
}
