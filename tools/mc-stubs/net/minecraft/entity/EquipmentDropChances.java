package net.minecraft.entity;

import com.mojang.serialization.Codec;
import net.minecraft.util.Util;
import net.minecraft.util.dynamic.Codecs;
import java.util.HashMap;
import java.util.Map;

public record EquipmentDropChances(Map<EquipmentSlot, Float> byEquipment) {
	public static float DEFAULT_CHANCE;
	public static float UNHARMED_DROP_THRESHOLD;
	public static int GUARANTEED_DROP_CHANCE;
	public static EquipmentDropChances DEFAULT;
	public static Codec<EquipmentDropChances> CODEC;
	private static Map<EquipmentSlot, Float> getWithoutDefaultChances(Map<EquipmentSlot, Float> byEquipment) { throw new UnsupportedOperationException(); }
	private static Map<EquipmentSlot, Float> getWithDefaultChances(Map<EquipmentSlot, Float> byEquipment) { throw new UnsupportedOperationException(); }
	public EquipmentDropChances withGuaranteed(EquipmentSlot slot) { throw new UnsupportedOperationException(); }
	public EquipmentDropChances withChance(EquipmentSlot slot, float chance) { throw new UnsupportedOperationException(); }
	public float get(EquipmentSlot slot) { throw new UnsupportedOperationException(); }
	public boolean dropsExactly(EquipmentSlot slot) { throw new UnsupportedOperationException(); }
}
