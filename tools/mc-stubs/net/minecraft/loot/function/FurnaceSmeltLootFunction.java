package net.minecraft.loot.function;

import com.mojang.logging.LogUtils;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.item.ItemStack;
import net.minecraft.loot.condition.LootCondition;
import net.minecraft.loot.context.LootContext;
import net.minecraft.recipe.RecipeEntry;
import net.minecraft.recipe.RecipeType;
import net.minecraft.recipe.SmeltingRecipe;
import net.minecraft.recipe.input.SingleStackRecipeInput;
import org.slf4j.Logger;
import java.util.List;
import java.util.Optional;

public class FurnaceSmeltLootFunction extends ConditionalLootFunction {
	private static Logger LOGGER;
	public static MapCodec<FurnaceSmeltLootFunction> CODEC;
	public FurnaceSmeltLootFunction(List<LootCondition> conditions) { throw new UnsupportedOperationException(); }
	public LootFunctionType<FurnaceSmeltLootFunction> getType() { throw new UnsupportedOperationException(); }
	public ItemStack process(ItemStack stack, LootContext context) { throw new UnsupportedOperationException(); }
	public static ConditionalLootFunction.Builder<?> builder() { throw new UnsupportedOperationException(); }
	public FurnaceSmeltLootFunction() {}
}
