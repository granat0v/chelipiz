package net.minecraft.client.gui.hud;

import com.mojang.authlib.GameProfile;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.PlayerSkinDrawer;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.client.render.entity.PlayerEntityRenderer;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.scoreboard.*;
import net.minecraft.scoreboard.number.NumberFormat;
import net.minecraft.scoreboard.number.StyledNumberFormat;
import net.minecraft.text.MutableText;
import net.minecraft.text.OrderedText;
import net.minecraft.text.Text;
import net.minecraft.text.Texts;
import net.minecraft.util.Formatting;
import net.minecraft.util.Identifier;
import net.minecraft.util.Nullables;
import net.minecraft.util.math.ColorHelper;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.GameMode;
import org.jspecify.annotations.Nullable;
import java.util.*;
import java.util.stream.Collectors;

public class PlayerListHud {
	private static Identifier PING_UNKNOWN_ICON_TEXTURE;
	private static Identifier PING_1_ICON_TEXTURE;
	private static Identifier PING_2_ICON_TEXTURE;
	private static Identifier PING_3_ICON_TEXTURE;
	private static Identifier PING_4_ICON_TEXTURE;
	private static Identifier PING_5_ICON_TEXTURE;
	private static Identifier CONTAINER_HEART_BLINKING_TEXTURE;
	private static Identifier CONTAINER_HEART_TEXTURE;
	private static Identifier FULL_HEART_BLINKING_TEXTURE;
	private static Identifier HALF_HEART_BLINKING_TEXTURE;
	private static Identifier ABSORBING_FULL_HEART_BLINKING_TEXTURE;
	private static Identifier FULL_HEART_TEXTURE;
	private static Identifier ABSORBING_HALF_HEART_BLINKING_TEXTURE;
	private static Identifier HALF_HEART_TEXTURE;
	private static Comparator<PlayerListEntry> ENTRY_ORDERING;
	public static int MAX_ROWS;
	private MinecraftClient client;
	private InGameHud inGameHud;
	private Text footer;
	private Text header;
	private boolean visible;
	private Map<UUID, PlayerListHud.Heart> hearts;
	public PlayerListHud(MinecraftClient client, InGameHud inGameHud) { throw new UnsupportedOperationException(); }
	public Text getPlayerName(PlayerListEntry entry) { throw new UnsupportedOperationException(); }
	private Text applyGameModeFormatting(PlayerListEntry entry, MutableText name) { throw new UnsupportedOperationException(); }
	public void setVisible(boolean visible) { throw new UnsupportedOperationException(); }
	private List<PlayerListEntry> collectPlayerEntries() { throw new UnsupportedOperationException(); }
	public void render(DrawContext context, int scaledWindowWidth, Scoreboard scoreboard, ScoreboardObjective objective) { throw new UnsupportedOperationException(); }
	protected void renderLatencyIcon(DrawContext context, int width, int x, int y, PlayerListEntry entry) { throw new UnsupportedOperationException(); }
	private void renderScoreboardObjective(ScoreboardObjective objective, int y, PlayerListHud.ScoreDisplayEntry scoreDisplayEntry, int left, int right, UUID uuid, DrawContext context) { throw new UnsupportedOperationException(); }
	private void renderHearts(int y, int left, int right, UUID uuid, DrawContext context, int score) { throw new UnsupportedOperationException(); }
	public void setFooter(Text footer) { throw new UnsupportedOperationException(); }
	public void setHeader(Text header) { throw new UnsupportedOperationException(); }
	public void clear() { throw new UnsupportedOperationException(); }
	static class Heart {
		private static long COOLDOWN_TICKS;
		private static long SCORE_DECREASE_HIGHLIGHT_TICKS;
		private static long SCORE_INCREASE_HIGHLIGHT_TICKS;
		private int score;
		private int lastScore;
		private long lastScoreChangeTick;
		private long highlightEndTick;
		public Heart(int score) { throw new UnsupportedOperationException(); }
		public void tick(int score, long currentTick) { throw new UnsupportedOperationException(); }
		public int getLastScore() { throw new UnsupportedOperationException(); }
		public boolean useHighlighted(long currentTick) { throw new UnsupportedOperationException(); }
		public Heart() {}
	}
	record ScoreDisplayEntry(Text name, int score, Text formattedScore, int scoreWidth) {
	}
	public PlayerListHud() {}
}
