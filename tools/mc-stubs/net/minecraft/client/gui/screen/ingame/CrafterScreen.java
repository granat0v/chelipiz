package net.minecraft.client.gui.screen.ingame;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.cursor.StandardCursors;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.CrafterScreenHandler;
import net.minecraft.screen.slot.CrafterInputSlot;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class CrafterScreen extends HandledScreen<CrafterScreenHandler> {
	private static Identifier DISABLED_SLOT_TEXTURE;
	private static Identifier POWERED_REDSTONE_TEXTURE;
	private static Identifier UNPOWERED_REDSTONE_TEXTURE;
	private static Identifier TEXTURE;
	private static Text TOGGLEABLE_SLOT_TEXT;
	private static int SLOT_HOVER_SIZE;
	private static int SLOT_HOVER_OFFSET;
	private static int REDSTONE_ICON_SIZE;
	private static float SOUND_PITCH_ENABLED;
	private static float SOUND_PITCH_DISABLED;
	private static float SOUND_VOLUME;
	private PlayerEntity player;
	public CrafterScreen(CrafterScreenHandler handler, PlayerInventory playerInventory, Text title) { throw new UnsupportedOperationException(); }
	protected void init() { throw new UnsupportedOperationException(); }
	protected void onMouseClick(Slot slot, int slotId, int button, SlotActionType actionType) { throw new UnsupportedOperationException(); }
	private void enableSlot(int slotId) { throw new UnsupportedOperationException(); }
	private void disableSlot(int slotId) { throw new UnsupportedOperationException(); }
	private void setSlotEnabled(int slotId, boolean enabled) { throw new UnsupportedOperationException(); }
	public void drawSlot(DrawContext context, Slot slot, int mouseX, int mouseY) { throw new UnsupportedOperationException(); }
	private void drawDisabledSlot(DrawContext context, CrafterInputSlot slot) { throw new UnsupportedOperationException(); }
	public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
	private void drawArrowTexture(DrawContext context) { throw new UnsupportedOperationException(); }
	protected void drawBackground(DrawContext context, float deltaTicks, int mouseX, int mouseY) { throw new UnsupportedOperationException(); }
	public CrafterScreen() {}
}
