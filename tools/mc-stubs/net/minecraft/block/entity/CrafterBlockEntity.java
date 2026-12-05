package net.minecraft.block.entity;

import com.google.common.annotations.VisibleForTesting;
import it.unimi.dsi.fastutil.ints.IntArrayList;
import it.unimi.dsi.fastutil.ints.IntList;
import net.minecraft.block.BlockState;
import net.minecraft.block.CrafterBlock;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.Inventories;
import net.minecraft.inventory.Inventory;
import net.minecraft.inventory.RecipeInputInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.recipe.RecipeFinder;
import net.minecraft.screen.CrafterScreenHandler;
import net.minecraft.screen.PropertyDelegate;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.text.Text;
import net.minecraft.util.collection.DefaultedList;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class CrafterBlockEntity extends LootableContainerBlockEntity implements RecipeInputInventory {
	public static int GRID_WIDTH;
	public static int GRID_HEIGHT;
	public static int GRID_SIZE;
	public static int SLOT_DISABLED;
	public static int SLOT_ENABLED;
	public static int TRIGGERED_PROPERTY;
	public static int PROPERTIES_COUNT;
	private static Text CONTAINER_NAME_TEXT;
	private DefaultedList<ItemStack> inputStacks;
	private int craftingTicksRemaining;
	protected PropertyDelegate propertyDelegate;
	public CrafterBlockEntity(BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	protected Text getContainerName() { throw new UnsupportedOperationException(); }
	protected ScreenHandler createScreenHandler(int syncId, PlayerInventory playerInventory) { throw new UnsupportedOperationException(); }
	public void setSlotEnabled(int slot, boolean enabled) { throw new UnsupportedOperationException(); }
	public boolean isSlotDisabled(int slot) { throw new UnsupportedOperationException(); }
	public boolean isValid(int slot, ItemStack stack) { throw new UnsupportedOperationException(); }
	private boolean betterSlotExists(int count, ItemStack stack, int slot) { throw new UnsupportedOperationException(); }
	protected void readData(ReadView view) { throw new UnsupportedOperationException(); }
	protected void writeData(WriteView view) { throw new UnsupportedOperationException(); }
	public int size() { throw new UnsupportedOperationException(); }
	public boolean isEmpty() { throw new UnsupportedOperationException(); }
	public ItemStack getStack(int slot) { throw new UnsupportedOperationException(); }
	public void setStack(int slot, ItemStack stack) { throw new UnsupportedOperationException(); }
	public boolean canPlayerUse(PlayerEntity player) { throw new UnsupportedOperationException(); }
	public DefaultedList<ItemStack> getHeldStacks() { throw new UnsupportedOperationException(); }
	protected void setHeldStacks(DefaultedList<ItemStack> inventory) { throw new UnsupportedOperationException(); }
	public int getWidth() { throw new UnsupportedOperationException(); }
	public int getHeight() { throw new UnsupportedOperationException(); }
	public void provideRecipeInputs(RecipeFinder finder) { throw new UnsupportedOperationException(); }
	private void putDisabledSlots(WriteView view) { throw new UnsupportedOperationException(); }
	private void putTriggered(WriteView view) { throw new UnsupportedOperationException(); }
	public void setTriggered(boolean triggered) { throw new UnsupportedOperationException(); }
	public boolean isTriggered() { throw new UnsupportedOperationException(); }
	public static void tickCrafting(World world, BlockPos pos, BlockState state, CrafterBlockEntity blockEntity) { throw new UnsupportedOperationException(); }
	public void setCraftingTicksRemaining(int craftingTicksRemaining) { throw new UnsupportedOperationException(); }
	public int getComparatorOutput() { throw new UnsupportedOperationException(); }
	private boolean canToggleSlot(int slot) { throw new UnsupportedOperationException(); }
	public CrafterBlockEntity() {}
}
