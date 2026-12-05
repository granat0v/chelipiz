package net.minecraft.client.gui.hud;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Ordering;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.bar.Bar;
import net.minecraft.client.gui.hud.bar.ExperienceBar;
import net.minecraft.client.gui.hud.bar.JumpBar;
import net.minecraft.client.gui.hud.bar.LocatorBar;
import net.minecraft.client.gui.hud.debug.DebugHudEntries;
import net.minecraft.client.gui.screen.world.LevelLoadingScreen;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.option.AttackIndicator;
import net.minecraft.client.option.GameOptions;
import net.minecraft.client.render.LightmapTextureManager;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.client.texture.MissingSprite;
import net.minecraft.client.texture.Sprite;
import net.minecraft.client.util.Window;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.AttackRangeComponent;
import net.minecraft.component.type.EquippableComponent;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.JumpingMount;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.HungerManager;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.scoreboard.*;
import net.minecraft.scoreboard.number.NumberFormat;
import net.minecraft.scoreboard.number.StyledNumberFormat;
import net.minecraft.screen.NamedScreenHandlerFactory;
import net.minecraft.server.MinecraftServer;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.*;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ColorHelper;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.random.Random;
import net.minecraft.util.profiler.Profilers;
import net.minecraft.world.GameMode;
import net.minecraft.world.World;
import net.minecraft.world.border.WorldBorder;
import org.apache.commons.lang3.tuple.Pair;
import org.jspecify.annotations.Nullable;
import java.util.Collection;
import java.util.Comparator;
import java.util.Map;
import java.util.function.Supplier;

public class InGameHud {
	private static Identifier CROSSHAIR_TEXTURE;
	private static Identifier CROSSHAIR_ATTACK_INDICATOR_FULL_TEXTURE;
	private static Identifier CROSSHAIR_ATTACK_INDICATOR_BACKGROUND_TEXTURE;
	private static Identifier CROSSHAIR_ATTACK_INDICATOR_PROGRESS_TEXTURE;
	private static Identifier EFFECT_BACKGROUND_AMBIENT_TEXTURE;
	private static Identifier EFFECT_BACKGROUND_TEXTURE;
	private static Identifier HOTBAR_TEXTURE;
	private static Identifier HOTBAR_SELECTION_TEXTURE;
	private static Identifier HOTBAR_OFFHAND_LEFT_TEXTURE;
	private static Identifier HOTBAR_OFFHAND_RIGHT_TEXTURE;
	private static Identifier HOTBAR_ATTACK_INDICATOR_BACKGROUND_TEXTURE;
	private static Identifier HOTBAR_ATTACK_INDICATOR_PROGRESS_TEXTURE;
	private static Identifier ARMOR_EMPTY_TEXTURE;
	private static Identifier ARMOR_HALF_TEXTURE;
	private static Identifier ARMOR_FULL_TEXTURE;
	private static Identifier FOOD_EMPTY_HUNGER_TEXTURE;
	private static Identifier FOOD_HALF_HUNGER_TEXTURE;
	private static Identifier FOOD_FULL_HUNGER_TEXTURE;
	private static Identifier FOOD_EMPTY_TEXTURE;
	private static Identifier FOOD_HALF_TEXTURE;
	private static Identifier FOOD_FULL_TEXTURE;
	private static Identifier AIR_TEXTURE;
	private static Identifier AIR_BURSTING_TEXTURE;
	private static Identifier AIR_EMPTY_TEXTURE;
	private static Identifier VEHICLE_CONTAINER_HEART_TEXTURE;
	private static Identifier VEHICLE_FULL_HEART_TEXTURE;
	private static Identifier VEHICLE_HALF_HEART_TEXTURE;
	private static Identifier VIGNETTE_TEXTURE;
	public static Identifier NAUSEA_TEXTURE;
	private static Identifier SPYGLASS_SCOPE;
	private static Identifier POWDER_SNOW_OUTLINE;
	private static Comparator<ScoreboardEntry> SCOREBOARD_ENTRY_COMPARATOR;
	private static Text DEMO_EXPIRED_MESSAGE;
	private static Text SAVING_LEVEL_TEXT;
	private static float ATTACK_COOLDOWN_THRESHOLD;
	private static int SLEEP_FADE_TICKS;
	private static int DEFAULT_TITLE_FADE_IN_TICKS;
	private static int DEFAULT_TITLE_FADE_OUT_TICKS;
	private static String SCOREBOARD_JOINER;
	private static float AUTOSAVE_LERP_FACTOR;
	private static int HEART_TEXTURE_SIZE;
	private static int HEART_SPACING;
	private static int AIR_BUBBLE_COUNT;
	private static int AIR_BUBBLE_TEXTURE_SIZE;
	private static int AIR_BUBBLE_SPACING;
	private static int AIR_BUBBLE_BURST_RANDOM_OFFSET;
	private static int SUBMERGED_IN_WATER_AIR_BUBBLE_DELAY;
	private static float BUBBLE_SOUND_BASE_VOLUME;
	private static float BUBBLE_SOUND_VOLUME_STEP;
	private static float BUBBLE_SOUND_BASE_PITCH;
	private static float BUBBLE_SOUND_PITCH_STEP;
	private static int BUBBLE_SOUND_VOLUME_THRESHOLD;
	private static int BUBBLE_SOUND_PITCH_THRESHOLD;
	private static float NAUSEA_OVERLAY_ALPHA;
	private static int SCOREBOARD_PADDING_RIGHT;
	private static int SCOREBOARD_PADDING_TOP;
	private Random random;
	private MinecraftClient client;
	private ChatHud chatHud;
	private int ticks;
	private Text overlayMessage;
	private int overlayRemaining;
	private boolean overlayTinted;
	private boolean canShowChatDisabledScreen;
	public float vignetteDarkness;
	private int heldItemTooltipFade;
	private ItemStack currentStack;
	private DebugHud debugHud;
	private SubtitlesHud subtitlesHud;
	private SpectatorHud spectatorHud;
	private PlayerListHud playerListHud;
	private BossBarHud bossBarHud;
	private int titleRemainTicks;
	private Text title;
	private Text subtitle;
	private int titleFadeInTicks;
	private int titleStayTicks;
	private int titleFadeOutTicks;
	private int lastHealthValue;
	private int renderHealthValue;
	private long lastHealthCheckTime;
	private long heartJumpEndTick;
	private int lastBurstBubble;
	private Runnable deferredSubtitleRenderer;
	private float autosaveIndicatorAlpha;
	private float lastAutosaveIndicatorAlpha;
	private Pair<InGameHud.BarType, Bar> currentBar;
	private Map<InGameHud.BarType, Supplier<Bar>> bars;
	private float spyglassScale;
	public InGameHud(MinecraftClient client) { throw new UnsupportedOperationException(); }
	public void setDefaultTitleFade() { throw new UnsupportedOperationException(); }
	public void render(DrawContext context, RenderTickCounter tickCounter) { throw new UnsupportedOperationException(); }
	private void renderBossBarHud(DrawContext context, RenderTickCounter tickCounter) { throw new UnsupportedOperationException(); }
	public void renderDebugHud(DrawContext context) { throw new UnsupportedOperationException(); }
	private void renderSubtitlesHud(DrawContext context, boolean defer) { throw new UnsupportedOperationException(); }
	public void renderDeferredSubtitles() { throw new UnsupportedOperationException(); }
	private void renderMiscOverlays(DrawContext context, RenderTickCounter tickCounter) { throw new UnsupportedOperationException(); }
	private void renderSleepOverlay(DrawContext context, RenderTickCounter tickCounter) { throw new UnsupportedOperationException(); }
	private void renderOverlayMessage(DrawContext context, RenderTickCounter tickCounter) { throw new UnsupportedOperationException(); }
	private void renderTitleAndSubtitle(DrawContext context, RenderTickCounter tickCounter) { throw new UnsupportedOperationException(); }
	private void renderChat(DrawContext context, RenderTickCounter tickCounter) { throw new UnsupportedOperationException(); }
	private void renderScoreboardSidebar(DrawContext context, RenderTickCounter tickCounter) { throw new UnsupportedOperationException(); }
	private void renderPlayerList(DrawContext context, RenderTickCounter tickCounter) { throw new UnsupportedOperationException(); }
	private void renderCrosshair(DrawContext context, RenderTickCounter tickCounter) { throw new UnsupportedOperationException(); }
	private boolean shouldRenderSpectatorCrosshair(HitResult hitResult) { throw new UnsupportedOperationException(); }
	private void renderStatusEffectOverlay(DrawContext context, RenderTickCounter tickCounter) { throw new UnsupportedOperationException(); }
	public static Identifier getEffectTexture(RegistryEntry<StatusEffect> effect) { throw new UnsupportedOperationException(); }
	private void renderMainHud(DrawContext context, RenderTickCounter tickCounter) { throw new UnsupportedOperationException(); }
	private void renderHotbar(DrawContext context, RenderTickCounter tickCounter) { throw new UnsupportedOperationException(); }
	private void renderHeldItemTooltip(DrawContext context) { throw new UnsupportedOperationException(); }
	private void renderDemoTimer(DrawContext context, RenderTickCounter tickCounter) { throw new UnsupportedOperationException(); }
	private void renderScoreboardSidebar(DrawContext context, ScoreboardObjective objective) { throw new UnsupportedOperationException(); }
	private PlayerEntity getCameraPlayer() { throw new UnsupportedOperationException(); }
	private LivingEntity getRiddenEntity() { throw new UnsupportedOperationException(); }
	private int getHeartCount(LivingEntity entity) { throw new UnsupportedOperationException(); }
	private int getHeartRows(int heartCount) { throw new UnsupportedOperationException(); }
	private void renderStatusBars(DrawContext context) { throw new UnsupportedOperationException(); }
	private static void renderArmor(DrawContext context, PlayerEntity player, int y, int i, int healthBarLines, int x) { throw new UnsupportedOperationException(); }
	private void renderHealthBar(DrawContext context, PlayerEntity player, int x, int y, int lines, int regeneratingHeartIndex, float maxHealth, int lastHealth, int health, int absorption, boolean blinking) { throw new UnsupportedOperationException(); }
	private void drawHeart(DrawContext context, InGameHud.HeartType type, int x, int y, boolean hardcore, boolean blinking, boolean half) { throw new UnsupportedOperationException(); }
	private void renderAirBubbles(DrawContext context, PlayerEntity player, int heartCount, int top, int left) { throw new UnsupportedOperationException(); }
	private int getAirBubbleY(int heartCount, int top) { throw new UnsupportedOperationException(); }
	private static int getAirBubbles(int air, int maxAir, int delay) { throw new UnsupportedOperationException(); }
	private static int getAirBubbleDelay(int air, boolean submergedInWater) { throw new UnsupportedOperationException(); }
	private void playBurstSound(int bubble, PlayerEntity player, int burstBubbles) { throw new UnsupportedOperationException(); }
	private void renderFood(DrawContext context, PlayerEntity player, int top, int right) { throw new UnsupportedOperationException(); }
	private void renderMountHealth(DrawContext context) { throw new UnsupportedOperationException(); }
	private void renderOverlay(DrawContext context, Identifier texture, float opacity) { throw new UnsupportedOperationException(); }
	private void renderSpyglassOverlay(DrawContext context, float scale) { throw new UnsupportedOperationException(); }
	private void updateVignetteDarkness(Entity entity) { throw new UnsupportedOperationException(); }
	private void renderVignetteOverlay(DrawContext context, Entity entity) { throw new UnsupportedOperationException(); }
	private void renderPortalOverlay(DrawContext context, float nauseaStrength) { throw new UnsupportedOperationException(); }
	private void renderNauseaOverlay(DrawContext context, float nauseaStrength) { throw new UnsupportedOperationException(); }
	private void renderHotbarItem(DrawContext context, int x, int y, RenderTickCounter tickCounter, PlayerEntity player, ItemStack stack, int seed) { throw new UnsupportedOperationException(); }
	public void tick(boolean paused) { throw new UnsupportedOperationException(); }
	private void tick() { throw new UnsupportedOperationException(); }
	private void tickAutosaveIndicator() { throw new UnsupportedOperationException(); }
	public void setRecordPlayingOverlay(Text description) { throw new UnsupportedOperationException(); }
	public void setOverlayMessage(Text message, boolean tinted) { throw new UnsupportedOperationException(); }
	public void setCanShowChatDisabledScreen(boolean canShowChatDisabledScreen) { throw new UnsupportedOperationException(); }
	public boolean shouldShowChatDisabledScreen() { throw new UnsupportedOperationException(); }
	public void setTitleTicks(int fadeInTicks, int stayTicks, int fadeOutTicks) { throw new UnsupportedOperationException(); }
	public void setSubtitle(Text subtitle) { throw new UnsupportedOperationException(); }
	public void setTitle(Text title) { throw new UnsupportedOperationException(); }
	public void clearTitle() { throw new UnsupportedOperationException(); }
	public ChatHud getChatHud() { throw new UnsupportedOperationException(); }
	public int getTicks() { throw new UnsupportedOperationException(); }
	public TextRenderer getTextRenderer() { throw new UnsupportedOperationException(); }
	public SpectatorHud getSpectatorHud() { throw new UnsupportedOperationException(); }
	public PlayerListHud getPlayerListHud() { throw new UnsupportedOperationException(); }
	public void clear() { throw new UnsupportedOperationException(); }
	public BossBarHud getBossBarHud() { throw new UnsupportedOperationException(); }
	public DebugHud getDebugHud() { throw new UnsupportedOperationException(); }
	public void resetDebugHudChunk() { throw new UnsupportedOperationException(); }
	public void renderAutosaveIndicator(DrawContext context, RenderTickCounter tickCounter) { throw new UnsupportedOperationException(); }
	private boolean shouldShowExperienceBar() { throw new UnsupportedOperationException(); }
	private boolean shouldShowJumpBar() { throw new UnsupportedOperationException(); }
	private InGameHud.BarType getCurrentBarType() { throw new UnsupportedOperationException(); }
	static enum BarType {
		EMPTY, EXPERIENCE, LOCATOR, JUMPABLE_VEHICLE;
	}
	static enum HeartType {
		CONTAINER, NORMAL, POISONED, WITHERED, ABSORBING, FROZEN;
		HeartType() {}
		private Identifier fullTexture;
		private Identifier fullBlinkingTexture;
		private Identifier halfTexture;
		private Identifier halfBlinkingTexture;
		private Identifier hardcoreFullTexture;
		private Identifier hardcoreFullBlinkingTexture;
		private Identifier hardcoreHalfTexture;
		private Identifier hardcoreHalfBlinkingTexture;
		HeartType(Identifier fullTexture, Identifier fullBlinkingTexture, Identifier halfTexture, Identifier halfBlinkingTexture, Identifier hardcoreFullTexture, Identifier hardcoreFullBlinkingTexture, Identifier hardcoreHalfTexture, Identifier hardcoreHalfBlinkingTexture) { throw new UnsupportedOperationException(); }
		public Identifier getTexture(boolean hardcore, boolean half, boolean blinking) { throw new UnsupportedOperationException(); }
		static InGameHud.HeartType fromPlayerState(PlayerEntity player) { throw new UnsupportedOperationException(); }
	}
	public interface Renderable {
		void render(DrawContext context, RenderTickCounter tickCounter);
	}
	public InGameHud() {}
}
