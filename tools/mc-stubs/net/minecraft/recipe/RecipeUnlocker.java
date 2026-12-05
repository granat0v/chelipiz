package net.minecraft.recipe;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.world.rule.GameRules;
import org.jspecify.annotations.Nullable;
import java.util.Collections;
import java.util.List;

public interface RecipeUnlocker {
	void setLastRecipe(RecipeEntry<?> recipe);
	RecipeEntry<?> getLastRecipe();
	default void unlockLastRecipe(PlayerEntity player, List<ItemStack> ingredients) { throw new UnsupportedOperationException(); }
	default boolean shouldCraftRecipe(ServerPlayerEntity player, RecipeEntry<?> recipe) { throw new UnsupportedOperationException(); }
}
