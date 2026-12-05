package net.minecraft.block.entity;

import com.mojang.datafixers.util.Either;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.CreakingHeartBlock;
import net.minecraft.block.MultifaceBlock;
import net.minecraft.block.enums.CreakingHeartState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LargeEntitySpawnHelper;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.mob.CreakingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.network.packet.s2c.play.BlockEntityUpdateS2CPacket;
import net.minecraft.particle.TrailParticleEffect;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.Util;
import net.minecraft.util.Uuids;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.World;
import net.minecraft.world.attribute.EnvironmentAttributes;
import net.minecraft.world.event.GameEvent;
import org.apache.commons.lang3.mutable.Mutable;
import org.apache.commons.lang3.mutable.MutableObject;
import org.jspecify.annotations.Nullable;
import java.util.Optional;
import java.util.UUID;

public class CreakingHeartBlockEntity extends BlockEntity {
	public static int SPAWN_RANGE;
	private static int DESPAWN_RANGE;
	private static int TRAIL_PARTICLE_RANGE;
	private static int UPDATE_INTERVAL_MIN;
	private static int TRAIL_SOUND_INTERVAL;
	private static int TRAIL_PARTICLES_DURATION;
	private static int TRAIL_PARTICLES_FAST_THRESHOLD;
	private static int TRAIL_PARTICLE_SLOW_COUNT;
	private static int PLAYER_DETECTION_RANGE;
	private static Optional<CreakingEntity> DEFAULT_CREAKING_PUPPET;
	private Either<CreakingEntity, UUID> creakingPuppet;
	private long ticks;
	private int creakingUpdateTimer;
	private int trailParticlesSpawnTimer;
	private Vec3d lastCreakingPuppetPos;
	private int comparatorOutput;
	public CreakingHeartBlockEntity(BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	public static void tick(World world, BlockPos pos, BlockState state, CreakingHeartBlockEntity blockEntity) { throw new UnsupportedOperationException(); }
	private static void trySpawnPuppet(ServerWorld serverWorld, World world, BlockPos pos, BlockState state, CreakingHeartBlockEntity blockEntity) { throw new UnsupportedOperationException(); }
	private static void tryDespawnPuppet(World world, BlockPos pos, CreakingHeartBlockEntity blockEntity) { throw new UnsupportedOperationException(); }
	private static BlockState getBlockState(World world, BlockState state, BlockPos pos, CreakingHeartBlockEntity creakingHeart) { throw new UnsupportedOperationException(); }
	private double getDistanceToPuppet() { throw new UnsupportedOperationException(); }
	private void clearCreakingPuppet() { throw new UnsupportedOperationException(); }
	public void setCreakingPuppet(CreakingEntity creakingPuppet) { throw new UnsupportedOperationException(); }
	public void setCreakingPuppetFromUuid(UUID creakingPuppetUuid) { throw new UnsupportedOperationException(); }
	private Optional<CreakingEntity> getCreakingPuppet() { throw new UnsupportedOperationException(); }
	private static CreakingEntity spawnCreakingPuppet(ServerWorld world, CreakingHeartBlockEntity blockEntity) { throw new UnsupportedOperationException(); }
	public BlockEntityUpdateS2CPacket toUpdatePacket() { throw new UnsupportedOperationException(); }
	public NbtCompound toInitialChunkDataNbt(RegistryWrapper.WrapperLookup registries) { throw new UnsupportedOperationException(); }
	public void onPuppetDamage() { throw new UnsupportedOperationException(); }
	private Optional<BlockPos> findResinGenerationPos(ServerWorld world) { throw new UnsupportedOperationException(); }
	private void spawnTrailParticles(ServerWorld world, int count, boolean towardsPuppet) { throw new UnsupportedOperationException(); }
	public void onBlockReplaced(BlockPos pos, BlockState oldState) { throw new UnsupportedOperationException(); }
	public void killPuppet(DamageSource damageSource) { throw new UnsupportedOperationException(); }
	public boolean isPuppet(CreakingEntity creaking) { throw new UnsupportedOperationException(); }
	public int getComparatorOutput() { throw new UnsupportedOperationException(); }
	public int calcComparatorOutput() { throw new UnsupportedOperationException(); }
	protected void readData(ReadView view) { throw new UnsupportedOperationException(); }
	protected void writeData(WriteView view) { throw new UnsupportedOperationException(); }
	public CreakingHeartBlockEntity() {}
}
