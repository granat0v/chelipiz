package net.minecraft.item.map;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.mojang.datafixers.util.Pair;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.netty.buffer.ByteBuf;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.MapColorComponent;
import net.minecraft.component.type.MapDecorationsComponent;
import net.minecraft.component.type.MapIdComponent;
import net.minecraft.datafixer.DataFixTypes;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.decoration.ItemFrameEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.MapUpdateS2CPacket;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.text.Text;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.*;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.nio.ByteBuffer;
import java.util.*;
import java.util.function.Predicate;

public class MapState extends PersistentState {
	private static Logger LOGGER;
	private static int SIZE;
	private static int SIZE_HALF;
	public static int MAX_SCALE;
	public static int MAX_DECORATIONS;
	private static String FRAME_PREFIX;
	private static int DECORATION_SYNC_INTERVAL;
	public static Codec<MapState> CODEC;
	public int centerX;
	public int centerZ;
	public RegistryKey<World> dimension;
	private boolean showDecorations;
	private boolean unlimitedTracking;
	public byte scale;
	public byte[] colors;
	public boolean locked;
	private List<MapState.PlayerUpdateTracker> updateTrackers;
	private Map<PlayerEntity, MapState.PlayerUpdateTracker> updateTrackersByPlayer;
	private Map<String, MapBannerMarker> banners;
	public Map<String, MapDecoration> decorations;
	private Map<String, MapFrameMarker> frames;
	private int decorationCount;
	public static PersistentStateType<MapState> createStateType(MapIdComponent mapId) { throw new UnsupportedOperationException(); }
	public MapState(int centerX, int centerZ, byte scale, boolean showDecorations, boolean unlimitedTracking, boolean locked, RegistryKey<World> dimension) { throw new UnsupportedOperationException(); }
	public MapState(RegistryKey<World> dimension, int centerX, int centerZ, byte scale, ByteBuffer colors, boolean showDecorations, boolean unlimitedTracking, boolean locked, List<MapBannerMarker> banners, List<MapFrameMarker> frames) { throw new UnsupportedOperationException(); }
	public static MapState of(double centerX, double centerZ, byte scale, boolean showDecorations, boolean unlimitedTracking, RegistryKey<World> dimension) { throw new UnsupportedOperationException(); }
	public static MapState of(byte scale, boolean locked, RegistryKey<World> dimension) { throw new UnsupportedOperationException(); }
	public MapState copy() { throw new UnsupportedOperationException(); }
	public MapState zoomOut() { throw new UnsupportedOperationException(); }
	private static Predicate<ItemStack> getEqualPredicate(ItemStack stack) { throw new UnsupportedOperationException(); }
	public void update(PlayerEntity player, ItemStack stack) { throw new UnsupportedOperationException(); }
	private static boolean hasMapInvisibilityEquipment(PlayerEntity player) { throw new UnsupportedOperationException(); }
	private void removeDecoration(String id) { throw new UnsupportedOperationException(); }
	public static void addDecorationsNbt(ItemStack stack, BlockPos pos, String id, RegistryEntry<MapDecorationType> decorationType) { throw new UnsupportedOperationException(); }
	private void addDecoration(RegistryEntry<MapDecorationType> type, WorldAccess world, String key, double x, double z, double rotation, Text text) { throw new UnsupportedOperationException(); }
	private MapState.Marker getMarker(RegistryEntry<MapDecorationType> type, WorldAccess world, double rotation, float dx, float dz) { throw new UnsupportedOperationException(); }
	private Pair<RegistryEntry<MapDecorationType>, Byte> getPlayerMarkerAndRotation(RegistryEntry<MapDecorationType> type, WorldAccess world, double rotation, float dx, float dz) { throw new UnsupportedOperationException(); }
	private byte getPlayerMarkerRotation(WorldAccess world, double rotation) { throw new UnsupportedOperationException(); }
	private static long NETHER_ROTATION_TICK_DIVISOR;
	private static int NETHER_ROTATION_MULTIPLIER_A;
	private static int NETHER_ROTATION_MULTIPLIER_B;
	private static int NETHER_ROTATION_SHIFT;
	private static int NETHER_ROTATION_MASK;
	private static float MAP_HALF_SIZE;
	private static float PLAYER_OFF_MAP_RADIUS;
	private static byte MARKER_MAX;
	private static boolean isInBounds(float dx, float dz) { throw new UnsupportedOperationException(); }
	private RegistryEntry<MapDecorationType> getPlayerMarker(float dx, float dz) { throw new UnsupportedOperationException(); }
	private static byte offsetToMarkerPosition(float offset) { throw new UnsupportedOperationException(); }
	public Packet<?> getPlayerMarkerPacket(MapIdComponent mapId, PlayerEntity player) { throw new UnsupportedOperationException(); }
	private void markDirty(int x, int z) { throw new UnsupportedOperationException(); }
	private void markDecorationsDirty() { throw new UnsupportedOperationException(); }
	public MapState.PlayerUpdateTracker getPlayerSyncData(PlayerEntity player) { throw new UnsupportedOperationException(); }
	public boolean addBanner(WorldAccess world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public void removeBanner(BlockView world, int x, int z) { throw new UnsupportedOperationException(); }
	public Collection<MapBannerMarker> getBanners() { throw new UnsupportedOperationException(); }
	public void removeFrame(BlockPos pos, int id) { throw new UnsupportedOperationException(); }
	public boolean putColor(int x, int z, byte color) { throw new UnsupportedOperationException(); }
	public void setColor(int x, int z, byte color) { throw new UnsupportedOperationException(); }
	public boolean hasExplorationMapDecoration() { throw new UnsupportedOperationException(); }
	public void replaceDecorations(List<MapDecoration> decorations) { throw new UnsupportedOperationException(); }
	public Iterable<MapDecoration> getDecorations() { throw new UnsupportedOperationException(); }
	public boolean decorationCountNotLessThan(int decorationCount) { throw new UnsupportedOperationException(); }
	private static String getFrameDecorationKey(int id) { throw new UnsupportedOperationException(); }
	record Marker(RegistryEntry<MapDecorationType> type, byte x, byte y, byte rot) {
	}
	public class PlayerUpdateTracker {
		public PlayerEntity player;
		private boolean dirty;
		private int startX;
		private int startZ;
		private int endX;
		private int endZ;
		private boolean decorationsDirty;
		private int emptyPacketsRequested;
		public int updateTick;
		public PlayerUpdateTracker(PlayerEntity player) { throw new UnsupportedOperationException(); }
		private MapState.UpdateData getMapUpdateData() { throw new UnsupportedOperationException(); }
		Packet<?> getPacket(MapIdComponent mapId) { throw new UnsupportedOperationException(); }
		void markDirty(int startX, int startZ) { throw new UnsupportedOperationException(); }
		private void markDecorationsDirty() { throw new UnsupportedOperationException(); }
		public PlayerUpdateTracker() {}
	}
	public record UpdateData(int startX, int startZ, int width, int height, byte colors) {
		public static PacketCodec<ByteBuf, Optional<MapState.UpdateData>> CODEC;
		private static void encode(ByteBuf buf, Optional<MapState.UpdateData> updateData) { throw new UnsupportedOperationException(); }
		private static Optional<MapState.UpdateData> decode(ByteBuf buf) { throw new UnsupportedOperationException(); }
		public void setColorsTo(MapState mapState) { throw new UnsupportedOperationException(); }
	}
	public MapState() {}
}
