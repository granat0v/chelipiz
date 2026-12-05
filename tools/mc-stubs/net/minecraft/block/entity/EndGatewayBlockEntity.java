package net.minecraft.block.entity;

import com.mojang.logging.LogUtils;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.network.packet.s2c.play.BlockEntityUpdateS2CPacket;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.math.*;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
import net.minecraft.world.chunk.WorldChunk;
import net.minecraft.world.gen.feature.EndConfiguredFeatures;
import net.minecraft.world.gen.feature.EndGatewayFeatureConfig;
import net.minecraft.world.gen.feature.Feature;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;

public class EndGatewayBlockEntity extends EndPortalBlockEntity {
	private static Logger LOGGER;
	private static int RECENTLY_GENERATED_AGE_TICKS;
	private static int TELEPORT_COOLDOWN_TICKS;
	private static int PERIODIC_COOLDOWN_INTERVAL_TICKS;
	private static int EXIT_PORTAL_SPAWN_HEIGHT_OFFSET;
	private static int SYNCED_EVENT_COOLDOWN_TYPE;
	private static int ISLAND_SEARCH_RADIUS;
	private static int ISLAND_SEARCH_STEPS;
	private long age;
	private int teleportCooldown;
	private BlockPos exitPortalPos;
	private boolean exactTeleport;
	public EndGatewayBlockEntity(BlockPos blockPos, BlockState blockState) { throw new UnsupportedOperationException(); }
	protected void writeData(WriteView view) { throw new UnsupportedOperationException(); }
	protected void readData(ReadView view) { throw new UnsupportedOperationException(); }
	public static void clientTick(World world, BlockPos pos, BlockState state, EndGatewayBlockEntity blockEntity) { throw new UnsupportedOperationException(); }
	public static void serverTick(World world, BlockPos pos, BlockState state, EndGatewayBlockEntity blockEntity) { throw new UnsupportedOperationException(); }
	public boolean isRecentlyGenerated() { throw new UnsupportedOperationException(); }
	public boolean needsCooldownBeforeTeleporting() { throw new UnsupportedOperationException(); }
	public float getRecentlyGeneratedBeamHeight(float tickProgress) { throw new UnsupportedOperationException(); }
	public float getCooldownBeamHeight(float tickProgress) { throw new UnsupportedOperationException(); }
	public BlockEntityUpdateS2CPacket toUpdatePacket() { throw new UnsupportedOperationException(); }
	public NbtCompound toInitialChunkDataNbt(RegistryWrapper.WrapperLookup registries) { throw new UnsupportedOperationException(); }
	public static void startTeleportCooldown(World world, BlockPos pos, BlockState state, EndGatewayBlockEntity blockEntity) { throw new UnsupportedOperationException(); }
	public boolean onSyncedBlockEvent(int type, int data) { throw new UnsupportedOperationException(); }
	public Vec3d getOrCreateExitPortalPos(ServerWorld world, BlockPos pos) { throw new UnsupportedOperationException(); }
	private static BlockPos findBestPortalExitPos(World world, BlockPos pos) { throw new UnsupportedOperationException(); }
	private static BlockPos setupExitPortalLocation(ServerWorld world, BlockPos pos) { throw new UnsupportedOperationException(); }
	private static Vec3d findTeleportLocation(ServerWorld world, BlockPos pos) { throw new UnsupportedOperationException(); }
	private static boolean isChunkEmpty(ServerWorld world, Vec3d pos) { throw new UnsupportedOperationException(); }
	private static BlockPos findExitPortalPos(BlockView world, BlockPos pos, int searchRadius, boolean force) { throw new UnsupportedOperationException(); }
	private static WorldChunk getChunk(World world, Vec3d pos) { throw new UnsupportedOperationException(); }
	private static BlockPos findPortalPosition(WorldChunk chunk) { throw new UnsupportedOperationException(); }
	private static void createPortal(ServerWorld world, BlockPos pos, EndGatewayFeatureConfig config) { throw new UnsupportedOperationException(); }
	public boolean shouldDrawSide(Direction direction) { throw new UnsupportedOperationException(); }
	public int getDrawnSidesCount() { throw new UnsupportedOperationException(); }
	public void setExitPortalPos(BlockPos pos, boolean exactTeleport) { throw new UnsupportedOperationException(); }
	public EndGatewayBlockEntity() {}
}
