package net.minecraft.inventory;

import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemStack;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.function.Supplier;

public interface StackReference {
	ItemStack get();
	boolean set(ItemStack stack);
	static StackReference of(Supplier<ItemStack> getter, Consumer<ItemStack> setter) { throw new UnsupportedOperationException(); }
	static StackReference of(LivingEntity entity, EquipmentSlot slot, Predicate<ItemStack> filter) { throw new UnsupportedOperationException(); }
	static StackReference of(LivingEntity entity, EquipmentSlot slot) { throw new UnsupportedOperationException(); }
	static StackReference of(List<ItemStack> stacks, int index) { throw new UnsupportedOperationException(); }
}
