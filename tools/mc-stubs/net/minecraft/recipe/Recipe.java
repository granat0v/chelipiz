package net.minecraft.recipe;

import com.mojang.serialization.Codec;
import net.minecraft.item.ItemStack;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.recipe.book.RecipeBookCategory;
import net.minecraft.recipe.display.RecipeDisplay;
import net.minecraft.recipe.input.RecipeInput;
import net.minecraft.registry.Registries;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.world.World;
import java.util.List;

public interface Recipe<T> {
	public static final Codec<Recipe<?>> CODEC = null;
	public static final Codec<RegistryKey<Recipe<?>>> KEY_CODEC = null;
	public static final PacketCodec<RegistryByteBuf, Recipe<?>> PACKET_CODEC = null;
	boolean matches(T input, World world);
	ItemStack craft(T input, RegistryWrapper.WrapperLookup registries);
	default boolean isIgnoredInRecipeBook() { throw new UnsupportedOperationException(); }
	default boolean showNotification() { throw new UnsupportedOperationException(); }
	default String getGroup() { throw new UnsupportedOperationException(); }
	RecipeSerializer<? extends Recipe<T>> getSerializer();
	RecipeType<? extends Recipe<T>> getType();
	IngredientPlacement getIngredientPlacement();
	default List<RecipeDisplay> getDisplays() { throw new UnsupportedOperationException(); }
	RecipeBookCategory getRecipeBookCategory();
}
