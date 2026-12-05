package net.minecraft.item;

import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.DeadCoralWallFanBlock;
import net.minecraft.block.Fertilizable;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.particle.ParticleUtil;
import net.minecraft.registry.Registries;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.BiomeTags;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.ActionResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.World;
import net.minecraft.world.WorldAccess;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.event.GameEvent;
import org.jspecify.annotations.Nullable;

public class BoneMealItem extends Item {
	public static int CORAL_SPREAD_RADIUS;
	public static int CORAL_SPREAD_STEP;
	public static int CORAL_SPREAD_RANGE;
	private static int UNDERWATER_SPREAD_ITERATIONS;
	private static int WALK_STEP_DIVISOR;
	private static int BLOCK_UPDATE_FLAGS;
	private static int UNDERWATER_PLANT_CHANCE;
	private static int SEAGRASS_GROW_CHANCE;
	private static int FULL_WATER_LEVEL;
	private static int BONEMEAL_PARTICLE_EVENT;
	private static int BONEMEAL_PARTICLE_COLOR;
	public BoneMealItem(Item.Settings settings) { throw new UnsupportedOperationException(); }
	public ActionResult useOnBlock(ItemUsageContext context) { throw new UnsupportedOperationException(); }
	public static boolean useOnFertilizable(ItemStack stack, World world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public static boolean useOnGround(ItemStack stack, World world, BlockPos blockPos, Direction facing) { throw new UnsupportedOperationException(); }
	public static void createParticles(WorldAccess world, BlockPos pos, int count) { throw new UnsupportedOperationException(); }
	public BoneMealItem() {}
}
