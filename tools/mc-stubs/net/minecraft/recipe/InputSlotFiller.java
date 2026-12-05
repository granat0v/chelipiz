package net.minecraft.recipe;

import com.google.common.collect.Lists;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.recipe.input.RecipeInput;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.screen.AbstractRecipeScreenHandler;
import net.minecraft.screen.slot.Slot;
import java.util.ArrayList;
import java.util.List;

public class InputSlotFiller<R> {
	private static int NO_SLOT;
	private PlayerInventory inventory;
	private InputSlotFiller.Handler<R> handler;
	private boolean craftAll;
	private int width;
	private int height;
	private List<Slot> inputSlots;
	private List<Slot> slotsToReturn;
	public static <I extends RecipeInput, R extends Recipe<I>>AbstractRecipeScreenHandler.PostFillAction fill(InputSlotFiller.Handler<R> handler, int width, int height, List<Slot> inputSlots, List<Slot> slotsToReturn, PlayerInventory inventory, RecipeEntry<R> recipe, boolean craftAll, boolean creative) { throw new UnsupportedOperationException(); }
	public InputSlotFiller(InputSlotFiller.Handler<R> handler, PlayerInventory inventory, boolean craftAll, int width, int height, List<Slot> inputSlots, List<Slot> slotsToReturn) { throw new UnsupportedOperationException(); }
	private AbstractRecipeScreenHandler.PostFillAction tryFill(RecipeEntry<R> recipe, RecipeFinder finder) { throw new UnsupportedOperationException(); }
	private void returnInputs() { throw new UnsupportedOperationException(); }
	private void fill(RecipeEntry<R> recipe, RecipeFinder finder) { throw new UnsupportedOperationException(); }
	private static int clampToMaxCount(int count, List<RegistryEntry<Item>> entries) { throw new UnsupportedOperationException(); }
	private int calculateCraftAmount(int maxCrafts, boolean alreadyMatches) { throw new UnsupportedOperationException(); }
	private int fillInputSlot(Slot slot, RegistryEntry<Item> item, int count) { throw new UnsupportedOperationException(); }
	private boolean canReturnInputs() { throw new UnsupportedOperationException(); }
	private int getFreeInventorySlots() { throw new UnsupportedOperationException(); }
	public interface Handler<T> {
		void populateRecipeFinder(RecipeFinder finder);
		void clear();
		boolean matches(RecipeEntry<T> entry);
	}
	public InputSlotFiller() {}
}
