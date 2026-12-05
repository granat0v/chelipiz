package net.minecraft.recipe;

import net.minecraft.item.ItemStack;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.recipe.book.RecipeBookCategory;
import net.minecraft.recipe.display.RecipeDisplay;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.context.ContextParameterMap;
import java.util.List;
import java.util.Optional;
import java.util.OptionalInt;

public record RecipeDisplayEntry(NetworkRecipeId id, RecipeDisplay display, OptionalInt group, RecipeBookCategory category, Optional<List<Ingredient>> craftingRequirements) {
	public static PacketCodec<RegistryByteBuf, RecipeDisplayEntry> PACKET_CODEC;
	public List<ItemStack> getStacks(ContextParameterMap context) { throw new UnsupportedOperationException(); }
	public boolean isCraftable(RecipeFinder finder) { throw new UnsupportedOperationException(); }
}
