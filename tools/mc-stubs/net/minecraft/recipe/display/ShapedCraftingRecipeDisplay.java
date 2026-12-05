package net.minecraft.recipe.display;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.resource.featuretoggle.FeatureSet;
import java.util.List;

public record ShapedCraftingRecipeDisplay(int width, int height, List<SlotDisplay> ingredients, SlotDisplay result, SlotDisplay craftingStation) implements RecipeDisplay {
	public static MapCodec<ShapedCraftingRecipeDisplay> CODEC;
	public static PacketCodec<RegistryByteBuf, ShapedCraftingRecipeDisplay> PACKET_CODEC;
	public static RecipeDisplay.Serializer<ShapedCraftingRecipeDisplay> SERIALIZER;
	public RecipeDisplay.Serializer<ShapedCraftingRecipeDisplay> serializer() { throw new UnsupportedOperationException(); }
	public boolean isEnabled(FeatureSet features) { throw new UnsupportedOperationException(); }
}
