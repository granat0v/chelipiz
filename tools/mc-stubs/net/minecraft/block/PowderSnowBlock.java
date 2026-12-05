package net.minecraft.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.entity.*;
import net.minecraft.entity.ai.pathing.NavigationType;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.registry.tag.EntityTypeTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.random.Random;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
import net.minecraft.world.WorldAccess;
import net.minecraft.world.rule.GameRules;
import org.jspecify.annotations.Nullable;
import java.util.Optional;

public class PowderSnowBlock extends Block implements FluidDrainable {
	public static MapCodec<PowderSnowBlock> CODEC;
	private static float SNOWFLAKE_VELOCITY;
	private static float HORIZONTAL_MOVEMENT_MULTIPLIER;
	private static float VERTICAL_MOVEMENT_MULTIPLIER;
	private static float FALL_DAMAGE_THRESHOLD;
	private static VoxelShape FALLING_SHAPE;
	private static double MIN_FALL_DISTANCE;
	private static double SMALL_FALL_SOUND_MAX_DISTANCE;
	public MapCodec<PowderSnowBlock> getCodec() { throw new UnsupportedOperationException(); }
	public PowderSnowBlock(AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	protected boolean isSideInvisible(BlockState state, BlockState stateFrom, Direction direction) { throw new UnsupportedOperationException(); }
	protected void onEntityCollision(BlockState state, World world, BlockPos pos, Entity entity, EntityCollisionHandler handler, boolean bl) { throw new UnsupportedOperationException(); }
	public void onLandedUpon(World world, BlockState state, BlockPos pos, Entity entity, double fallDistance) { throw new UnsupportedOperationException(); }
	protected VoxelShape getInsideCollisionShape(BlockState state, BlockView world, BlockPos pos, Entity entity) { throw new UnsupportedOperationException(); }
	protected VoxelShape getCollisionShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) { throw new UnsupportedOperationException(); }
	protected VoxelShape getCameraCollisionShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) { throw new UnsupportedOperationException(); }
	public static boolean canWalkOnPowderSnow(Entity entity) { throw new UnsupportedOperationException(); }
	public ItemStack tryDrainFluid(LivingEntity drainer, WorldAccess world, BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	public Optional<SoundEvent> getBucketFillSound() { throw new UnsupportedOperationException(); }
	protected boolean canPathfindThrough(BlockState state, NavigationType type) { throw new UnsupportedOperationException(); }
	public PowderSnowBlock() {}
}
