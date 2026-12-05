package net.minecraft.entity.player;

import net.minecraft.entity.EntityEquipment;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.item.ItemStack;

public class PlayerEquipment extends EntityEquipment {
	private PlayerEntity player;
	public PlayerEquipment(PlayerEntity player) { throw new UnsupportedOperationException(); }
	public ItemStack put(EquipmentSlot slot, ItemStack itemStack) { throw new UnsupportedOperationException(); }
	public ItemStack get(EquipmentSlot slot) { throw new UnsupportedOperationException(); }
	public boolean isEmpty() { throw new UnsupportedOperationException(); }
	public PlayerEquipment() {}
}
