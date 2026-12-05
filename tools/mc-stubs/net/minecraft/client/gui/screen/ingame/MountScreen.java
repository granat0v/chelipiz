package net.minecraft.client.gui.screen.ingame;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.screen.MountScreenHandler;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import org.jspecify.annotations.Nullable;

public abstract class MountScreen<T> extends HandledScreen<T> {
	private static int CHEST_SLOTS_TEXTURE_WIDTH;
	private static int CHEST_SLOTS_TEXTURE_HEIGHT;
	private static int CHEST_SLOTS_OFFSET_X;
	private static int CHEST_SLOTS_OFFSET_Y;
	private static int SADDLE_SLOT_OFFSET_X;
	private static int SADDLE_SLOT_OFFSET_Y;
	private static int ARMOR_SLOT_OFFSET_Y;
	private static int ENTITY_LEFT;
	private static int ENTITY_TOP;
	private static int ENTITY_RIGHT;
	private static int ENTITY_BOTTOM;
	private static int ENTITY_SCALE;
	private static float ENTITY_Y_OFFSET;
	private static int SLOT_SIZE;
	protected int slotColumnCount;
	protected float mouseX;
	protected float mouseY;
	protected LivingEntity mount;
	public MountScreen(T handler, PlayerInventory inventory, Text title, int slotColumnCount, LivingEntity mount) { throw new UnsupportedOperationException(); }
	protected void drawBackground(DrawContext context, float deltaTicks, int mouseX, int mouseY) { throw new UnsupportedOperationException(); }
	protected void drawSlot(DrawContext context, int x, int y) { throw new UnsupportedOperationException(); }
	public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
	protected abstract Identifier getTexture();
	protected abstract Identifier getSlotTexture();
	protected abstract Identifier getChestSlotsTexture();
	protected abstract boolean canEquipSaddle();
	protected abstract boolean canEquipArmor();
	public MountScreen() {}
}
