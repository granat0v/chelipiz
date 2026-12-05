package net.minecraft.item;

import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.BundleContentsComponent;
import net.minecraft.component.type.TooltipDisplayComponent;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.inventory.StackReference;
import net.minecraft.item.consume.UseAction;
import net.minecraft.item.tooltip.BundleTooltipData;
import net.minecraft.item.tooltip.TooltipData;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.stat.Stats;
import net.minecraft.util.ActionResult;
import net.minecraft.util.ClickType;
import net.minecraft.util.DyeColor;
import net.minecraft.util.Hand;
import net.minecraft.util.math.ColorHelper;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;
import org.apache.commons.lang3.math.Fraction;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

public class BundleItem extends Item {
	public static int TOOLTIP_STACKS_COLUMNS;
	public static int TOOLTIP_STACKS_ROWS;
	public static int MAX_TOOLTIP_STACKS_SHOWN;
	public static int MAX_TOOLTIP_STACKS_SHOWN_WHEN_TOO_MANY_TYPES;
	private static int FULL_ITEM_BAR_COLOR;
	private static int ITEM_BAR_COLOR;
	private static int TOOLTIP_ITEM_COLUMNS;
	private static int MAX_USE_TIME;
	public BundleItem(Item.Settings settings) { throw new UnsupportedOperationException(); }
	public static float getAmountFilled(ItemStack stack) { throw new UnsupportedOperationException(); }
	public boolean onStackClicked(ItemStack stack, Slot slot, ClickType clickType, PlayerEntity player) { throw new UnsupportedOperationException(); }
	public boolean onClicked(ItemStack stack, ItemStack otherStack, Slot slot, ClickType clickType, PlayerEntity player, StackReference cursorStackReference) { throw new UnsupportedOperationException(); }
	public ActionResult use(World world, PlayerEntity user, Hand hand) { throw new UnsupportedOperationException(); }
	private void dropContentsOnUse(World world, PlayerEntity player, ItemStack stack) { throw new UnsupportedOperationException(); }
	public boolean isItemBarVisible(ItemStack stack) { throw new UnsupportedOperationException(); }
	public int getItemBarStep(ItemStack stack) { throw new UnsupportedOperationException(); }
	public int getItemBarColor(ItemStack stack) { throw new UnsupportedOperationException(); }
	public static void setSelectedStackIndex(ItemStack stack, int selectedStackIndex) { throw new UnsupportedOperationException(); }
	public static boolean hasSelectedStack(ItemStack stack) { throw new UnsupportedOperationException(); }
	public static int getSelectedStackIndex(ItemStack stack) { throw new UnsupportedOperationException(); }
	public static ItemStack getSelectedStack(ItemStack stack) { throw new UnsupportedOperationException(); }
	public static int getNumberOfStacksShown(ItemStack stack) { throw new UnsupportedOperationException(); }
	private boolean dropFirstBundledStack(ItemStack stack, PlayerEntity player) { throw new UnsupportedOperationException(); }
	private static Optional<ItemStack> popFirstBundledStack(ItemStack stack, PlayerEntity player, BundleContentsComponent contents) { throw new UnsupportedOperationException(); }
	public void usageTick(World world, LivingEntity user, ItemStack stack, int remainingUseTicks) { throw new UnsupportedOperationException(); }
	public int getMaxUseTime(ItemStack stack, LivingEntity user) { throw new UnsupportedOperationException(); }
	public UseAction getUseAction(ItemStack stack) { throw new UnsupportedOperationException(); }
	public Optional<TooltipData> getTooltipData(ItemStack stack) { throw new UnsupportedOperationException(); }
	public void onItemEntityDestroyed(ItemEntity entity) { throw new UnsupportedOperationException(); }
	public static List<BundleItem> getBundles() { throw new UnsupportedOperationException(); }
	public static Item getBundle(DyeColor color) { throw new UnsupportedOperationException(); }
	private static void playRemoveOneSound(Entity entity) { throw new UnsupportedOperationException(); }
	private static void playInsertSound(Entity entity) { throw new UnsupportedOperationException(); }
	private static void playInsertFailSound(Entity entity) { throw new UnsupportedOperationException(); }
	private static void playDropContentsSound(World world, Entity entity) { throw new UnsupportedOperationException(); }
	private void onContentChanged(PlayerEntity user) { throw new UnsupportedOperationException(); }
	public BundleItem() {}
}
