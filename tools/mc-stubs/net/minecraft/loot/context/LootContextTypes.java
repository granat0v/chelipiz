package net.minecraft.loot.context;

import com.google.common.collect.BiMap;
import com.google.common.collect.HashBiMap;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import net.minecraft.util.Identifier;
import net.minecraft.util.context.ContextType;
import java.util.Optional;
import java.util.function.Consumer;

public class LootContextTypes {
	private static BiMap<Identifier, ContextType> MAP;
	public static Codec<ContextType> CODEC;
	public static ContextType EMPTY;
	public static ContextType CHEST;
	public static ContextType COMMAND;
	public static ContextType SELECTOR;
	public static ContextType FISHING;
	public static ContextType ENTITY;
	public static ContextType EQUIPMENT;
	public static ContextType ARCHAEOLOGY;
	public static ContextType GIFT;
	public static ContextType BARTER;
	public static ContextType VAULT;
	public static ContextType ADVANCEMENT_REWARD;
	public static ContextType ADVANCEMENT_ENTITY;
	public static ContextType ADVANCEMENT_LOCATION;
	public static ContextType BLOCK_USE;
	public static ContextType GENERIC;
	public static ContextType BLOCK;
	public static ContextType SHEARING;
	public static ContextType ENTITY_INTERACT;
	public static ContextType BLOCK_INTERACT;
	public static ContextType ENCHANTED_DAMAGE;
	public static ContextType ENCHANTED_ITEM;
	public static ContextType ENCHANTED_LOCATION;
	public static ContextType ENCHANTED_ENTITY;
	public static ContextType HIT_BLOCK;
	private static ContextType register(String name, Consumer<ContextType.Builder> configurator) { throw new UnsupportedOperationException(); }
}
