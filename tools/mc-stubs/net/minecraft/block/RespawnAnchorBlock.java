package net.minecraft.block;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableList.Builder;
import com.google.common.collect.UnmodifiableIterator;
import com.mojang.serialization.MapCodec;
import net.minecraft.entity.Dismounting;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.ai.pathing.NavigationType;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.fluid.FluidState;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.IntProperty;
import net.minecraft.state.property.Properties;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.*;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.BlockView;
import net.minecraft.world.CollisionView;
import net.minecraft.world.World;
import net.minecraft.world.WorldProperties;
import net.minecraft.world.attribute.EnvironmentAttributes;
import net.minecraft.world.event.GameEvent;
import net.minecraft.world.explosion.Explosion;
import net.minecraft.world.explosion.ExplosionBehavior;
import org.jspecify.annotations.Nullable;
import java.util.Optional;

public class RespawnAnchorBlock extends Block {
	public static MapCodec<RespawnAnchorBlock> CODEC;
	public static int NO_CHARGES;
	public static int MAX_CHARGES;
	public static IntProperty CHARGES;
	private static ImmutableList<Vec3i> VALID_HORIZONTAL_SPAWN_OFFSETS;
	private static ImmutableList<Vec3i> VALID_SPAWN_OFFSETS;
	public MapCodec<RespawnAnchorBlock> getCodec() { throw new UnsupportedOperationException(); }
	public RespawnAnchorBlock(AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	protected ActionResult onUseWithItem(ItemStack stack, BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand, BlockHitResult hit) { throw new UnsupportedOperationException(); }
	protected ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, BlockHitResult hit) { throw new UnsupportedOperationException(); }
	private static boolean isChargeItem(ItemStack stack) { throw new UnsupportedOperationException(); }
	private static boolean canCharge(BlockState state) { throw new UnsupportedOperationException(); }
	private static boolean hasStillWater(BlockPos pos, World world) { throw new UnsupportedOperationException(); }
	private void explode(BlockState state, ServerWorld world, BlockPos explodedPos) { throw new UnsupportedOperationException(); }
	public static boolean isUsable(ServerWorld world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public static void charge(Entity charger, World world, BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	public void randomDisplayTick(BlockState state, World world, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	protected void appendProperties(StateManager.Builder<Block, BlockState> builder) { throw new UnsupportedOperationException(); }
	protected boolean hasComparatorOutput(BlockState state) { throw new UnsupportedOperationException(); }
	public static int getLightLevel(BlockState state, int maxLevel) { throw new UnsupportedOperationException(); }
	protected int getComparatorOutput(BlockState state, World world, BlockPos pos, Direction direction) { throw new UnsupportedOperationException(); }
	public static Optional<Vec3d> findRespawnPosition(EntityType<?> entity, CollisionView world, BlockPos pos) { throw new UnsupportedOperationException(); }
	private static Optional<Vec3d> findRespawnPosition(EntityType<?> entity, CollisionView world, BlockPos pos, boolean ignoreInvalidPos) { throw new UnsupportedOperationException(); }
	protected boolean canPathfindThrough(BlockState state, NavigationType type) { throw new UnsupportedOperationException(); }
	public RespawnAnchorBlock() {}
}
