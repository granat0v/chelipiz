package net.minecraft.client.toast;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.option.GameOptions;
import net.minecraft.client.util.ColorLerper;
import net.minecraft.text.Text;
import net.minecraft.util.DyeColor;
import net.minecraft.util.Identifier;
import org.jspecify.annotations.Nullable;

public class NowPlayingToast implements Toast {
	private static Identifier TEXTURE;
	private static Identifier MUSIC_NOTES_ICON;
	private static int MARGIN;
	private static int MUSIC_NOTES_ICON_SIZE;
	private static int FADE_IN_TICKS;
	private static int DISPLAY_TICKS;
	private static long MUSIC_NOTE_COLOR_CHANGE_INTERVAL;
	private static int TEXT_X_OFFSET;
	private static int TEXT_Y_OFFSET;
	private static int HALF_FONT_HEIGHT;
	private static int TEXT_COLOR;
	private static int musicNoteColorChanges;
	private static long lastMusicNoteColorChangeTime;
	private static int musicNotesIconColor;
	private boolean showing;
	private double displayTimeMultiplier;
	private MinecraftClient client;
	private Toast.Visibility visibility;
	public NowPlayingToast() { throw new UnsupportedOperationException(); }
	public static void draw(DrawContext context, TextRenderer textRenderer) { throw new UnsupportedOperationException(); }
	public static void tick() { throw new UnsupportedOperationException(); }
	public void show(GameOptions options) { throw new UnsupportedOperationException(); }
	public void update(ToastManager manager, long time) { throw new UnsupportedOperationException(); }
	public void draw(DrawContext context, TextRenderer textRenderer, long startTime) { throw new UnsupportedOperationException(); }
	public void onFinishedRendering() { throw new UnsupportedOperationException(); }
	public int getWidth() { throw new UnsupportedOperationException(); }
	public int getHeight() { throw new UnsupportedOperationException(); }
	public float getXPos(int scaledWindowWidth, float visibleWidthPortion) { throw new UnsupportedOperationException(); }
	public float getYPos(int topIndex) { throw new UnsupportedOperationException(); }
	public Toast.Visibility getVisibility() { throw new UnsupportedOperationException(); }
	public void setVisibility(Toast.Visibility visibility) { throw new UnsupportedOperationException(); }
	private static String getCurrentMusicTranslationKey() { throw new UnsupportedOperationException(); }
	private static Text getMusicText(String translationKey) { throw new UnsupportedOperationException(); }
	private static int getMusicTextWidth(String translationKey, TextRenderer textRenderer) { throw new UnsupportedOperationException(); }
}
