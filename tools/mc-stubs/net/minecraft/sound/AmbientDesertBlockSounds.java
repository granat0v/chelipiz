package net.minecraft.sound;

import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.Heightmap;
import net.minecraft.world.World;

public class AmbientDesertBlockSounds {
	private static int SAND_SOUND_CHANCE;
	private static int DRY_GRASS_SOUND_CHANCE;
	private static int DEAD_BUSH_SOUND_CHANCE;
	private static int DEAD_BUSH_BADLANDS_PENALTY_CHANCE;
	private static int REQUIRED_SAND_CHECK_DIRECTIONS;
	private static int SAND_CHECK_HORIZONTAL_DISTANCE;
	private static int SAND_CHECK_VERTICAL_DISTANCE;
	private static int HORIZONTAL_DIRECTIONS;
	public static void tryPlaySandSounds(World world, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	public static void tryPlayDryGrassSounds(World world, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	public static void tryPlayDeadBushSounds(World world, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	public static boolean triggersDryVegetationSounds(World world, BlockPos pos) { throw new UnsupportedOperationException(); }
	private static boolean canPlaySandSoundsAt(World world, BlockPos pos) { throw new UnsupportedOperationException(); }
	private static boolean checkForSandSoundTriggers(World world, BlockPos.Mutable pos) { throw new UnsupportedOperationException(); }
	private static boolean triggersSandSounds(BlockState state) { throw new UnsupportedOperationException(); }
}
