package net.minecraft.entity;

import com.mojang.serialization.Codec;
import net.minecraft.item.ItemStack;
import java.util.EnumMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Objects;

public class EntityEquipment {
	public static Codec<EntityEquipment> CODEC;
	private EnumMap<EquipmentSlot, ItemStack> map;
	public EntityEquipment(EnumMap<EquipmentSlot, ItemStack> map) { throw new UnsupportedOperationException(); }
	public EntityEquipment() { throw new UnsupportedOperationException(); }
	public ItemStack put(EquipmentSlot slot, ItemStack itemStack) { throw new UnsupportedOperationException(); }
	public ItemStack get(EquipmentSlot slot) { throw new UnsupportedOperationException(); }
	public boolean isEmpty() { throw new UnsupportedOperationException(); }
	public void tick(Entity entity) { throw new UnsupportedOperationException(); }
	public void copyFrom(EntityEquipment equipment) { throw new UnsupportedOperationException(); }
	public void dropAll(LivingEntity entity) { throw new UnsupportedOperationException(); }
	public void clear() { throw new UnsupportedOperationException(); }
}
