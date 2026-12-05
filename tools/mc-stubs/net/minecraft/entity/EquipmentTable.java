package net.minecraft.entity;

import com.google.common.collect.Maps;
import com.mojang.datafixers.util.Either;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.loot.LootTable;
import net.minecraft.registry.RegistryKey;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

public record EquipmentTable(RegistryKey<LootTable> lootTable, Map<EquipmentSlot, Float> slotDropChances) {
	public static Codec<Map<EquipmentSlot, Float>> SLOT_DROP_CHANCES_CODEC;
	public static Codec<EquipmentTable> CODEC;
	private static Map<EquipmentSlot, Float> createSlotDropChances(float dropChance) { throw new UnsupportedOperationException(); }
	private static Map<EquipmentSlot, Float> createSlotDropChances(List<EquipmentSlot> slots, float dropChance) { throw new UnsupportedOperationException(); }
}
