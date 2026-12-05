package net.minecraft.entity;

import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.EquippableComponent;
import net.minecraft.item.ItemStack;
import net.minecraft.loot.LootTable;
import net.minecraft.loot.context.LootWorldContext;
import net.minecraft.registry.RegistryKey;
import org.jspecify.annotations.Nullable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public interface EquipmentHolder {
	void equipStack(EquipmentSlot slot, ItemStack stack);
	ItemStack getEquippedStack(EquipmentSlot slot);
	void setEquipmentDropChance(EquipmentSlot slot, float dropChance);
	default void setEquipmentFromTable(EquipmentTable equipmentTable, LootWorldContext parameters) { throw new UnsupportedOperationException(); }
	default void setEquipmentFromTable(RegistryKey<LootTable> lootTable, LootWorldContext parameters, Map<EquipmentSlot, Float> slotDropChances) { throw new UnsupportedOperationException(); }
	default void setEquipmentFromTable(RegistryKey<LootTable> lootTable, LootWorldContext parameters, long seed, Map<EquipmentSlot, Float> slotDropChances) { throw new UnsupportedOperationException(); }
	default EquipmentSlot getSlotForStack(ItemStack stack, List<EquipmentSlot> slotBlacklist) { throw new UnsupportedOperationException(); }
}
