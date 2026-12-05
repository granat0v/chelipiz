package net.minecraft.screen;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.CraftingInventory;
import net.minecraft.inventory.CraftingResultInventory;
import net.minecraft.inventory.RecipeInputInventory;
import net.minecraft.recipe.CraftingRecipe;
import net.minecraft.recipe.InputSlotFiller;
import net.minecraft.recipe.RecipeEntry;
import net.minecraft.recipe.RecipeFinder;
import net.minecraft.screen.slot.CraftingResultSlot;
import net.minecraft.screen.slot.Slot;
import net.minecraft.server.world.ServerWorld;
import java.util.List;

public abstract class AbstractCraftingScreenHandler extends AbstractRecipeScreenHandler {
	private int width;
	private int height;
	protected RecipeInputInventory craftingInventory;
	protected CraftingResultInventory craftingResultInventory;
	public AbstractCraftingScreenHandler(ScreenHandlerType<?> type, int syncId, int width, int height) { throw new UnsupportedOperationException(); }
	protected Slot addResultSlot(PlayerEntity player, int x, int y) { throw new UnsupportedOperationException(); }
	protected void addInputSlots(int x, int y) { throw new UnsupportedOperationException(); }
	public PostFillAction fillInputSlots(boolean craftAll, boolean creative, RecipeEntry<?> recipe, ServerWorld world, PlayerInventory inventory) { throw new UnsupportedOperationException(); }
	protected void onInputSlotFillStart() { throw new UnsupportedOperationException(); }
	protected void onInputSlotFillFinish(ServerWorld world, RecipeEntry<CraftingRecipe> recipe) { throw new UnsupportedOperationException(); }
	public abstract Slot getOutputSlot();
	public abstract List<Slot> getInputSlots();
	public int getWidth() { throw new UnsupportedOperationException(); }
	public int getHeight() { throw new UnsupportedOperationException(); }
	protected abstract PlayerEntity getPlayer();
	public void populateRecipeFinder(RecipeFinder finder) { throw new UnsupportedOperationException(); }
	public AbstractCraftingScreenHandler() {}
}
