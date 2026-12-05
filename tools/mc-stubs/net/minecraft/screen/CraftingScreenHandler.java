package net.minecraft.screen;

import net.minecraft.block.Blocks;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.CraftingResultInventory;
import net.minecraft.inventory.Inventory;
import net.minecraft.inventory.RecipeInputInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.network.packet.s2c.play.ScreenHandlerSlotUpdateS2CPacket;
import net.minecraft.recipe.CraftingRecipe;
import net.minecraft.recipe.RecipeEntry;
import net.minecraft.recipe.RecipeType;
import net.minecraft.recipe.book.RecipeBookType;
import net.minecraft.recipe.input.CraftingRecipeInput;
import net.minecraft.screen.slot.Slot;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import org.jspecify.annotations.Nullable;
import java.util.List;
import java.util.Optional;

public class CraftingScreenHandler extends AbstractCraftingScreenHandler {
	private static int CRAFTING_GRID_WIDTH;
	private static int CRAFTING_GRID_HEIGHT;
	public static int RESULT_ID;
	private static int INPUT_START;
	private static int CRAFTING_GRID_SIZE;
	private static int INPUT_END;
	private static int INVENTORY_START;
	private static int INVENTORY_END;
	private static int HOTBAR_START;
	private static int HOTBAR_END;
	private ScreenHandlerContext context;
	private PlayerEntity player;
	private boolean filling;
	public CraftingScreenHandler(int syncId, PlayerInventory playerInventory) { throw new UnsupportedOperationException(); }
	public CraftingScreenHandler(int syncId, PlayerInventory playerInventory, ScreenHandlerContext context) { throw new UnsupportedOperationException(); }
	protected static void updateResult(ScreenHandler handler, ServerWorld world, PlayerEntity player, RecipeInputInventory craftingInventory, CraftingResultInventory resultInventory, RecipeEntry<CraftingRecipe> recipe) { throw new UnsupportedOperationException(); }
	public void onContentChanged(Inventory inventory) { throw new UnsupportedOperationException(); }
	public void onInputSlotFillStart() { throw new UnsupportedOperationException(); }
	public void onInputSlotFillFinish(ServerWorld world, RecipeEntry<CraftingRecipe> recipe) { throw new UnsupportedOperationException(); }
	public void onClosed(PlayerEntity player) { throw new UnsupportedOperationException(); }
	public boolean canUse(PlayerEntity player) { throw new UnsupportedOperationException(); }
	public ItemStack quickMove(PlayerEntity player, int slot) { throw new UnsupportedOperationException(); }
	public boolean canInsertIntoSlot(ItemStack stack, Slot slot) { throw new UnsupportedOperationException(); }
	public Slot getOutputSlot() { throw new UnsupportedOperationException(); }
	public List<Slot> getInputSlots() { throw new UnsupportedOperationException(); }
	public RecipeBookType getCategory() { throw new UnsupportedOperationException(); }
	protected PlayerEntity getPlayer() { throw new UnsupportedOperationException(); }
	public CraftingScreenHandler() {}
}
