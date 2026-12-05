package net.minecraft.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.Heightmap;
import net.minecraft.world.World;
import net.minecraft.world.WorldView;
import net.minecraft.world.attribute.EnvironmentAttributes;

public class FireflyBushBlock extends PlantBlock implements Fertilizable {
	private static double FIREFLY_CHANCE;
	private static double FIREFLY_HORIZONTAL_RADIUS;
	private static double FIREFLY_VERTICAL_RADIUS;
	private static int LIGHT_LEVEL_THRESHOLD;
	private static int IDLE_SOUND_CHANCE;
	public static MapCodec<FireflyBushBlock> CODEC;
	public FireflyBushBlock(AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	protected MapCodec<? extends FireflyBushBlock> getCodec() { throw new UnsupportedOperationException(); }
	public void randomDisplayTick(BlockState state, World world, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	public boolean isFertilizable(WorldView world, BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	public boolean canGrow(World world, Random random, BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	public void grow(ServerWorld world, Random random, BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	public FireflyBushBlock() {}
}
