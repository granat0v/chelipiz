package net.minecraft.world.debug;

import net.minecraft.entity.EntityBlockIntersectionType;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.minecraft.util.Unit;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.block.WireOrientation;
import net.minecraft.world.debug.data.BeeDebugData;
import net.minecraft.world.debug.data.BeeHiveDebugData;
import net.minecraft.world.debug.data.BrainDebugData;
import net.minecraft.world.debug.data.BreezeDebugData;
import net.minecraft.world.debug.data.EntityPathDebugData;
import net.minecraft.world.debug.data.GameEventDebugData;
import net.minecraft.world.debug.data.GameEventListenerDebugData;
import net.minecraft.world.debug.data.GoalSelectorDebugData;
import net.minecraft.world.debug.data.PoiDebugData;
import net.minecraft.world.debug.data.StructureDebugData;
import java.util.List;

public class DebugSubscriptionTypes<T> {
	private static int ENTITY_BLOCK_INTERSECTIONS_EXPIRY;
	private static int REDSTONE_WIRE_ORIENTATIONS_EXPIRY;
	private static int NEIGHBOR_UPDATES_EXPIRY;
	private static int GAME_EVENTS_EXPIRY;
	public static DebugSubscriptionType<?> DEDICATED_SERVER_TICK_TIME;
	public static DebugSubscriptionType<BeeDebugData> BEES;
	public static DebugSubscriptionType<BrainDebugData> BRAINS;
	public static DebugSubscriptionType<BreezeDebugData> BREEZES;
	public static DebugSubscriptionType<GoalSelectorDebugData> GOAL_SELECTORS;
	public static DebugSubscriptionType<EntityPathDebugData> ENTITY_PATHS;
	public static DebugSubscriptionType<EntityBlockIntersectionType> ENTITY_BLOCK_INTERSECTIONS;
	public static DebugSubscriptionType<BeeHiveDebugData> BEE_HIVES;
	public static DebugSubscriptionType<PoiDebugData> POIS;
	public static DebugSubscriptionType<WireOrientation> REDSTONE_WIRE_ORIENTATIONS;
	public static DebugSubscriptionType<Unit> VILLAGE_SECTIONS;
	public static DebugSubscriptionType<List<BlockPos>> RAIDS;
	public static DebugSubscriptionType<List<StructureDebugData>> STRUCTURES;
	public static DebugSubscriptionType<GameEventListenerDebugData> GAME_EVENT_LISTENERS;
	public static DebugSubscriptionType<BlockPos> NEIGHBOR_UPDATES;
	public static DebugSubscriptionType<GameEventDebugData> GAME_EVENTS;
	public static DebugSubscriptionType<?> registerAndGetDefault(Registry<DebugSubscriptionType<?>> registry) { throw new UnsupportedOperationException(); }
	private static DebugSubscriptionType<?> register(String id) { throw new UnsupportedOperationException(); }
	private static <T>DebugSubscriptionType<T> register(String id, PacketCodec<? super RegistryByteBuf, T> packetCodec) { throw new UnsupportedOperationException(); }
	private static <T>DebugSubscriptionType<T> register(String id, PacketCodec<? super RegistryByteBuf, T> packetCodec, int expiry) { throw new UnsupportedOperationException(); }
}
