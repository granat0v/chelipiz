package net.minecraft.client.gui.hud;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.spectator.SpectatorMenu;
import net.minecraft.client.gui.hud.spectator.SpectatorMenuCloseCallback;
import net.minecraft.client.gui.hud.spectator.SpectatorMenuCommand;
import net.minecraft.client.gui.hud.spectator.SpectatorMenuState;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;
import net.minecraft.util.math.ColorHelper;
import net.minecraft.util.math.MathHelper;
import org.jspecify.annotations.Nullable;

public class SpectatorHud implements SpectatorMenuCloseCallback {
	private static Identifier HOTBAR_TEXTURE;
	private static Identifier HOTBAR_SELECTION_TEXTURE;
	private static long FADE_OUT_DELAY;
	private static long FADE_OUT_DURATION;
	private static int HOTBAR_WIDTH;
	private static int HOTBAR_HEIGHT;
	private static int HOTBAR_HALF_WIDTH;
	private static int SELECTION_WIDTH;
	private static int SELECTION_HEIGHT;
	private static int SLOT_SIZE;
	private static int SLOTS_COUNT;
	private static int PROMPT_BOTTOM_OFFSET;
	private static float DISABLED_ICON_ALPHA;
	private MinecraftClient client;
	private long lastInteractionTime;
	private SpectatorMenu spectatorMenu;
	public SpectatorHud(MinecraftClient client) { throw new UnsupportedOperationException(); }
	public void selectSlot(int slot) { throw new UnsupportedOperationException(); }
	private float getSpectatorMenuHeight() { throw new UnsupportedOperationException(); }
	public void renderSpectatorMenu(DrawContext context) { throw new UnsupportedOperationException(); }
	protected void renderSpectatorMenu(DrawContext context, float opacity, int x, int y, SpectatorMenuState state) { throw new UnsupportedOperationException(); }
	private void renderSpectatorCommand(DrawContext context, int slot, int x, float y, float opacity, SpectatorMenuCommand command) { throw new UnsupportedOperationException(); }
	public void render(DrawContext context) { throw new UnsupportedOperationException(); }
	public void close(SpectatorMenu menu) { throw new UnsupportedOperationException(); }
	public boolean isOpen() { throw new UnsupportedOperationException(); }
	public void cycleSlot(int offset) { throw new UnsupportedOperationException(); }
	public void useSelectedCommand() { throw new UnsupportedOperationException(); }
	public SpectatorHud() {}
}
