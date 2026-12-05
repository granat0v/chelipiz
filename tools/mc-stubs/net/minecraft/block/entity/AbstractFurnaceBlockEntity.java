package net.minecraft.block.entity;

import com.google.common.collect.Lists;
import com.mojang.serialization.Codec;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import it.unimi.dsi.fastutil.objects.Reference2IntMap.Entry;
import it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap;
import net.minecraft.block.AbstractFurnaceBlock;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.entity.ExperienceOrbEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.inventory.Inventories;
import net.minecraft.inventory.SidedInventory;
import net.minecraft.item.FuelRegistry;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.recipe.*;
import net.minecraft.recipe.input.SingleStackRecipeInput;
import net.minecraft.registry.DynamicRegistryManager;
import net.minecraft.registry.RegistryKey;
import net.minecraft.screen.PropertyDelegate;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.collection.DefaultedList;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import org.jspecify.annotations.Nullable;
import java.util.List;
import java.util.Map;

public abstract class AbstractFurnaceBlockEntity extends LockableContainerBlockEntity implements SidedInventory, RecipeUnlocker, RecipeInputProvider {
	protected static int INPUT_SLOT_INDEX;
	protected static int FUEL_SLOT_INDEX;
	protected static int OUTPUT_SLOT_INDEX;
	public static int BURN_TIME_PROPERTY_INDEX;
	private static int[] TOP_SLOTS;
	private static int[] BOTTOM_SLOTS;
	private static int[] SIDE_SLOTS;
	public static int FUEL_TIME_PROPERTY_INDEX;
	public static int COOK_TIME_PROPERTY_INDEX;
	public static int COOK_TIME_TOTAL_PROPERTY_INDEX;
	public static int PROPERTY_COUNT;
	public static int DEFAULT_COOK_TIME;
	private static Codec<Map<RegistryKey<Recipe<?>>, Integer>> CODEC;
	private static short DEFAULT_LIT_TIME_REMAINING;
	private static short DEFAULT_LIT_TOTAL_TIME;
	private static short DEFAULT_COOKING_TIME_SPENT;
	private static short DEFAULT_COOKING_TOTAL_TIME;
	protected DefaultedList<ItemStack> inventory;
	public int litTimeRemaining;
	public int litTotalTime;
	public int cookingTimeSpent;
	public int cookingTotalTime;
	protected PropertyDelegate propertyDelegate;
	private Reference2IntOpenHashMap<RegistryKey<Recipe<?>>> recipesUsed;
	private ServerRecipeManager.MatchGetter<SingleStackRecipeInput, ? extends AbstractCookingRecipe> matchGetter;
	public AbstractFurnaceBlockEntity(BlockEntityType<?> blockEntityType, BlockPos pos, BlockState state, RecipeType<? extends AbstractCookingRecipe> recipeType) { throw new UnsupportedOperationException(); }
	private boolean isBurning() { throw new UnsupportedOperationException(); }
	protected void readData(ReadView view) { throw new UnsupportedOperationException(); }
	protected void writeData(WriteView view) { throw new UnsupportedOperationException(); }
	public static void tick(ServerWorld world, BlockPos pos, BlockState state, AbstractFurnaceBlockEntity blockEntity) { throw new UnsupportedOperationException(); }
	private static boolean canAcceptRecipeOutput(DynamicRegistryManager registryManager, RecipeEntry<? extends AbstractCookingRecipe> recipe, SingleStackRecipeInput input, DefaultedList<ItemStack> inventory, int maxCount) { throw new UnsupportedOperationException(); }
	private static boolean craftRecipe(DynamicRegistryManager registryManager, RecipeEntry<? extends AbstractCookingRecipe> recipe, SingleStackRecipeInput input, DefaultedList<ItemStack> inventory, int maxCount) { throw new UnsupportedOperationException(); }
	protected int getFuelTime(FuelRegistry fuelRegistry, ItemStack stack) { throw new UnsupportedOperationException(); }
	private static int getCookTime(ServerWorld world, AbstractFurnaceBlockEntity furnace) { throw new UnsupportedOperationException(); }
	public int[] getAvailableSlots(Direction side) { throw new UnsupportedOperationException(); }
	public boolean canInsert(int slot, ItemStack stack, Direction dir) { throw new UnsupportedOperationException(); }
	public boolean canExtract(int slot, ItemStack stack, Direction dir) { throw new UnsupportedOperationException(); }
	public int size() { throw new UnsupportedOperationException(); }
	protected DefaultedList<ItemStack> getHeldStacks() { throw new UnsupportedOperationException(); }
	protected void setHeldStacks(DefaultedList<ItemStack> inventory) { throw new UnsupportedOperationException(); }
	public void setStack(int slot, ItemStack stack) { throw new UnsupportedOperationException(); }
	public boolean isValid(int slot, ItemStack stack) { throw new UnsupportedOperationException(); }
	public void setLastRecipe(RecipeEntry<?> recipe) { throw new UnsupportedOperationException(); }
	public RecipeEntry<?> getLastRecipe() { throw new UnsupportedOperationException(); }
	public void unlockLastRecipe(PlayerEntity player, List<ItemStack> ingredients) { throw new UnsupportedOperationException(); }
	public void dropExperienceForRecipesUsed(ServerPlayerEntity player) { throw new UnsupportedOperationException(); }
	public List<RecipeEntry<?>> getRecipesUsedAndDropExperience(ServerWorld world, Vec3d pos) { throw new UnsupportedOperationException(); }
	private static void dropExperience(ServerWorld world, Vec3d pos, int multiplier, float experience) { throw new UnsupportedOperationException(); }
	public void provideRecipeInputs(RecipeFinder finder) { throw new UnsupportedOperationException(); }
	public void onBlockReplaced(BlockPos pos, BlockState oldState) { throw new UnsupportedOperationException(); }
	public AbstractFurnaceBlockEntity() {}
}
