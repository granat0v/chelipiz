package net.minecraft.block.entity;

import net.minecraft.block.BlockState;
import net.minecraft.block.BrewingStandBlock;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.Inventories;
import net.minecraft.inventory.SidedInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.recipe.BrewingRecipeRegistry;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.screen.BrewingStandScreenHandler;
import net.minecraft.screen.PropertyDelegate;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.text.Text;
import net.minecraft.util.ItemScatterer;
import net.minecraft.util.collection.DefaultedList;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.World;
import org.jspecify.annotations.Nullable;
import java.util.Arrays;

public class BrewingStandBlockEntity extends LockableContainerBlockEntity implements SidedInventory {
	private static int INPUT_SLOT_INDEX;
	private static int FUEL_SLOT_INDEX;
	private static int[] TOP_SLOTS;
	private static int[] BOTTOM_SLOTS;
	private static int[] SIDE_SLOTS;
	public static int MAX_FUEL_USES;
	public static int BREW_TIME_PROPERTY_INDEX;
	public static int FUEL_PROPERTY_INDEX;
	public static int PROPERTY_COUNT;
	private static short DEFAULT_BREW_TIME;
	private static byte DEFAULT_FUEL;
	private static Text CONTAINER_NAME_TEXT;
	private DefaultedList<ItemStack> inventory;
	public int brewTime;
	private boolean[] slotsEmptyLastTick;
	private Item itemBrewing;
	public int fuel;
	protected PropertyDelegate propertyDelegate;
	public BrewingStandBlockEntity(BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	protected Text getContainerName() { throw new UnsupportedOperationException(); }
	public int size() { throw new UnsupportedOperationException(); }
	protected DefaultedList<ItemStack> getHeldStacks() { throw new UnsupportedOperationException(); }
	protected void setHeldStacks(DefaultedList<ItemStack> inventory) { throw new UnsupportedOperationException(); }
	public static void tick(World world, BlockPos pos, BlockState state, BrewingStandBlockEntity blockEntity) { throw new UnsupportedOperationException(); }
	private static int BOTTLE_SLOT_COUNT;
	private static int BREW_TOTAL_TICKS;
	private boolean[] getSlotsEmpty() { throw new UnsupportedOperationException(); }
	private static boolean canCraft(BrewingRecipeRegistry registry, DefaultedList<ItemStack> slots) { throw new UnsupportedOperationException(); }
	private static void craft(World world, BlockPos pos, DefaultedList<ItemStack> slots) { throw new UnsupportedOperationException(); }
	protected void readData(ReadView view) { throw new UnsupportedOperationException(); }
	protected void writeData(WriteView view) { throw new UnsupportedOperationException(); }
	public boolean isValid(int slot, ItemStack stack) { throw new UnsupportedOperationException(); }
	public int[] getAvailableSlots(Direction side) { throw new UnsupportedOperationException(); }
	public boolean canInsert(int slot, ItemStack stack, Direction dir) { throw new UnsupportedOperationException(); }
	public boolean canExtract(int slot, ItemStack stack, Direction dir) { throw new UnsupportedOperationException(); }
	protected ScreenHandler createScreenHandler(int syncId, PlayerInventory playerInventory) { throw new UnsupportedOperationException(); }
	public BrewingStandBlockEntity() {}
}
