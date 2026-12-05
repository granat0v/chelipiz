package net.minecraft.screen;

import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.Inventory;
import net.minecraft.item.ItemStack;
import net.minecraft.recipe.*;
import net.minecraft.recipe.input.SmithingRecipeInput;
import net.minecraft.screen.slot.ForgingSlotsManager;
import net.minecraft.screen.slot.Slot;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.world.World;
import java.util.List;
import java.util.Optional;

public class SmithingScreenHandler extends ForgingScreenHandler {
	public static int TEMPLATE_ID;
	public static int EQUIPMENT_ID;
	public static int MATERIAL_ID;
	public static int OUTPUT_ID;
	public static int TEMPLATE_X;
	public static int EQUIPMENT_X;
	public static int MATERIAL_X;
	private static int OUTPUT_X;
	public static int SLOT_Y;
	private static int INVALID_RECIPE_FALSE;
	private static int INVALID_RECIPE_TRUE;
	private World world;
	private RecipePropertySet basePropertySet;
	private RecipePropertySet templatePropertySet;
	private RecipePropertySet additionPropertySet;
	private Property invalidRecipe;
	public SmithingScreenHandler(int syncId, PlayerInventory playerInventory) { throw new UnsupportedOperationException(); }
	public SmithingScreenHandler(int syncId, PlayerInventory playerInventory, ScreenHandlerContext context) { throw new UnsupportedOperationException(); }
	public SmithingScreenHandler(int syncId, PlayerInventory playerInventory, ScreenHandlerContext context, World world) { throw new UnsupportedOperationException(); }
	private static ForgingSlotsManager createForgingSlotsManager(RecipeManager recipeManager) { throw new UnsupportedOperationException(); }
	protected boolean canUse(BlockState state) { throw new UnsupportedOperationException(); }
	protected void onTakeOutput(PlayerEntity player, ItemStack stack) { throw new UnsupportedOperationException(); }
	public void onContentChanged(Inventory inventory) { throw new UnsupportedOperationException(); }
	public void updateResult() { throw new UnsupportedOperationException(); }
	public boolean canInsertIntoSlot(ItemStack stack, Slot slot) { throw new UnsupportedOperationException(); }
	public boolean isValidIngredient(ItemStack stack) { throw new UnsupportedOperationException(); }
	public boolean hasInvalidRecipe() { throw new UnsupportedOperationException(); }
	private List<ItemStack> getInputStacks() { throw new UnsupportedOperationException(); }
	private SmithingRecipeInput createRecipeInput() { throw new UnsupportedOperationException(); }
	private void decrementStack(int slot) { throw new UnsupportedOperationException(); }
	public SmithingScreenHandler() {}
}
