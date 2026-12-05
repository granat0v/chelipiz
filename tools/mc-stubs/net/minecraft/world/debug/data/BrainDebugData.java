package net.minecraft.world.debug.data;

import net.minecraft.entity.Entity;
import net.minecraft.entity.InventoryOwner;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.brain.Activity;
import net.minecraft.entity.ai.brain.Brain;
import net.minecraft.entity.ai.brain.BlockPosLookTarget;
import net.minecraft.entity.ai.brain.EntityLookTarget;
import net.minecraft.entity.ai.brain.Memory;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.entity.ai.brain.WalkTarget;
import net.minecraft.entity.ai.brain.task.Task;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.mob.WardenEntity;
import net.minecraft.entity.passive.VillagerEntity;
import net.minecraft.inventory.Inventory;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.registry.Registries;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.NameGenerator;
import net.minecraft.util.StringHelper;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.GlobalPos;
import org.jspecify.annotations.Nullable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public record BrainDebugData(String name, String profession, int xp, float health, float maxHealth, String inventory, boolean wantsGolem, int angerLevel, List<String> activities, List<String> behaviors, List<String> memories, List<String> gossips, Set<BlockPos> pois, Set<BlockPos> potentialPois) {
	private static int MEMORY_STRING_MAX_LENGTH;
	private static int ANGER_LEVEL_NONE;
	public static PacketCodec<PacketByteBuf, BrainDebugData> PACKET_CODEC;
	public void write(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	public static BrainDebugData fromEntity(ServerWorld world, LivingEntity entity) { throw new UnsupportedOperationException(); }
	public boolean poiContains(BlockPos pos) { throw new UnsupportedOperationException(); }
	public boolean potentialPoiContains(BlockPos pos) { throw new UnsupportedOperationException(); }
	private static Set<BlockPos> getMemorizedPositions(Brain<?> brain, MemoryModuleType<GlobalPos>... types) { throw new UnsupportedOperationException(); }
	private static List<String> getGossips(VillagerEntity villager) { throw new UnsupportedOperationException(); }
	private static Stream<String> streamMemories(ServerWorld world, LivingEntity entity, long time) { throw new UnsupportedOperationException(); }
	private static String collectMemoryString(ServerWorld world, long time, MemoryModuleType<?> type, Optional<? extends Memory<?>> memory) { throw new UnsupportedOperationException(); }
	private static String toString(ServerWorld world, Object value) { throw new UnsupportedOperationException(); }
}
