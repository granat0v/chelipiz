package net.minecraft.client.gui.screen.ingame;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.screen.GenericContainerScreenHandler;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class GenericContainerScreen extends HandledScreen<GenericContainerScreenHandler> {
	private static Identifier TEXTURE;
	private static int BASE_HEIGHT;
	private static int PLAYER_INVENTORY_OFFSET;
	private static int SLOT_HEIGHT;
	private static int HEADER_HEIGHT;
	private static float PLAYER_INVENTORY_V;
	private static int PLAYER_INVENTORY_HEIGHT;
	private int rows;
	public GenericContainerScreen(GenericContainerScreenHandler handler, PlayerInventory inventory, Text title) { throw new UnsupportedOperationException(); }
	public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
	protected void drawBackground(DrawContext context, float deltaTicks, int mouseX, int mouseY) { throw new UnsupportedOperationException(); }
	public GenericContainerScreen() {}
}
