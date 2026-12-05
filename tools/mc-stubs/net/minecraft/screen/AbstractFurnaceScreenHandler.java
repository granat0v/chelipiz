package net.minecraft.screen;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.Inventory;
import net.minecraft.inventory.SimpleInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.recipe.*;
import net.minecraft.recipe.book.RecipeBookType;
import net.minecraft.recipe.input.SingleStackRecipeInput;
import net.minecraft.registry.RegistryKey;
import net.minecraft.screen.slot.FurnaceFuelSlot;
import net.minecraft.screen.slot.FurnaceOutputSlot;
import net.minecraft.screen.slot.Slot;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;
import java.util.List;

public abstract class AbstractFurnaceScreenHandler extends AbstractRecipeScreenHandler {
	public static int INGREDIENT_SLOT;
	public static int FUEL_SLOT;
	public static int RESULT_SLOT;
	public static int INVENTORY_START;
	public static int FURNACE_SLOT_COUNT;
	private static int INVENTORY_SLOT_COUNT;
	private static int INVENTORY_END;
	private static int HOTBAR_START;
	private static int HOTBAR_END;
	private static int PROP_FUEL_TIME;
	private static int PROP_FUEL_MAX;
	private static int PROP_COOK_PROGRESS;
	private static int PROP_COOK_TOTAL;
	private static int DEFAULT_FUEL_MAX;
	public Inventory inventory;
	private PropertyDelegate propertyDelegate;
	protected World world;
	private RecipeType<? extends AbstractCookingRecipe> recipeType;
	private RecipePropertySet recipePropertySet;
	private RecipeBookType category;
	public AbstractFurnaceScreenHandler(ScreenHandlerType<?> type, RecipeType<? extends AbstractCookingRecipe> recipeType, RegistryKey<RecipePropertySet> recipePropertySetKey, RecipeBookType category, int syncId, PlayerInventory playerInventory) { throw new UnsupportedOperationException(); }
	public AbstractFurnaceScreenHandler(ScreenHandlerType<?> type, RecipeType<? extends AbstractCookingRecipe> recipeType, RegistryKey<RecipePropertySet> recipePropertySetKey, RecipeBookType category, int syncId, PlayerInventory playerInventory, Inventory inventory, PropertyDelegate propertyDelegate) { throw new UnsupportedOperationException(); }
	public void populateRecipeFinder(RecipeFinder finder) { throw new UnsupportedOperationException(); }
	public Slot getOutputSlot() { throw new UnsupportedOperationException(); }
	public boolean canUse(PlayerEntity player) { throw new UnsupportedOperationException(); }
	public ItemStack quickMove(PlayerEntity player, int slot) { throw new UnsupportedOperationException(); }
	protected boolean isSmeltable(ItemStack stack) { throw new UnsupportedOperationException(); }
	public boolean isFuel(ItemStack item) { throw new UnsupportedOperationException(); }
	public float getCookProgress() { throw new UnsupportedOperationException(); }
	public float getFuelProgress() { throw new UnsupportedOperationException(); }
	public boolean isBurning() { throw new UnsupportedOperationException(); }
	public RecipeBookType getCategory() { throw new UnsupportedOperationException(); }
	public PostFillAction fillInputSlots(boolean craftAll, boolean creative, RecipeEntry<?> recipe, ServerWorld world, PlayerInventory inventory) { throw new UnsupportedOperationException(); }
	public AbstractFurnaceScreenHandler() {}
}
