package net.minecraft.screen;

import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.Inventory;
import net.minecraft.inventory.RecipeInputInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.recipe.book.RecipeBookType;
import net.minecraft.screen.slot.ArmorSlot;
import net.minecraft.screen.slot.Slot;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.Identifier;
import java.util.List;
import java.util.Map;

public class PlayerScreenHandler extends AbstractCraftingScreenHandler {
	public static int CRAFTING_GRID_RESULT_SLOT;
	public static int CRAFTING_RESULT_ID;
	private static int CRAFTING_GRID_WIDTH;
	private static int CRAFTING_GRID_HEIGHT;
	public static int CRAFTING_INPUT_START;
	public static int CRAFTING_INPUT_COUNT;
	public static int CRAFTING_INPUT_END;
	public static int EQUIPMENT_START;
	public static int EQUIPMENT_COUNT;
	public static int EQUIPMENT_END;
	public static int INVENTORY_START;
	public static int INVENTORY_END;
	public static int HOTBAR_START;
	public static int HOTBAR_END;
	public static int OFFHAND_ID;
	private static int OFFHAND_SLOT_BOUND;
	private static int ARMOR_SLOT_GUI_INDEX;
	private static int ARMOR_SLOT_X;
	private static int ARMOR_SLOT_Y_START;
	private static int ARMOR_SLOT_STEP;
	private static int RESULT_SLOT_X;
	private static int RESULT_SLOT_Y;
	private static int INPUT_SLOTS_X;
	private static int INPUT_SLOTS_Y;
	private static int PLAYER_SLOTS_X;
	private static int PLAYER_SLOTS_Y;
	private static int OFFHAND_SLOT_X;
	private static int OFFHAND_SLOT_Y;
	private static int OFFHAND_INVENTORY_INDEX;
	public static Identifier EMPTY_HELMET_SLOT_TEXTURE;
	public static Identifier EMPTY_CHESTPLATE_SLOT_TEXTURE;
	public static Identifier EMPTY_LEGGINGS_SLOT_TEXTURE;
	public static Identifier EMPTY_BOOTS_SLOT_TEXTURE;
	public static Identifier EMPTY_OFF_HAND_SLOT_TEXTURE;
	private static Map<EquipmentSlot, Identifier> EMPTY_ARMOR_SLOT_TEXTURES;
	private static EquipmentSlot[] EQUIPMENT_SLOT_ORDER;
	public boolean onServer;
	private PlayerEntity owner;
	public PlayerScreenHandler(PlayerInventory inventory, boolean onServer, PlayerEntity owner) { throw new UnsupportedOperationException(); }
	public static boolean isInHotbar(int slot) { throw new UnsupportedOperationException(); }
	public void onContentChanged(Inventory inventory) { throw new UnsupportedOperationException(); }
	public void onClosed(PlayerEntity player) { throw new UnsupportedOperationException(); }
	public boolean canUse(PlayerEntity player) { throw new UnsupportedOperationException(); }
	public ItemStack quickMove(PlayerEntity player, int slot) { throw new UnsupportedOperationException(); }
	public boolean canInsertIntoSlot(ItemStack stack, Slot slot) { throw new UnsupportedOperationException(); }
	public Slot getOutputSlot() { throw new UnsupportedOperationException(); }
	public List<Slot> getInputSlots() { throw new UnsupportedOperationException(); }
	public RecipeInputInventory getCraftingInput() { throw new UnsupportedOperationException(); }
	public RecipeBookType getCategory() { throw new UnsupportedOperationException(); }
	protected PlayerEntity getPlayer() { throw new UnsupportedOperationException(); }
	public PlayerScreenHandler() {}
}
