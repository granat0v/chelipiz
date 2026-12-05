package net.minecraft.recipe;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.item.equipment.trim.ArmorTrim;
import net.minecraft.item.equipment.trim.ArmorTrimMaterial;
import net.minecraft.item.equipment.trim.ArmorTrimMaterials;
import net.minecraft.item.equipment.trim.ArmorTrimPattern;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.recipe.display.RecipeDisplay;
import net.minecraft.recipe.display.SlotDisplay;
import net.minecraft.recipe.display.SmithingRecipeDisplay;
import net.minecraft.recipe.input.SmithingRecipeInput;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.entry.RegistryEntry;
import org.jspecify.annotations.Nullable;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

public class SmithingTrimRecipe implements SmithingRecipe {
	public Ingredient template;
	public Ingredient base;
	public Ingredient addition;
	public RegistryEntry<ArmorTrimPattern> pattern;
	private IngredientPlacement ingredientPlacement;
	public SmithingTrimRecipe(Ingredient template, Ingredient base, Ingredient addition, RegistryEntry<ArmorTrimPattern> pattern) { throw new UnsupportedOperationException(); }
	public ItemStack craft(SmithingRecipeInput input, RegistryWrapper.WrapperLookup wrapperLookup) { throw new UnsupportedOperationException(); }
	public static ItemStack craft(RegistryWrapper.WrapperLookup registries, ItemStack base, ItemStack addition, RegistryEntry<ArmorTrimPattern> pattern) { throw new UnsupportedOperationException(); }
	public Optional<Ingredient> template() { throw new UnsupportedOperationException(); }
	public Ingredient base() { throw new UnsupportedOperationException(); }
	public Optional<Ingredient> addition() { throw new UnsupportedOperationException(); }
	public RecipeSerializer<SmithingTrimRecipe> getSerializer() { throw new UnsupportedOperationException(); }
	public IngredientPlacement getIngredientPlacement() { throw new UnsupportedOperationException(); }
	public List<RecipeDisplay> getDisplays() { throw new UnsupportedOperationException(); }
	public static class Serializer implements RecipeSerializer<SmithingTrimRecipe> {
		private static MapCodec<SmithingTrimRecipe> CODEC;
		public static PacketCodec<RegistryByteBuf, SmithingTrimRecipe> PACKET_CODEC;
		public MapCodec<SmithingTrimRecipe> codec() { throw new UnsupportedOperationException(); }
		public PacketCodec<RegistryByteBuf, SmithingTrimRecipe> packetCodec() { throw new UnsupportedOperationException(); }
	}
	public SmithingTrimRecipe() {}
}
