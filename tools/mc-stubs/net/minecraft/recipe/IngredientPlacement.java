package net.minecraft.recipe;

import it.unimi.dsi.fastutil.ints.IntArrayList;
import it.unimi.dsi.fastutil.ints.IntList;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class IngredientPlacement {
	public static int EMPTY_SLOT;
	public static IngredientPlacement NONE;
	private List<Ingredient> ingredients;
	private IntList placementSlots;
	public IngredientPlacement(List<Ingredient> ingredients, IntList placementSlots) { throw new UnsupportedOperationException(); }
	public static IngredientPlacement forSingleSlot(Ingredient ingredient) { throw new UnsupportedOperationException(); }
	public static IngredientPlacement forMultipleSlots(List<Optional<Ingredient>> ingredients) { throw new UnsupportedOperationException(); }
	public static IngredientPlacement forShapeless(List<Ingredient> ingredients) { throw new UnsupportedOperationException(); }
	public IntList getPlacementSlots() { throw new UnsupportedOperationException(); }
	public List<Ingredient> getIngredients() { throw new UnsupportedOperationException(); }
	public boolean hasNoPlacement() { throw new UnsupportedOperationException(); }
	public IngredientPlacement() {}
}
