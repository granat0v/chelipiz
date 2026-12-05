package net.minecraft.server.network;

import com.google.common.annotations.VisibleForTesting;
import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.advancement.criterion.Criteria;
import net.minecraft.network.packet.s2c.play.RecipeBookAddS2CPacket;
import net.minecraft.network.packet.s2c.play.RecipeBookRemoveS2CPacket;
import net.minecraft.network.packet.s2c.play.RecipeBookSettingsS2CPacket;
import net.minecraft.recipe.NetworkRecipeId;
import net.minecraft.recipe.Recipe;
import net.minecraft.recipe.RecipeDisplayEntry;
import net.minecraft.recipe.RecipeEntry;
import net.minecraft.recipe.book.RecipeBook;
import net.minecraft.recipe.book.RecipeBookOptions;
import net.minecraft.registry.RegistryKey;
import org.slf4j.Logger;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.function.Consumer;
import java.util.function.Predicate;

public class ServerRecipeBook extends RecipeBook {
	public static String RECIPE_BOOK_KEY;
	private static Logger LOGGER;
	private ServerRecipeBook.DisplayCollector collector;
	protected Set<RegistryKey<Recipe<?>>> unlocked;
	protected Set<RegistryKey<Recipe<?>>> highlighted;
	public ServerRecipeBook(ServerRecipeBook.DisplayCollector collector) { throw new UnsupportedOperationException(); }
	public void unlock(RegistryKey<Recipe<?>> recipeKey) { throw new UnsupportedOperationException(); }
	public boolean isUnlocked(RegistryKey<Recipe<?>> recipeKey) { throw new UnsupportedOperationException(); }
	public void lock(RegistryKey<Recipe<?>> recipeKey) { throw new UnsupportedOperationException(); }
	public void unmarkHighlighted(RegistryKey<Recipe<?>> recipeKey) { throw new UnsupportedOperationException(); }
	private void markHighlighted(RegistryKey<Recipe<?>> recipeKey) { throw new UnsupportedOperationException(); }
	public int unlockRecipes(Collection<RecipeEntry<?>> recipes, ServerPlayerEntity player) { throw new UnsupportedOperationException(); }
	public int lockRecipes(Collection<RecipeEntry<?>> recipes, ServerPlayerEntity player) { throw new UnsupportedOperationException(); }
	private void handleList(List<RegistryKey<Recipe<?>>> recipes, Consumer<RegistryKey<Recipe<?>>> handler, Predicate<RegistryKey<Recipe<?>>> validPredicate) { throw new UnsupportedOperationException(); }
	public void sendInitRecipesPacket(ServerPlayerEntity player) { throw new UnsupportedOperationException(); }
	public void copyFrom(ServerRecipeBook recipeBook) { throw new UnsupportedOperationException(); }
	public ServerRecipeBook.Packed pack() { throw new UnsupportedOperationException(); }
	private void unpack(ServerRecipeBook.Packed packed) { throw new UnsupportedOperationException(); }
	public void unpack(ServerRecipeBook.Packed packed, Predicate<RegistryKey<Recipe<?>>> validPredicate) { throw new UnsupportedOperationException(); }
	public interface DisplayCollector {
		void displaysForRecipe(RegistryKey<Recipe<?>> recipeKey, Consumer<RecipeDisplayEntry> adder);
	}
	public record Packed(RecipeBookOptions settings, List<RegistryKey<Recipe<?>>> known, List<RegistryKey<Recipe<?>>> highlight) {
		public static Codec<ServerRecipeBook.Packed> CODEC;
	}
	public ServerRecipeBook() {}
}
