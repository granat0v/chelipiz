package net.minecraft.recipe.display;

import net.minecraft.item.ItemStack;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.recipe.Ingredient;
import net.minecraft.recipe.Recipe;
import net.minecraft.recipe.RecipeEntry;
import java.util.List;
import java.util.Optional;

public record CuttingRecipeDisplay<T>(SlotDisplay optionDisplay, Optional<RecipeEntry<T>> recipe) {
	public static <T extends Recipe<?>>PacketCodec<RegistryByteBuf, CuttingRecipeDisplay<T>> codec() { throw new UnsupportedOperationException(); }
	public record GroupEntry<T>(Ingredient input, CuttingRecipeDisplay<T> recipe) {
		public static <T extends Recipe<?>>PacketCodec<RegistryByteBuf, CuttingRecipeDisplay.GroupEntry<T>> codec() { throw new UnsupportedOperationException(); }
	}
	public record Grouping<T>(List<CuttingRecipeDisplay.GroupEntry<T>> entries) {
		public static <T extends Recipe<?>>CuttingRecipeDisplay.Grouping<T> empty() { throw new UnsupportedOperationException(); }
		public static <T extends Recipe<?>>PacketCodec<RegistryByteBuf, CuttingRecipeDisplay.Grouping<T>> codec() { throw new UnsupportedOperationException(); }
		public boolean contains(ItemStack stack) { throw new UnsupportedOperationException(); }
		public CuttingRecipeDisplay.Grouping<T> filter(ItemStack stack) { throw new UnsupportedOperationException(); }
		public boolean isEmpty() { throw new UnsupportedOperationException(); }
		public int size() { throw new UnsupportedOperationException(); }
	}
}
