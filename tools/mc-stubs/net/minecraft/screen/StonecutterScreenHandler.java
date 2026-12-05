package net.minecraft.screen;

import net.minecraft.block.Blocks;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.CraftingResultInventory;
import net.minecraft.inventory.Inventory;
import net.minecraft.inventory.SimpleInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.recipe.RecipeEntry;
import net.minecraft.recipe.StonecuttingRecipe;
import net.minecraft.recipe.display.CuttingRecipeDisplay;
import net.minecraft.recipe.input.SingleStackRecipeInput;
import net.minecraft.screen.slot.Slot;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.world.World;
import java.util.List;
import java.util.Optional;

public class StonecutterScreenHandler extends ScreenHandler {
	public static int INPUT_ID;
	public static int OUTPUT_ID;
	private static int INVENTORY_START;
	private static int INVENTORY_END;
	private static int OUTPUT_START;
	private static int OUTPUT_END;
	private static int INPUT_SLOT_X;
	private static int INPUT_SLOT_Y;
	private static int OUTPUT_SLOT_X;
	private static int OUTPUT_SLOT_Y;
	private static int PLAYER_SLOTS_X;
	private static int PLAYER_SLOTS_Y;
	private static int NO_RECIPE_SELECTED;
	private ScreenHandlerContext context;
	public Property selectedRecipe;
	private World world;
	private CuttingRecipeDisplay.Grouping<StonecuttingRecipe> availableRecipes;
	private ItemStack inputStack;
	public long lastTakeTime;
	public Slot inputSlot;
	public Slot outputSlot;
	public Runnable contentsChangedListener;
	public Inventory input;
	public CraftingResultInventory output;
	public StonecutterScreenHandler(int syncId, PlayerInventory playerInventory) { throw new UnsupportedOperationException(); }
	public StonecutterScreenHandler(int syncId, PlayerInventory playerInventory, ScreenHandlerContext context) { throw new UnsupportedOperationException(); }
	public int getSelectedRecipe() { throw new UnsupportedOperationException(); }
	public CuttingRecipeDisplay.Grouping<StonecuttingRecipe> getAvailableRecipes() { throw new UnsupportedOperationException(); }
	public int getAvailableRecipeCount() { throw new UnsupportedOperationException(); }
	public boolean canCraft() { throw new UnsupportedOperationException(); }
	public boolean canUse(PlayerEntity player) { throw new UnsupportedOperationException(); }
	public boolean onButtonClick(PlayerEntity player, int id) { throw new UnsupportedOperationException(); }
	public void onContentChanged(Inventory inventory) { throw new UnsupportedOperationException(); }
	void populateResult(int selectedId) { throw new UnsupportedOperationException(); }
	public ScreenHandlerType<?> getType() { throw new UnsupportedOperationException(); }
	public void setContentsChangedListener(Runnable contentsChangedListener) { throw new UnsupportedOperationException(); }
	public boolean canInsertIntoSlot(ItemStack stack, Slot slot) { throw new UnsupportedOperationException(); }
	public ItemStack quickMove(PlayerEntity player, int slot) { throw new UnsupportedOperationException(); }
	public void onClosed(PlayerEntity player) { throw new UnsupportedOperationException(); }
	private void updateInput(ItemStack stack) { throw new UnsupportedOperationException(); }
	private boolean isInBounds(int id) { throw new UnsupportedOperationException(); }
	public StonecutterScreenHandler() {}
}
