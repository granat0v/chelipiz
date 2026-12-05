package net.minecraft.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.advancement.criterion.Criteria;
import net.minecraft.entity.Entity;
import net.minecraft.entity.projectile.PersistentProjectileEntity;
import net.minecraft.entity.projectile.ProjectileEntity;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.stat.Stats;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.IntProperty;
import net.minecraft.state.property.Properties;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
import net.minecraft.world.WorldAccess;

public class TargetBlock extends Block {
	public static MapCodec<TargetBlock> CODEC;
	private static IntProperty POWER;
	private static int RECOVERABLE_POWER_DELAY;
	private static int REGULAR_POWER_DELAY;
	public MapCodec<TargetBlock> getCodec() { throw new UnsupportedOperationException(); }
	public TargetBlock(AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	protected void onProjectileHit(World world, BlockState state, BlockHitResult hit, ProjectileEntity projectile) { throw new UnsupportedOperationException(); }
	private static int trigger(WorldAccess world, BlockState state, BlockHitResult hitResult, Entity entity) { throw new UnsupportedOperationException(); }
	private static int calculatePower(BlockHitResult hitResult, Vec3d pos) { throw new UnsupportedOperationException(); }
	private static void setPower(WorldAccess world, BlockState state, int power, BlockPos pos, int delay) { throw new UnsupportedOperationException(); }
	protected void scheduledTick(BlockState state, ServerWorld world, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	protected int getWeakRedstonePower(BlockState state, BlockView world, BlockPos pos, Direction direction) { throw new UnsupportedOperationException(); }
	protected boolean emitsRedstonePower(BlockState state) { throw new UnsupportedOperationException(); }
	protected void appendProperties(StateManager.Builder<Block, BlockState> builder) { throw new UnsupportedOperationException(); }
	protected void onBlockAdded(BlockState state, World world, BlockPos pos, BlockState oldState, boolean notify) { throw new UnsupportedOperationException(); }
	public TargetBlock() {}
}
