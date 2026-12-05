package net.minecraft.screen;

import com.mojang.logging.LogUtils;
import it.unimi.dsi.fastutil.objects.Object2IntMap.Entry;
import net.minecraft.block.AnvilBlock;
import net.minecraft.block.BlockState;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.ItemEnchantmentsComponent;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.screen.slot.ForgingSlotsManager;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.StringHelper;
import net.minecraft.util.math.MathHelper;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;

public class AnvilScreenHandler extends ForgingScreenHandler {
	public static int INPUT_1_ID;
	public static int INPUT_2_ID;
	public static int OUTPUT_ID;
	private static Logger LOGGER;
	private static boolean DEBUG_COST;
	public static int MAX_NAME_LENGTH;
	private int repairItemUsage;
	private String newItemName;
	private Property levelCost;
	private boolean keepSecondSlot;
	private static int INPUT_1_SLOT;
	private static int INPUT_2_SLOT;
	private static int OUTPUT_SLOT;
	private static int INVENTORY_START;
	private static int INVENTORY_END;
	private static int HOTBAR_START;
	private static int HOTBAR_END;
	private static int INPUT_1_X;
	private static int INPUT_2_X;
	private static int OUTPUT_X;
	private static int SLOT_Y;
	public AnvilScreenHandler(int syncId, PlayerInventory inventory) { throw new UnsupportedOperationException(); }
	public AnvilScreenHandler(int syncId, PlayerInventory inventory, ScreenHandlerContext context) { throw new UnsupportedOperationException(); }
	private static ForgingSlotsManager getForgingSlotsManager() { throw new UnsupportedOperationException(); }
	protected boolean canUse(BlockState state) { throw new UnsupportedOperationException(); }
	protected boolean canTakeOutput(PlayerEntity player, boolean present) { throw new UnsupportedOperationException(); }
	protected void onTakeOutput(PlayerEntity player, ItemStack stack) { throw new UnsupportedOperationException(); }
	public void updateResult() { throw new UnsupportedOperationException(); }
	public static int getNextCost(int cost) { throw new UnsupportedOperationException(); }
	public boolean setNewItemName(String newItemName) { throw new UnsupportedOperationException(); }
	private static String sanitize(String name) { throw new UnsupportedOperationException(); }
	public int getLevelCost() { throw new UnsupportedOperationException(); }
	public AnvilScreenHandler() {}
}
