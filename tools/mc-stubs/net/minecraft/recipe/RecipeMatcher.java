package net.minecraft.recipe;

import com.google.common.annotations.VisibleForTesting;
import it.unimi.dsi.fastutil.ints.IntArrayList;
import it.unimi.dsi.fastutil.ints.IntList;
import it.unimi.dsi.fastutil.objects.ObjectIterable;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import it.unimi.dsi.fastutil.objects.Reference2IntMap.Entry;
import it.unimi.dsi.fastutil.objects.Reference2IntMaps;
import it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap;
import org.jspecify.annotations.Nullable;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.List;

public class RecipeMatcher<T> {
	public Reference2IntOpenHashMap<T> available;
	boolean hasAtLeast(T input, int minimum) { throw new UnsupportedOperationException(); }
	void consume(T input, int count) { throw new UnsupportedOperationException(); }
	void addInput(T input, int count) { throw new UnsupportedOperationException(); }
	public boolean match(List<? extends RecipeMatcher.RawIngredient<T>> ingredients, int quantity, RecipeMatcher.ItemCallback<T> itemCallback) { throw new UnsupportedOperationException(); }
	public int countCrafts(List<? extends RecipeMatcher.RawIngredient<T>> ingredients, int max, RecipeMatcher.ItemCallback<T> itemCallback) { throw new UnsupportedOperationException(); }
	public void clear() { throw new UnsupportedOperationException(); }
	public void add(T input, int count) { throw new UnsupportedOperationException(); }
	List<T> createItemRequirementList(Iterable<? extends RecipeMatcher.RawIngredient<T>> ingredients) { throw new UnsupportedOperationException(); }
	private static <T>boolean anyAccept(Iterable<? extends RecipeMatcher.RawIngredient<T>> ingredients, T item) { throw new UnsupportedOperationException(); }
	public int getMaximumCrafts(List<? extends RecipeMatcher.RawIngredient<T>> ingredients) { throw new UnsupportedOperationException(); }
	public interface ItemCallback<T> {
		void accept(T item);
	}
	public interface RawIngredient<T> {
		boolean acceptsItem(T entry);
	}
	class Matcher {
		private List<? extends RecipeMatcher.RawIngredient<T>> ingredients;
		private int totalIngredients;
		private List<T> requiredItems;
		private int totalRequiredItems;
		private BitSet bits;
		private IntList ingredientItemLookup;
		public Matcher(List<? extends RecipeMatcher.RawIngredient<T>> ingredients) { throw new UnsupportedOperationException(); }
		private void initItemMatch() { throw new UnsupportedOperationException(); }
		public boolean match(int quantity, RecipeMatcher.ItemCallback<T> itemCallback) { throw new UnsupportedOperationException(); }
		private static boolean isItem(int index) { throw new UnsupportedOperationException(); }
		private IntList tryFindIngredientItemLookup(int min) { throw new UnsupportedOperationException(); }
		private IntList findIngredientItemLookup(int itemIndex) { throw new UnsupportedOperationException(); }
		private int getVisitedIngredientIndexOffset() { throw new UnsupportedOperationException(); }
		private int getVisitedIngredientIndexCount() { throw new UnsupportedOperationException(); }
		private int getVisitedItemIndexOffset() { throw new UnsupportedOperationException(); }
		private int getVisitedItemIndexCount() { throw new UnsupportedOperationException(); }
		private int getRequirementIndexOffset() { throw new UnsupportedOperationException(); }
		private int getRequirementIndexCount() { throw new UnsupportedOperationException(); }
		private int getItemMatchIndexOffset() { throw new UnsupportedOperationException(); }
		private int getItemMatchIndexCount() { throw new UnsupportedOperationException(); }
		private int getMissingIndexOffset() { throw new UnsupportedOperationException(); }
		private int getMissingIndexCount() { throw new UnsupportedOperationException(); }
		private boolean getRequirement(int ingredientId) { throw new UnsupportedOperationException(); }
		private void unfulfillRequirement(int ingredientId) { throw new UnsupportedOperationException(); }
		private int getRequirementIndex(int ingredientId) { throw new UnsupportedOperationException(); }
		private void clearRequirements() { throw new UnsupportedOperationException(); }
		private void setMatch(int itemIndex, int ingredientIndex) { throw new UnsupportedOperationException(); }
		private boolean matches(int itemIndex, int ingredientIndex) { throw new UnsupportedOperationException(); }
		private int getMatchIndex(int itemIndex, int ingredientIndex) { throw new UnsupportedOperationException(); }
		private boolean isMissing(int itemIndex, int ingredientIndex) { throw new UnsupportedOperationException(); }
		private void markMissing(int itemIndex, int ingredientIndex) { throw new UnsupportedOperationException(); }
		private void markNotMissing(int itemIndex, int ingredientIndex) { throw new UnsupportedOperationException(); }
		private int getMissingIndex(int itemIndex, int ingredientIndex) { throw new UnsupportedOperationException(); }
		private void markIngredientVisited(int index) { throw new UnsupportedOperationException(); }
		private boolean hasVisitedIngredient(int index) { throw new UnsupportedOperationException(); }
		private int getVisitedIngredientIndex(int index) { throw new UnsupportedOperationException(); }
		private void markItemVisited(int index) { throw new UnsupportedOperationException(); }
		private boolean isRequirementUnfulfilled(int index) { throw new UnsupportedOperationException(); }
		private int getVisitedItemIndex(int index) { throw new UnsupportedOperationException(); }
		private void clearVisited() { throw new UnsupportedOperationException(); }
		private void clear(int start, int count) { throw new UnsupportedOperationException(); }
		public int countCrafts(int max, RecipeMatcher.ItemCallback<T> itemCallback) { throw new UnsupportedOperationException(); }
		public Matcher() {}
	}
}
