package net.minecraft.client.gui.screen.ingame;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.screen.BrewingStandScreenHandler;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;

public class BrewingStandScreen extends HandledScreen<BrewingStandScreenHandler> {
	private static Identifier FUEL_LENGTH_TEXTURE;
	private static Identifier BREW_PROGRESS_TEXTURE;
	private static Identifier BUBBLES_TEXTURE;
	private static Identifier TEXTURE;
	private static int[] BUBBLE_PROGRESS;
	private static int FUEL_MAX_WIDTH;
	private static int FUEL_MAX_VALUE;
	private static int BREW_TOTAL_TICKS;
	private static int BREW_PROGRESS_HEIGHT;
	private static int BUBBLE_CYCLE;
	public BrewingStandScreen(BrewingStandScreenHandler handler, PlayerInventory inventory, Text title) { throw new UnsupportedOperationException(); }
	protected void init() { throw new UnsupportedOperationException(); }
	public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
	protected void drawBackground(DrawContext context, float deltaTicks, int mouseX, int mouseY) { throw new UnsupportedOperationException(); }
	public BrewingStandScreen() {}
}
