package net.minecraft.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.advancement.criterion.Criteria;
import net.minecraft.block.entity.BeehiveBlockEntity;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.BlockEntityTicker;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.BlockStateComponent;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.TntEntity;
import net.minecraft.entity.boss.WitherEntity;
import net.minecraft.entity.mob.CreeperEntity;
import net.minecraft.entity.passive.BeeEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.WitherSkullEntity;
import net.minecraft.entity.vehicle.TntMinecartEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.loot.LootTables;
import net.minecraft.loot.context.LootContextParameters;
import net.minecraft.loot.context.LootWorldContext;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.EnchantmentTags;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.stat.Stats;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.EnumProperty;
import net.minecraft.state.property.IntProperty;
import net.minecraft.state.property.Properties;
import net.minecraft.util.*;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.random.Random;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.World;
import net.minecraft.world.WorldView;
import net.minecraft.world.event.GameEvent;
import net.minecraft.world.explosion.Explosion;
import net.minecraft.world.rule.GameRules;
import net.minecraft.world.tick.ScheduledTickView;
import org.jspecify.annotations.Nullable;
import java.util.List;
import java.util.function.BiConsumer;

public class BeehiveBlock extends BlockWithEntity {
	public static MapCodec<BeehiveBlock> CODEC;
	public static EnumProperty<Direction> FACING;
	public static IntProperty HONEY_LEVEL;
	public static int FULL_HONEY_LEVEL;
	public MapCodec<BeehiveBlock> getCodec() { throw new UnsupportedOperationException(); }
	public BeehiveBlock(AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	protected boolean hasComparatorOutput(BlockState state) { throw new UnsupportedOperationException(); }
	protected int getComparatorOutput(BlockState state, World world, BlockPos pos, Direction direction) { throw new UnsupportedOperationException(); }
	public void afterBreak(World world, PlayerEntity player, BlockPos pos, BlockState state, BlockEntity blockEntity, ItemStack tool) { throw new UnsupportedOperationException(); }
	protected void onExploded(BlockState state, ServerWorld world, BlockPos pos, Explosion explosion, BiConsumer<ItemStack, BlockPos> stackMerger) { throw new UnsupportedOperationException(); }
	private void angerNearbyBees(World world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public static void dropHoneycomb(ServerWorld world, ItemStack tool, BlockState state, BlockEntity blockEntity, Entity interactingEntity, BlockPos pos) { throw new UnsupportedOperationException(); }
	protected ActionResult onUseWithItem(ItemStack stack, BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand, BlockHitResult hit) { throw new UnsupportedOperationException(); }
	private boolean hasBees(World world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public void takeHoney(World world, BlockState state, BlockPos pos, PlayerEntity player, BeehiveBlockEntity.BeeState beeState) { throw new UnsupportedOperationException(); }
	public void takeHoney(World world, BlockState state, BlockPos pos) { throw new UnsupportedOperationException(); }
	public void randomDisplayTick(BlockState state, World world, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	private void spawnHoneyParticles(World world, BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	private void addHoneyParticle(World world, BlockPos pos, VoxelShape shape, double height) { throw new UnsupportedOperationException(); }
	private void addHoneyParticle(World world, double minX, double maxX, double minZ, double maxZ, double height) { throw new UnsupportedOperationException(); }
	public BlockState getPlacementState(ItemPlacementContext ctx) { throw new UnsupportedOperationException(); }
	protected void appendProperties(StateManager.Builder<Block, BlockState> builder) { throw new UnsupportedOperationException(); }
	public BlockEntity createBlockEntity(BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	public <T extends BlockEntity>BlockEntityTicker<T> getTicker(World world, BlockState state, BlockEntityType<T> type) { throw new UnsupportedOperationException(); }
	public BlockState onBreak(World world, BlockPos pos, BlockState state, PlayerEntity player) { throw new UnsupportedOperationException(); }
	protected List<ItemStack> getDroppedStacks(BlockState state, LootWorldContext.Builder builder) { throw new UnsupportedOperationException(); }
	protected ItemStack getPickStack(WorldView world, BlockPos pos, BlockState state, boolean includeData) { throw new UnsupportedOperationException(); }
	protected BlockState getStateForNeighborUpdate(BlockState state, WorldView world, ScheduledTickView tickView, BlockPos pos, Direction direction, BlockPos neighborPos, BlockState neighborState, Random random) { throw new UnsupportedOperationException(); }
	public BlockState rotate(BlockState state, BlockRotation rotation) { throw new UnsupportedOperationException(); }
	public BlockState mirror(BlockState state, BlockMirror mirror) { throw new UnsupportedOperationException(); }
	public BeehiveBlock() {}
}
