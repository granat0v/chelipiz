package net.minecraft.screen;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.inventory.Inventory;
import net.minecraft.inventory.SimpleInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.slot.Slot;

public class LecternScreenHandler extends ScreenHandler {
	private static int INVENTORY_SIZE;
	private static int PROPERTY_COUNT;
	private static int BOOK_SLOT_INDEX;
	private static int PAGE_PROPERTY_INDEX;
	public static int PREVIOUS_PAGE_BUTTON_ID;
	public static int NEXT_PAGE_BUTTON_ID;
	public static int TAKE_BOOK_BUTTON_ID;
	public static int BASE_JUMP_TO_PAGE_BUTTON_ID;
	private Inventory inventory;
	private PropertyDelegate propertyDelegate;
	public LecternScreenHandler(int syncId) { throw new UnsupportedOperationException(); }
	public LecternScreenHandler(int syncId, Inventory inventory, PropertyDelegate propertyDelegate) { throw new UnsupportedOperationException(); }
	public boolean onButtonClick(PlayerEntity player, int id) { throw new UnsupportedOperationException(); }
	public ItemStack quickMove(PlayerEntity player, int slot) { throw new UnsupportedOperationException(); }
	public void setProperty(int id, int value) { throw new UnsupportedOperationException(); }
	public boolean canUse(PlayerEntity player) { throw new UnsupportedOperationException(); }
	public ItemStack getBookItem() { throw new UnsupportedOperationException(); }
	public int getPage() { throw new UnsupportedOperationException(); }
	public LecternScreenHandler() {}
}
