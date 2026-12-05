package net.minecraft.block.cauldron;

import com.mojang.serialization.Codec;
import it.unimi.dsi.fastutil.objects.Object2ObjectArrayMap;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import net.minecraft.block.*;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.BannerPatternsComponent;
import net.minecraft.component.type.PotionContentsComponent;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.fluid.FluidState;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemUsage;
import net.minecraft.item.Items;
import net.minecraft.potion.Potions;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.stat.Stats;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.event.GameEvent;
import java.util.Map;
import java.util.function.Predicate;

public interface CauldronBehavior {
	public static final Map<String, CauldronBehavior.CauldronBehaviorMap> BEHAVIOR_MAPS = null;
	public static final Codec<CauldronBehavior.CauldronBehaviorMap> CODEC = null;
	public static final CauldronBehavior.CauldronBehaviorMap EMPTY_CAULDRON_BEHAVIOR = null;
	public static final CauldronBehavior.CauldronBehaviorMap WATER_CAULDRON_BEHAVIOR = null;
	public static final CauldronBehavior.CauldronBehaviorMap LAVA_CAULDRON_BEHAVIOR = null;
	public static final CauldronBehavior.CauldronBehaviorMap POWDER_SNOW_CAULDRON_BEHAVIOR = null;
	static CauldronBehavior.CauldronBehaviorMap createMap(String name) { throw new UnsupportedOperationException(); }
	ActionResult interact(BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand, ItemStack stack);
	static void registerBehavior() { throw new UnsupportedOperationException(); }
	static void registerBucketBehavior(Map<Item, CauldronBehavior> behavior) { throw new UnsupportedOperationException(); }
	static ActionResult emptyCauldron(BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand, ItemStack stack, ItemStack output, Predicate<BlockState> fullPredicate, SoundEvent soundEvent) { throw new UnsupportedOperationException(); }
	static ActionResult fillCauldron(World world, BlockPos pos, PlayerEntity player, Hand hand, ItemStack stack, BlockState state, SoundEvent soundEvent) { throw new UnsupportedOperationException(); }
	private static ActionResult tryFillWithWater(BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand, ItemStack stack) { throw new UnsupportedOperationException(); }
	private static ActionResult tryFillWithLava(BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand, ItemStack stack) { throw new UnsupportedOperationException(); }
	private static ActionResult tryFillWithPowderSnow(BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand, ItemStack stack) { throw new UnsupportedOperationException(); }
	private static ActionResult cleanShulkerBox(BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand, ItemStack stack) { throw new UnsupportedOperationException(); }
	private static ActionResult cleanBanner(BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand, ItemStack stack) { throw new UnsupportedOperationException(); }
	private static ActionResult cleanArmor(BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand, ItemStack stack) { throw new UnsupportedOperationException(); }
	private static boolean isUnderwater(World world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public record CauldronBehaviorMap(String name, Map<Item, CauldronBehavior> map) {
	}
}
