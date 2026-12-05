package net.minecraft.client.gui.screen.ingame;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.screen.HopperScreenHandler;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class HopperScreen extends HandledScreen<HopperScreenHandler> {
	private static Identifier TEXTURE;
	private static int BACKGROUND_HEIGHT_HOPPER;
	private static int PLAYER_INVENTORY_OFFSET;
	public HopperScreen(HopperScreenHandler handler, PlayerInventory inventory, Text title) { throw new UnsupportedOperationException(); }
	public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
	protected void drawBackground(DrawContext context, float deltaTicks, int mouseX, int mouseY) { throw new UnsupportedOperationException(); }
	public HopperScreen() {}
}
