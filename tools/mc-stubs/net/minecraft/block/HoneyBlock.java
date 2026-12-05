package net.minecraft.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.advancement.criterion.Criteria;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityCollisionHandler;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.TntEntity;
import net.minecraft.entity.vehicle.AbstractBoatEntity;
import net.minecraft.entity.vehicle.AbstractMinecartEntity;
import net.minecraft.particle.BlockStateParticleEffect;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;

public class HoneyBlock extends TranslucentBlock {
	public static MapCodec<HoneyBlock> CODEC;
	private static double MAX_SLIDE_VELOCITY;
	private static double GRAVITY_CONSTANT;
	private static double SLIDE_VELOCITY_CLAMP;
	private static int TICKS_PER_SECOND;
	private static VoxelShape SHAPE;
	public MapCodec<HoneyBlock> getCodec() { throw new UnsupportedOperationException(); }
	public HoneyBlock(AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	private static boolean hasHoneyBlockEffects(Entity entity) { throw new UnsupportedOperationException(); }
	protected VoxelShape getCollisionShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) { throw new UnsupportedOperationException(); }
	public void onLandedUpon(World world, BlockState state, BlockPos pos, Entity entity, double fallDistance) { throw new UnsupportedOperationException(); }
	protected void onEntityCollision(BlockState state, World world, BlockPos pos, Entity entity, EntityCollisionHandler handler, boolean bl) { throw new UnsupportedOperationException(); }
	private static double getOldVelocityY(double d) { throw new UnsupportedOperationException(); }
	private static double getNewVelocityY(double d) { throw new UnsupportedOperationException(); }
	private boolean isSliding(BlockPos pos, Entity entity) { throw new UnsupportedOperationException(); }
	private void triggerAdvancement(Entity entity, BlockPos pos) { throw new UnsupportedOperationException(); }
	private void updateSlidingVelocity(Entity entity) { throw new UnsupportedOperationException(); }
	private void addCollisionEffects(World world, Entity entity) { throw new UnsupportedOperationException(); }
	public static void addRegularParticles(Entity entity) { throw new UnsupportedOperationException(); }
	public static void addRichParticles(Entity entity) { throw new UnsupportedOperationException(); }
	private static void addParticles(Entity entity, int count) { throw new UnsupportedOperationException(); }
	public HoneyBlock() {}
}
