package net.minecraft.client.gui.screen.ingame;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.client.input.KeyInput;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.network.packet.c2s.play.RenameItemC2SPacket;
import net.minecraft.screen.AnvilScreenHandler;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class AnvilScreen extends ForgingScreen<AnvilScreenHandler> {
	private static Identifier TEXT_FIELD_TEXTURE;
	private static Identifier TEXT_FIELD_DISABLED_TEXTURE;
	private static Identifier ERROR_TEXTURE;
	private static Identifier TEXTURE;
	private static Text TOO_EXPENSIVE_TEXT;
	private static int COLOR_NORMAL;
	private static int COLOR_TOO_EXPENSIVE;
	private static int MAX_LEVEL_COST_CREATIVE;
	private static int COST_LABEL_Y;
	private static int COST_BACKGROUND_Y1;
	private static int COST_BACKGROUND_Y2;
	private TextFieldWidget nameField;
	private PlayerEntity player;
	public AnvilScreen(AnvilScreenHandler handler, PlayerInventory inventory, Text title) { throw new UnsupportedOperationException(); }
	protected void setup() { throw new UnsupportedOperationException(); }
	protected void handledScreenTick() { throw new UnsupportedOperationException(); }
	protected void setInitialFocus() { throw new UnsupportedOperationException(); }
	public void resize(int width, int height) { throw new UnsupportedOperationException(); }
	public boolean keyPressed(KeyInput input) { throw new UnsupportedOperationException(); }
	private void onRenamed(String name) { throw new UnsupportedOperationException(); }
	protected void drawForeground(DrawContext context, int mouseX, int mouseY) { throw new UnsupportedOperationException(); }
	protected void drawBackground(DrawContext context, float deltaTicks, int mouseX, int mouseY) { throw new UnsupportedOperationException(); }
	protected void drawInvalidRecipeArrow(DrawContext context, int x, int y) { throw new UnsupportedOperationException(); }
	public void onSlotUpdate(ScreenHandler handler, int slotId, ItemStack stack) { throw new UnsupportedOperationException(); }
	public AnvilScreen() {}
}
