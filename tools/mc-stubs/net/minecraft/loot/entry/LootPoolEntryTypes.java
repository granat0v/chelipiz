package net.minecraft.loot.entry;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class LootPoolEntryTypes {
	public static Codec<LootPoolEntry> CODEC;
	public static LootPoolEntryType EMPTY;
	public static LootPoolEntryType ITEM;
	public static LootPoolEntryType LOOT_TABLE;
	public static LootPoolEntryType DYNAMIC;
	public static LootPoolEntryType TAG;
	public static LootPoolEntryType SLOTS;
	public static LootPoolEntryType ALTERNATIVES;
	public static LootPoolEntryType SEQUENCE;
	public static LootPoolEntryType GROUP;
	private static LootPoolEntryType register(String id, MapCodec<? extends LootPoolEntry> codec) { throw new UnsupportedOperationException(); }
}
