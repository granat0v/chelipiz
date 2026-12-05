package net.minecraft.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.entity.CollisionEvent;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityCollisionHandler;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
import net.minecraft.world.dimension.NetherPortal;
import java.util.Optional;

public abstract class AbstractFireBlock extends Block {
	private static int SET_ON_FIRE_SECONDS;
	private static int MIN_FIRE_TICK_INCREMENT;
	private static int MAX_FIRE_TICK_INCREMENT;
	private static int SOUND_PLAY_CHANCE;
	private static int SIDE_SMOKE_PARTICLE_COUNT;
	private static int BASE_SMOKE_PARTICLE_COUNT;
	protected static VoxelShape BASE_SHAPE;
	private float damage;
	public AbstractFireBlock(AbstractBlock.Settings settings, float damage) { throw new UnsupportedOperationException(); }
	protected abstract MapCodec<? extends AbstractFireBlock> getCodec();
	public BlockState getPlacementState(ItemPlacementContext ctx) { throw new UnsupportedOperationException(); }
	public static BlockState getState(BlockView world, BlockPos pos) { throw new UnsupportedOperationException(); }
	protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) { throw new UnsupportedOperationException(); }
	public void randomDisplayTick(BlockState state, World world, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	private void spawnBaseSmoke(World world, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	private void spawnSideSmoke(World world, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	private static void spawnSideSmokeParticles(World world, Random random, double x, double y, double z) { throw new UnsupportedOperationException(); }
	protected abstract boolean isFlammable(BlockState state);
	protected void onEntityCollision(BlockState state, World world, BlockPos pos, Entity entity, EntityCollisionHandler handler, boolean firstCollision) { throw new UnsupportedOperationException(); }
	public static void igniteEntity(Entity entity) { throw new UnsupportedOperationException(); }
	protected void onBlockAdded(BlockState state, World world, BlockPos pos, BlockState oldState, boolean notify) { throw new UnsupportedOperationException(); }
	private static boolean isOverworldOrNether(World world) { throw new UnsupportedOperationException(); }
	protected void spawnBreakParticles(World world, PlayerEntity player, BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	public BlockState onBreak(World world, BlockPos pos, BlockState state, PlayerEntity player) { throw new UnsupportedOperationException(); }
	public static boolean canPlaceAt(World world, BlockPos pos, Direction direction) { throw new UnsupportedOperationException(); }
	private static boolean shouldLightPortalAt(World world, BlockPos pos, Direction direction) { throw new UnsupportedOperationException(); }
	public AbstractFireBlock() {}
}
