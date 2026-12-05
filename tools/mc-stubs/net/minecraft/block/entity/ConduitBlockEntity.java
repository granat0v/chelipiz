package net.minecraft.block.entity;

import com.google.common.collect.Lists;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LazyEntityReference;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.mob.Monster;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.network.packet.s2c.play.BlockEntityUpdateS2CPacket;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.Util;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.World;
import org.jspecify.annotations.Nullable;
import java.util.List;
import java.util.Objects;

public class ConduitBlockEntity extends BlockEntity {
	private static int ACTIVATION_CHECK_INTERVAL;
	private static int AMBIENT_SOUND_INTERVAL;
	private static float EYE_ROTATION_SPEED;
	private static int MIN_BLOCKS_TO_ACTIVATE_PARTIAL;
	private static int MIN_BLOCKS_TO_ACTIVATE;
	private static int EFFECT_RANGE_PER_BLOCK;
	private static int CONDUIT_POWER_DURATION;
	private static Block[] ACTIVATING_BLOCKS;
	public int ticks;
	private float ticksActive;
	private boolean active;
	private boolean eyeOpen;
	private List<BlockPos> activatingBlocks;
	private LazyEntityReference<LivingEntity> targetEntity;
	private long nextAmbientSoundTime;
	public ConduitBlockEntity(BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	protected void readData(ReadView view) { throw new UnsupportedOperationException(); }
	protected void writeData(WriteView view) { throw new UnsupportedOperationException(); }
	public BlockEntityUpdateS2CPacket toUpdatePacket() { throw new UnsupportedOperationException(); }
	public NbtCompound toInitialChunkDataNbt(RegistryWrapper.WrapperLookup registries) { throw new UnsupportedOperationException(); }
	public static void clientTick(World world, BlockPos pos, BlockState state, ConduitBlockEntity blockEntity) { throw new UnsupportedOperationException(); }
	public static void serverTick(World world, BlockPos pos, BlockState state, ConduitBlockEntity blockEntity) { throw new UnsupportedOperationException(); }
	private static void openEye(ConduitBlockEntity blockEntity, List<BlockPos> activatingBlocks) { throw new UnsupportedOperationException(); }
	private static boolean updateActivatingBlocks(World world, BlockPos pos, List<BlockPos> activatingBlocks) { throw new UnsupportedOperationException(); }
	private static void givePlayersEffects(World world, BlockPos pos, List<BlockPos> activatingBlocks) { throw new UnsupportedOperationException(); }
	private static void tryAttack(ServerWorld world, BlockPos pos, BlockState state, ConduitBlockEntity blockEntity, boolean canAttack) { throw new UnsupportedOperationException(); }
	private static LazyEntityReference<LivingEntity> getValidTarget(LazyEntityReference<LivingEntity> currentTarget, ServerWorld world, BlockPos pos, boolean canAttack) { throw new UnsupportedOperationException(); }
	private static LazyEntityReference<LivingEntity> findAttackTarget(ServerWorld world, BlockPos pos) { throw new UnsupportedOperationException(); }
	private static void spawnNautilusParticles(World world, BlockPos pos, List<BlockPos> activatingBlocks, Entity entity, int ticks) { throw new UnsupportedOperationException(); }
	public boolean isActive() { throw new UnsupportedOperationException(); }
	public boolean isEyeOpen() { throw new UnsupportedOperationException(); }
	private void setEyeOpen(boolean eyeOpen) { throw new UnsupportedOperationException(); }
	public float getRotation(float tickProgress) { throw new UnsupportedOperationException(); }
	public ConduitBlockEntity() {}
}
