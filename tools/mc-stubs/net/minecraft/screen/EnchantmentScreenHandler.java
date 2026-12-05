package net.minecraft.screen;

import net.minecraft.advancement.criterion.Criteria;
import net.minecraft.block.Blocks;
import net.minecraft.block.EnchantingTableBlock;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.enchantment.EnchantmentLevelEntry;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.Inventory;
import net.minecraft.inventory.SimpleInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.DynamicRegistryManager;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.entry.RegistryEntryList;
import net.minecraft.registry.tag.EnchantmentTags;
import net.minecraft.screen.slot.Slot;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.stat.Stats;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;
import net.minecraft.util.collection.IndexedIterable;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import java.util.List;
import java.util.Optional;

public class EnchantmentScreenHandler extends ScreenHandler {
	private static int ITEM_SLOT_INDEX;
	private static int LAPIS_SLOT_INDEX;
	private static int PLAYER_SLOTS_START;
	private static int PLAYER_SLOTS_END;
	private static int ENCHANTMENT_SLOT_COUNT;
	private static int PROP_POWER_0;
	private static int PROP_POWER_1;
	private static int PROP_POWER_2;
	private static int PROP_SEED;
	private static int PROP_ID_0;
	private static int PROP_ID_1;
	private static int PROP_ID_2;
	private static int PROP_LEVEL_0;
	private static int PROP_LEVEL_1;
	private static int PROP_LEVEL_2;
	private static int NO_ENCHANTMENT;
	static Identifier EMPTY_LAPIS_LAZULI_SLOT_TEXTURE;
	private Inventory inventory;
	private ScreenHandlerContext context;
	private Random random;
	private Property seed;
	public int[] enchantmentPower;
	public int[] enchantmentId;
	public int[] enchantmentLevel;
	public EnchantmentScreenHandler(int syncId, PlayerInventory playerInventory) { throw new UnsupportedOperationException(); }
	public EnchantmentScreenHandler(int syncId, PlayerInventory playerInventory, ScreenHandlerContext context) { throw new UnsupportedOperationException(); }
	public void onContentChanged(Inventory inventory) { throw new UnsupportedOperationException(); }
	public boolean onButtonClick(PlayerEntity player, int id) { throw new UnsupportedOperationException(); }
	private List<EnchantmentLevelEntry> generateEnchantments(DynamicRegistryManager registryManager, ItemStack stack, int slot, int level) { throw new UnsupportedOperationException(); }
	public int getLapisCount() { throw new UnsupportedOperationException(); }
	public int getSeed() { throw new UnsupportedOperationException(); }
	public void onClosed(PlayerEntity player) { throw new UnsupportedOperationException(); }
	public boolean canUse(PlayerEntity player) { throw new UnsupportedOperationException(); }
	public ItemStack quickMove(PlayerEntity player, int slot) { throw new UnsupportedOperationException(); }
	public EnchantmentScreenHandler() {}
}
