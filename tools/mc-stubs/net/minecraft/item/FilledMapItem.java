package net.minecraft.item;

import com.google.common.collect.Iterables;
import com.google.common.collect.LinkedHashMultiset;
import com.google.common.collect.Multiset;
import com.google.common.collect.Multisets;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.MapColor;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.MapIdComponent;
import net.minecraft.component.type.MapPostProcessingComponent;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.fluid.FluidState;
import net.minecraft.item.map.MapState;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.BiomeTags;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.ActionResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkSectionPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.Heightmap;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.chunk.WorldChunk;
import org.jspecify.annotations.Nullable;

public class FilledMapItem extends Item {
	public static int MAP_WIDTH;
	public static int MAP_HEIGHT;
	private static int BIOME_ARRAY_SIZE;
	private static int NETHER_HASH_MULTIPLIER_A;
	private static int NETHER_HASH_MULTIPLIER_B;
	private static int NETHER_HASH_ADDEND;
	private static int NETHER_HASH_BIT_SHIFT;
	private static int NETHER_DIRT_WEIGHT;
	private static int NETHER_STONE_WEIGHT;
	private static double NETHER_BASE_HEIGHT;
	private static double WATER_BRIGHTNESS_HIGH_THRESHOLD;
	private static double WATER_BRIGHTNESS_LOW_THRESHOLD;
	private static double LAND_BRIGHTNESS_HIGH_THRESHOLD;
	private static double LAND_BRIGHTNESS_LOW_THRESHOLD;
	private static double LAND_SLOPE_FACTOR;
	private static double LAND_SLOPE_CHECKER_OFFSET;
	private static double WATER_DEPTH_FACTOR;
	private static double CHECKER_FACTOR;
	private static int SHORE_WAVE_THRESHOLD;
	private static int SHORE_OUTER_THRESHOLD;
	private static int SHORE_MID_THRESHOLD;
	private static int SHORE_INNER_THRESHOLD;
	private static int SHORE_LAND_THRESHOLD;
	private static float SHORE_WAVE_PERIOD;
	private static int SHORE_WAVE_DIVISOR;
	private static int SHORE_WAVE_MODULO;
	private static int EXPLORATION_MAP_MIN;
	private static int EXPLORATION_MAP_MAX;
	public FilledMapItem(Item.Settings settings) { throw new UnsupportedOperationException(); }
	public static ItemStack createMap(ServerWorld world, int x, int z, byte scale, boolean showIcons, boolean unlimitedTracking) { throw new UnsupportedOperationException(); }
	public static MapState getMapState(MapIdComponent id, World world) { throw new UnsupportedOperationException(); }
	public static MapState getMapState(ItemStack map, World world) { throw new UnsupportedOperationException(); }
	private static MapIdComponent allocateMapId(ServerWorld world, int x, int z, int scale, boolean showIcons, boolean unlimitedTracking, RegistryKey<World> dimension) { throw new UnsupportedOperationException(); }
	public void updateColors(World world, Entity entity, MapState state) { throw new UnsupportedOperationException(); }
	private BlockState getFluidStateIfVisible(World world, BlockState state, BlockPos pos) { throw new UnsupportedOperationException(); }
	private static boolean isAquaticBiome(boolean[] biomes, int x, int z) { throw new UnsupportedOperationException(); }
	public static void fillExplorationMap(ServerWorld world, ItemStack map) { throw new UnsupportedOperationException(); }
	public void inventoryTick(ItemStack stack, ServerWorld world, Entity entity, EquipmentSlot slot) { throw new UnsupportedOperationException(); }
	public void onCraft(ItemStack stack, World world) { throw new UnsupportedOperationException(); }
	private static void scale(ItemStack map, ServerWorld world) { throw new UnsupportedOperationException(); }
	private static void copyMap(ItemStack stack, ServerWorld world) { throw new UnsupportedOperationException(); }
	public ActionResult useOnBlock(ItemUsageContext context) { throw new UnsupportedOperationException(); }
	public FilledMapItem() {}
}
