package net.minecraft.client.gui.screen.ingame;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.ForgingScreenHandler;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.ScreenHandlerListener;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public abstract class ForgingScreen<T> extends HandledScreen<T> implements ScreenHandlerListener {
	private Identifier texture;
	public ForgingScreen(T handler, PlayerInventory playerInventory, Text title, Identifier texture) { throw new UnsupportedOperationException(); }
	protected void setup() { throw new UnsupportedOperationException(); }
	protected void init() { throw new UnsupportedOperationException(); }
	public void removed() { throw new UnsupportedOperationException(); }
	public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
	protected void drawBackground(DrawContext context, float deltaTicks, int mouseX, int mouseY) { throw new UnsupportedOperationException(); }
	protected abstract void drawInvalidRecipeArrow(DrawContext context, int x, int y);
	public void onPropertyUpdate(ScreenHandler handler, int property, int value) { throw new UnsupportedOperationException(); }
	public void onSlotUpdate(ScreenHandler handler, int slotId, ItemStack stack) { throw new UnsupportedOperationException(); }
	public ForgingScreen() {}
}
