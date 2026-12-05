package net.minecraft.recipe;

import com.mojang.serialization.MapCodec;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;

public interface RecipeSerializer<T> {
	public static final RecipeSerializer<ShapedRecipe> SHAPED = null;
	public static final RecipeSerializer<ShapelessRecipe> SHAPELESS = null;
	public static final RecipeSerializer<ArmorDyeRecipe> ARMOR_DYE = null;
	public static final RecipeSerializer<BookCloningRecipe> BOOK_CLONING = null;
	public static final RecipeSerializer<MapCloningRecipe> MAP_CLONING = null;
	public static final RecipeSerializer<MapExtendingRecipe> MAP_EXTENDING = null;
	public static final RecipeSerializer<FireworkRocketRecipe> FIREWORK_ROCKET = null;
	public static final RecipeSerializer<FireworkStarRecipe> FIREWORK_STAR = null;
	public static final RecipeSerializer<FireworkStarFadeRecipe> FIREWORK_STAR_FADE = null;
	public static final RecipeSerializer<TippedArrowRecipe> TIPPED_ARROW = null;
	public static final RecipeSerializer<BannerDuplicateRecipe> BANNER_DUPLICATE = null;
	public static final RecipeSerializer<ShieldDecorationRecipe> SHIELD_DECORATION = null;
	public static final RecipeSerializer<TransmuteRecipe> CRAFTING_TRANSMUTE = null;
	public static final RecipeSerializer<RepairItemRecipe> REPAIR_ITEM = null;
	public static final RecipeSerializer<SmeltingRecipe> SMELTING = null;
	public static final RecipeSerializer<BlastingRecipe> BLASTING = null;
	public static final RecipeSerializer<SmokingRecipe> SMOKING = null;
	public static final RecipeSerializer<CampfireCookingRecipe> CAMPFIRE_COOKING = null;
	public static final RecipeSerializer<StonecuttingRecipe> STONECUTTING = null;
	public static final RecipeSerializer<SmithingTransformRecipe> SMITHING_TRANSFORM = null;
	public static final RecipeSerializer<SmithingTrimRecipe> SMITHING_TRIM = null;
	public static final RecipeSerializer<CraftingDecoratedPotRecipe> CRAFTING_DECORATED_POT = null;
	MapCodec<T> codec();
	PacketCodec<RegistryByteBuf, T> packetCodec();
	static <S extends RecipeSerializer<T>, T extends Recipe<?>>S register(String id, S serializer) { throw new UnsupportedOperationException(); }
}
