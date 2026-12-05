package net.minecraft.client.gui.screen.world;

import it.unimi.dsi.fastutil.objects.Object2IntMap;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.debug.DebugHudEntries;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.narration.NarrationMessageBuilder;
import net.minecraft.client.gui.screen.narration.NarrationPart;
import net.minecraft.client.render.block.entity.AbstractEndPortalBlockEntityRenderer;
import net.minecraft.client.texture.AbstractTexture;
import net.minecraft.client.texture.Sprite;
import net.minecraft.client.texture.TextureManager;
import net.minecraft.client.texture.TextureSetup;
import net.minecraft.client.util.NarratorManager;
import net.minecraft.client.world.ClientChunkLoadProgress;
import net.minecraft.text.Text;
import net.minecraft.util.Util;
import net.minecraft.util.math.ColorHelper;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.chunk.ChunkLoadMap;
import net.minecraft.world.chunk.ChunkStatus;
import org.jspecify.annotations.Nullable;

public class LevelLoadingScreen extends Screen {
	private static Text DOWNLOADING_TERRAIN_TEXT;
	private static Text READY_TO_PLAY_MESSAGE;
	private static long NARRATION_DELAY;
	private static int PROGRESS_BAR_WIDTH;
	private static float PROGRESS_SMOOTHING;
	private static Object2IntMap<ChunkStatus> STATUS_TO_COLOR;
	private ClientChunkLoadProgress chunkLoadProgress;
	private float loadProgress;
	private long lastNarrationTime;
	private LevelLoadingScreen.WorldEntryReason reason;
	private Sprite netherPortalSprite;
	public LevelLoadingScreen(ClientChunkLoadProgress progressProvider, LevelLoadingScreen.WorldEntryReason reason) { throw new UnsupportedOperationException(); }
	public void init(ClientChunkLoadProgress chunkLoadProgress, LevelLoadingScreen.WorldEntryReason reason) { throw new UnsupportedOperationException(); }
	public boolean shouldCloseOnEsc() { throw new UnsupportedOperationException(); }
	protected boolean hasUsageText() { throw new UnsupportedOperationException(); }
	protected void addElementNarrations(NarrationMessageBuilder builder) { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
	private void drawLoadingBar(DrawContext context, int x1, int y1, int barWidth, int barHeight, float progress) { throw new UnsupportedOperationException(); }
	public static void drawChunkMap(DrawContext context, int centerX, int centerY, int chunkLength, int chunkGap, ChunkLoadMap map) { throw new UnsupportedOperationException(); }
	public void renderBackground(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
	private Sprite getNetherPortalSprite() { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	public boolean shouldPause() { throw new UnsupportedOperationException(); }
	public enum WorldEntryReason {
		NETHER_PORTAL, END_PORTAL, OTHER;
	}
	public LevelLoadingScreen() {}
}
