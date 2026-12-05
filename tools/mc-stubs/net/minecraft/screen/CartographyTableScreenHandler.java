package net.minecraft.screen;

import net.minecraft.block.Blocks;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.MapPostProcessingComponent;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.CraftingResultInventory;
import net.minecraft.inventory.Inventory;
import net.minecraft.inventory.SimpleInventory;
import net.minecraft.item.FilledMapItem;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.item.map.MapState;
import net.minecraft.screen.slot.Slot;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;

public class CartographyTableScreenHandler extends ScreenHandler {
	public static int MAP_SLOT_INDEX;
	public static int MATERIAL_SLOT_INDEX;
	public static int RESULT_SLOT_INDEX;
	private static int INVENTORY_START;
	private static int INVENTORY_END;
	private static int HOTBAR_START;
	private static int HOTBAR_END;
	private ScreenHandlerContext context;
	public long lastTakeResultTime;
	public Inventory inventory;
	private CraftingResultInventory resultInventory;
	public CartographyTableScreenHandler(int syncId, PlayerInventory inventory) { throw new UnsupportedOperationException(); }
	public CartographyTableScreenHandler(int syncId, PlayerInventory inventory, ScreenHandlerContext context) { throw new UnsupportedOperationException(); }
	public boolean canUse(PlayerEntity player) { throw new UnsupportedOperationException(); }
	public void onContentChanged(Inventory inventory) { throw new UnsupportedOperationException(); }
	private void updateResult(ItemStack map, ItemStack material, ItemStack oldResult) { throw new UnsupportedOperationException(); }
	public boolean canInsertIntoSlot(ItemStack stack, Slot slot) { throw new UnsupportedOperationException(); }
	public ItemStack quickMove(PlayerEntity player, int slot) { throw new UnsupportedOperationException(); }
	public void onClosed(PlayerEntity player) { throw new UnsupportedOperationException(); }
	public CartographyTableScreenHandler() {}
}
