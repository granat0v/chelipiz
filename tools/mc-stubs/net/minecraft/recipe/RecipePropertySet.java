package net.minecraft.recipe;

import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Identifier;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class RecipePropertySet {
	public static RegistryKey<? extends Registry<RecipePropertySet>> REGISTRY;
	public static RegistryKey<RecipePropertySet> SMITHING_BASE;
	public static RegistryKey<RecipePropertySet> SMITHING_TEMPLATE;
	public static RegistryKey<RecipePropertySet> SMITHING_ADDITION;
	public static RegistryKey<RecipePropertySet> FURNACE_INPUT;
	public static RegistryKey<RecipePropertySet> BLAST_FURNACE_INPUT;
	public static RegistryKey<RecipePropertySet> SMOKER_INPUT;
	public static RegistryKey<RecipePropertySet> CAMPFIRE_INPUT;
	public static PacketCodec<RegistryByteBuf, RecipePropertySet> PACKET_CODEC;
	public static RecipePropertySet EMPTY;
	private Set<RegistryEntry<Item>> usableItems;
	public RecipePropertySet(Set<RegistryEntry<Item>> usableItems) { throw new UnsupportedOperationException(); }
	private static RegistryKey<RecipePropertySet> register(String id) { throw new UnsupportedOperationException(); }
	public boolean canUse(ItemStack stack) { throw new UnsupportedOperationException(); }
	static RecipePropertySet of(Collection<Ingredient> ingredients) { throw new UnsupportedOperationException(); }
	public RecipePropertySet() {}
}
