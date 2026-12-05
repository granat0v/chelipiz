package net.minecraft.client.gui.hud;

import com.google.common.collect.Maps;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.entity.boss.BossBar;
import net.minecraft.network.packet.s2c.play.BossBarS2CPacket;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.profiler.Profiler;
import net.minecraft.util.profiler.Profilers;
import java.util.Map;
import java.util.UUID;

public class BossBarHud {
	private static int WIDTH;
	private static int HEIGHT;
	private static Identifier[] BACKGROUND_TEXTURES;
	private static Identifier[] PROGRESS_TEXTURES;
	private static Identifier[] NOTCHED_BACKGROUND_TEXTURES;
	private static Identifier[] NOTCHED_PROGRESS_TEXTURES;
	private MinecraftClient client;
	public Map<UUID, ClientBossBar> bossBars;
	private static int BAR_X_OFFSET;
	private static int BAR_Y_START;
	private static int BAR_Y_STEP;
	private static int TEXT_HEIGHT;
	private static int MAX_HEIGHT_DIVISOR;
	private static int COLOR_WHITE;
	public BossBarHud(MinecraftClient client) { throw new UnsupportedOperationException(); }
	public void render(DrawContext context) { throw new UnsupportedOperationException(); }
	private void renderBossBar(DrawContext context, int x, int y, BossBar bossBar) { throw new UnsupportedOperationException(); }
	private void renderBossBar(DrawContext context, int x, int y, BossBar bossBar, int width, Identifier[] textures, Identifier[] notchedTextures) { throw new UnsupportedOperationException(); }
	public void handlePacket(BossBarS2CPacket packet) { throw new UnsupportedOperationException(); }
	public void clear() { throw new UnsupportedOperationException(); }
	public boolean shouldPlayDragonMusic() { throw new UnsupportedOperationException(); }
	public boolean shouldDarkenSky() { throw new UnsupportedOperationException(); }
	public boolean shouldThickenFog() { throw new UnsupportedOperationException(); }
	public BossBarHud() {}
}
