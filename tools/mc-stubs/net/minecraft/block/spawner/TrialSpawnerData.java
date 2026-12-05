package net.minecraft.block.spawner;

import com.mojang.datafixers.util.Pair;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.block.enums.TrialSpawnerState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LoadedEntityProcessor;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.loot.LootTable;
import net.minecraft.loot.context.LootContextTypes;
import net.minecraft.loot.context.LootWorldContext;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.Util;
import net.minecraft.util.Uuids;
import net.minecraft.util.collection.Pool;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.World;
import org.jspecify.annotations.Nullable;
import java.util.*;

public class TrialSpawnerData {
	private static String SPAWN_DATA_KEY;
	private static String NEXT_MOB_SPAWNS_AT_KEY;
	private static int DISPLAY_ENTITY_ROTATION_SPEED;
	private static int COOLDOWN_TICKS;
	public Set<UUID> players;
	public Set<UUID> spawnedMobsAlive;
	public long cooldownEnd;
	public long nextMobSpawnsAt;
	public int totalSpawnedMobs;
	public Optional<MobSpawnerEntry> spawnData;
	public Optional<RegistryKey<LootTable>> rewardLootTable;
	private Entity displayEntity;
	private Pool<ItemStack> itemsToDropWhenOminous;
	public double displayEntityRotation;
	public double lastDisplayEntityRotation;
	public TrialSpawnerData.Packed pack() { throw new UnsupportedOperationException(); }
	public void unpack(TrialSpawnerData.Packed packed) { throw new UnsupportedOperationException(); }
	public void reset() { throw new UnsupportedOperationException(); }
	public void deactivate() { throw new UnsupportedOperationException(); }
	public boolean hasSpawnData(TrialSpawnerLogic logic, Random random) { throw new UnsupportedOperationException(); }
	public boolean hasSpawnedAllMobs(TrialSpawnerConfig config, int additionalPlayers) { throw new UnsupportedOperationException(); }
	public boolean areMobsDead() { throw new UnsupportedOperationException(); }
	public boolean canSpawnMore(ServerWorld world, TrialSpawnerConfig config, int additionalPlayers) { throw new UnsupportedOperationException(); }
	public int getAdditionalPlayers(BlockPos pos) { throw new UnsupportedOperationException(); }
	public void updatePlayers(ServerWorld world, BlockPos pos, TrialSpawnerLogic logic) { throw new UnsupportedOperationException(); }
	private static Optional<Pair<PlayerEntity, RegistryEntry<StatusEffect>>> findPlayerWithOmen(ServerWorld world, List<UUID> players) { throw new UnsupportedOperationException(); }
	public void resetAndClearMobs(TrialSpawnerLogic logic, ServerWorld world) { throw new UnsupportedOperationException(); }
	private static void applyTrialOmen(PlayerEntity player) { throw new UnsupportedOperationException(); }
	public boolean isCooldownPast(ServerWorld world, float f, int i) { throw new UnsupportedOperationException(); }
	public boolean isCooldownAtRepeating(ServerWorld world, float f, int i) { throw new UnsupportedOperationException(); }
	public boolean isCooldownOver(ServerWorld world) { throw new UnsupportedOperationException(); }
	protected MobSpawnerEntry getSpawnData(TrialSpawnerLogic logic, Random random) { throw new UnsupportedOperationException(); }
	public Entity setDisplayEntity(TrialSpawnerLogic logic, World world, TrialSpawnerState state) { throw new UnsupportedOperationException(); }
	public NbtCompound getSpawnDataNbt(TrialSpawnerState state) { throw new UnsupportedOperationException(); }
	public double getDisplayEntityRotation() { throw new UnsupportedOperationException(); }
	public double getLastDisplayEntityRotation() { throw new UnsupportedOperationException(); }
	public Pool<ItemStack> getItemsToDropWhenOminous(ServerWorld world, TrialSpawnerConfig config, BlockPos pos) { throw new UnsupportedOperationException(); }
	private static long getLootSeed(ServerWorld world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public record Packed(Set<UUID> detectedPlayers, Set<UUID> currentMobs, long cooldownEndsAt, long nextMobSpawnsAt, int totalMobsSpawned, Optional<MobSpawnerEntry> nextSpawnData, Optional<RegistryKey<LootTable>> ejectingLootTable) {
		public static MapCodec<TrialSpawnerData.Packed> CODEC;
	}
}
