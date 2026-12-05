package net.minecraft.screen;

import it.unimi.dsi.fastutil.objects.Object2IntMap.Entry;
import net.minecraft.block.Blocks;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.ItemEnchantmentsComponent;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.ExperienceOrbEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.CraftingResultInventory;
import net.minecraft.inventory.Inventory;
import net.minecraft.inventory.SimpleInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.EnchantmentTags;
import net.minecraft.screen.slot.Slot;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

public class GrindstoneScreenHandler extends ScreenHandler {
	public static int MAX_EXPERIENCE_COST;
	public static int INPUT_1_ID;
	public static int INPUT_2_ID;
	public static int OUTPUT_ID;
	private static int INVENTORY_START;
	private static int INVENTORY_END;
	private static int HOTBAR_START;
	private static int HOTBAR_END;
	private static int REPAIR_BONUS_PERCENT;
	private Inventory result;
	public Inventory input;
	private ScreenHandlerContext context;
	public GrindstoneScreenHandler(int syncId, PlayerInventory playerInventory) { throw new UnsupportedOperationException(); }
	public GrindstoneScreenHandler(int syncId, PlayerInventory playerInventory, ScreenHandlerContext context) { throw new UnsupportedOperationException(); }
	public void onContentChanged(Inventory inventory) { throw new UnsupportedOperationException(); }
	private void updateResult() { throw new UnsupportedOperationException(); }
	private ItemStack getOutputStack(ItemStack firstInput, ItemStack secondInput) { throw new UnsupportedOperationException(); }
	private ItemStack combineItems(ItemStack firstInput, ItemStack secondInput) { throw new UnsupportedOperationException(); }
	private void transferEnchantments(ItemStack target, ItemStack source) { throw new UnsupportedOperationException(); }
	private ItemStack grind(ItemStack item) { throw new UnsupportedOperationException(); }
	public void onClosed(PlayerEntity player) { throw new UnsupportedOperationException(); }
	public boolean canUse(PlayerEntity player) { throw new UnsupportedOperationException(); }
	public ItemStack quickMove(PlayerEntity player, int slot) { throw new UnsupportedOperationException(); }
	public GrindstoneScreenHandler() {}
}
