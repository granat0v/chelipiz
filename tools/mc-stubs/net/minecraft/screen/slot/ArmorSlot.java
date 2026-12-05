package net.minecraft.screen.slot;

import net.minecraft.component.EnchantmentEffectComponentTypes;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.inventory.Inventory;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Identifier;
import org.jspecify.annotations.Nullable;

public class ArmorSlot extends Slot {
	private LivingEntity entity;
	private EquipmentSlot equipmentSlot;
	private Identifier backgroundSprite;
	public ArmorSlot(Inventory inventory, LivingEntity entity, EquipmentSlot equipmentSlot, int index, int x, int y, Identifier backgroundSprite) { throw new UnsupportedOperationException(); }
	public void setStack(ItemStack stack, ItemStack previousStack) { throw new UnsupportedOperationException(); }
	public int getMaxItemCount() { throw new UnsupportedOperationException(); }
	public boolean canInsert(ItemStack stack) { throw new UnsupportedOperationException(); }
	public boolean isEnabled() { throw new UnsupportedOperationException(); }
	public boolean canTakeItems(PlayerEntity player) { throw new UnsupportedOperationException(); }
	public Identifier getBackgroundSprite() { throw new UnsupportedOperationException(); }
	public ArmorSlot() {}
}
