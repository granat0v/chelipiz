package net.minecraft.screen;

import net.minecraft.advancement.criterion.Criteria;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.PotionContentsComponent;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.Inventory;
import net.minecraft.inventory.SimpleInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.potion.Potion;
import net.minecraft.recipe.BrewingRecipeRegistry;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.screen.slot.Slot;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.Identifier;
import java.util.Optional;

public class BrewingStandScreenHandler extends ScreenHandler {
	static Identifier EMPTY_BREWING_FUEL_SLOT_TEXTURE;
	static Identifier EMPTY_POTION_SLOT_TEXTURE;
	private static int FIRST_POTION_SLOT;
	private static int LAST_POTION_SLOT;
	private static int INGREDIENT_SLOT;
	private static int FUEL_SLOT;
	private static int INVENTORY_SIZE;
	private static int PROPERTY_COUNT;
	private static int INVENTORY_START;
	private static int INVENTORY_END;
	private static int HOTBAR_START;
	private static int HOTBAR_END;
	private static int PROP_BREW_TIME;
	private static int PROP_FUEL;
	private Inventory inventory;
	private PropertyDelegate propertyDelegate;
	private Slot ingredientSlot;
	public BrewingStandScreenHandler(int syncId, PlayerInventory playerInventory) { throw new UnsupportedOperationException(); }
	public BrewingStandScreenHandler(int syncId, PlayerInventory playerInventory, Inventory inventory, PropertyDelegate propertyDelegate) { throw new UnsupportedOperationException(); }
	public boolean canUse(PlayerEntity player) { throw new UnsupportedOperationException(); }
	public ItemStack quickMove(PlayerEntity player, int slot) { throw new UnsupportedOperationException(); }
	public int getFuel() { throw new UnsupportedOperationException(); }
	public int getBrewTime() { throw new UnsupportedOperationException(); }
	static class FuelSlot extends Slot {
		public FuelSlot(Inventory inventory, int index, int x, int y) { throw new UnsupportedOperationException(); }
		public boolean canInsert(ItemStack stack) { throw new UnsupportedOperationException(); }
		public static boolean matches(ItemStack stack) { throw new UnsupportedOperationException(); }
		public Identifier getBackgroundSprite() { throw new UnsupportedOperationException(); }
		public FuelSlot() {}
	}
	static class IngredientSlot extends Slot {
		private BrewingRecipeRegistry brewingRegistry;
		public IngredientSlot(BrewingRecipeRegistry brewingRegistry, Inventory inventory, int index, int x, int y) { throw new UnsupportedOperationException(); }
		public boolean canInsert(ItemStack stack) { throw new UnsupportedOperationException(); }
		public IngredientSlot() {}
	}
	static class PotionSlot extends Slot {
		public PotionSlot(Inventory inventory, int index, int x, int y) { throw new UnsupportedOperationException(); }
		public boolean canInsert(ItemStack stack) { throw new UnsupportedOperationException(); }
		public int getMaxItemCount() { throw new UnsupportedOperationException(); }
		public void onTakeItem(PlayerEntity player, ItemStack stack) { throw new UnsupportedOperationException(); }
		public static boolean matches(ItemStack stack) { throw new UnsupportedOperationException(); }
		public Identifier getBackgroundSprite() { throw new UnsupportedOperationException(); }
		public PotionSlot() {}
	}
	public BrewingStandScreenHandler() {}
}
