package net.minecraft.screen;

import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.passive.AbstractNautilusEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.Inventory;
import net.minecraft.screen.slot.ArmorSlot;
import net.minecraft.util.Identifier;

public class NautilusScreenHandler extends MountScreenHandler {
	private static Identifier EMPTY_SADDLE_SLOT_TEXTURE;
	private static Identifier EMPTY_NAUTILUS_ARMOR_SLOT_TEXTURE;
	public NautilusScreenHandler(int syncId, PlayerInventory playerInventory, Inventory inventory, AbstractNautilusEntity nautilus, int slotColumnCount) { throw new UnsupportedOperationException(); }
	protected boolean areInventoriesDifferent(Inventory inventory) { throw new UnsupportedOperationException(); }
	public NautilusScreenHandler() {}
}
