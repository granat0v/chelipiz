package net.minecraft.screen;

import com.google.common.collect.ImmutableList;
import net.minecraft.block.Blocks;
import net.minecraft.block.entity.BannerPattern;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.BannerPatternsComponent;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.Inventory;
import net.minecraft.inventory.SimpleInventory;
import net.minecraft.item.BannerItem;
import net.minecraft.item.DyeItem;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.RegistryEntryLookup;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.BannerPatternTags;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.screen.slot.Slot;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.DyeColor;
import java.util.List;

public class LoomScreenHandler extends ScreenHandler {
	private static int NO_PATTERN;
	private static int MAX_BANNER_LAYERS;
	private static int INVENTORY_START;
	private static int INVENTORY_END;
	private static int HOTBAR_START;
	private static int HOTBAR_END;
	private ScreenHandlerContext context;
	public Property selectedPattern;
	private List<RegistryEntry<BannerPattern>> bannerPatterns;
	public Runnable inventoryChangeListener;
	private RegistryEntryLookup<BannerPattern> bannerPatternLookup;
	public Slot bannerSlot;
	public Slot dyeSlot;
	private Slot patternSlot;
	private Slot outputSlot;
	public long lastTakeResultTime;
	private Inventory input;
	private Inventory output;
	public LoomScreenHandler(int syncId, PlayerInventory playerInventory) { throw new UnsupportedOperationException(); }
	public LoomScreenHandler(int syncId, PlayerInventory playerInventory, ScreenHandlerContext context) { throw new UnsupportedOperationException(); }
	public boolean canUse(PlayerEntity player) { throw new UnsupportedOperationException(); }
	public boolean onButtonClick(PlayerEntity player, int id) { throw new UnsupportedOperationException(); }
	private List<RegistryEntry<BannerPattern>> getPatternsFor(ItemStack stack) { throw new UnsupportedOperationException(); }
	private boolean isPatternIndexValid(int index) { throw new UnsupportedOperationException(); }
	public void onContentChanged(Inventory inventory) { throw new UnsupportedOperationException(); }
	public List<RegistryEntry<BannerPattern>> getBannerPatterns() { throw new UnsupportedOperationException(); }
	public int getSelectedPattern() { throw new UnsupportedOperationException(); }
	public void setInventoryChangeListener(Runnable inventoryChangeListener) { throw new UnsupportedOperationException(); }
	public ItemStack quickMove(PlayerEntity player, int slot) { throw new UnsupportedOperationException(); }
	public void onClosed(PlayerEntity player) { throw new UnsupportedOperationException(); }
	private void updateOutputSlot(RegistryEntry<BannerPattern> pattern) { throw new UnsupportedOperationException(); }
	public Slot getBannerSlot() { throw new UnsupportedOperationException(); }
	public Slot getDyeSlot() { throw new UnsupportedOperationException(); }
	public Slot getPatternSlot() { throw new UnsupportedOperationException(); }
	public Slot getOutputSlot() { throw new UnsupportedOperationException(); }
	public boolean canApplyDyePattern() { throw new UnsupportedOperationException(); }
	public boolean hasTooManyPatterns() { throw new UnsupportedOperationException(); }
	public java.util.List<net.minecraft.registry.entry.RegistryEntry<net.minecraft.block.entity.BannerPattern>> getOutputBannerPatterns() { throw new UnsupportedOperationException(); }
	public LoomScreenHandler() {}
}
