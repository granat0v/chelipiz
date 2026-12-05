package net.minecraft.item.equipment;

import com.mojang.serialization.Codec;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.util.StringIdentifiable;

public enum EquipmentType implements StringIdentifiable {
	HELMET, CHESTPLATE, LEGGINGS, BOOTS, BODY;
	EquipmentType() {}
	public static Codec<EquipmentType> CODEC;
	private EquipmentSlot equipmentSlot;
	private String name;
	private int baseMaxDamage;
	EquipmentType(EquipmentSlot equipmentSlot, int baseMaxDamage, String name) { throw new UnsupportedOperationException(); }
	public int getMaxDamage(int multiplier) { throw new UnsupportedOperationException(); }
	public EquipmentSlot getEquipmentSlot() { throw new UnsupportedOperationException(); }
	public String getName() { throw new UnsupportedOperationException(); }
	public String asString() { throw new UnsupportedOperationException(); }
}
