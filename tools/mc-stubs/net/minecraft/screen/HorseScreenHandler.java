package net.minecraft.screen;

import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.passive.AbstractHorseEntity;
import net.minecraft.entity.passive.LlamaEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.Inventory;
import net.minecraft.registry.tag.EntityTypeTags;
import net.minecraft.screen.slot.ArmorSlot;
import net.minecraft.screen.slot.Slot;
import net.minecraft.util.Identifier;

public class HorseScreenHandler extends MountScreenHandler {
	private static Identifier EMPTY_SADDLE_SLOT_TEXTURE;
	private static Identifier EMPTY_LLAMA_ARMOR_SLOT_TEXTURE;
	private static Identifier EMPTY_HORSE_ARMOR_SLOT_TEXTURE;
	private static int SLOT_STEP;
	private static int INVENTORY_ROWS;
	private static int INVENTORY_START_X;
	private static int INVENTORY_START_Y;
	public HorseScreenHandler(int syncId, PlayerInventory playerInventory, Inventory inventory, AbstractHorseEntity entity, int slotColumnCount) { throw new UnsupportedOperationException(); }
	protected boolean areInventoriesDifferent(Inventory inventory) { throw new UnsupportedOperationException(); }
	public HorseScreenHandler() {}
}
