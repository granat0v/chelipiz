package net.minecraft.loot.condition;

import com.mojang.serialization.MapCodec;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class LootConditionTypes {
	public static LootConditionType INVERTED;
	public static LootConditionType ANY_OF;
	public static LootConditionType ALL_OF;
	public static LootConditionType RANDOM_CHANCE;
	public static LootConditionType RANDOM_CHANCE_WITH_ENCHANTED_BONUS;
	public static LootConditionType ENTITY_PROPERTIES;
	public static LootConditionType KILLED_BY_PLAYER;
	public static LootConditionType ENTITY_SCORES;
	public static LootConditionType BLOCK_STATE_PROPERTY;
	public static LootConditionType MATCH_TOOL;
	public static LootConditionType TABLE_BONUS;
	public static LootConditionType SURVIVES_EXPLOSION;
	public static LootConditionType DAMAGE_SOURCE_PROPERTIES;
	public static LootConditionType LOCATION_CHECK;
	public static LootConditionType WEATHER_CHECK;
	public static LootConditionType REFERENCE;
	public static LootConditionType TIME_CHECK;
	public static LootConditionType VALUE_CHECK;
	public static LootConditionType ENCHANTMENT_ACTIVE_CHECK;
	private static LootConditionType register(String id, MapCodec<? extends LootCondition> codec) { throw new UnsupportedOperationException(); }
}
