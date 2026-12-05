package net.minecraft.world.chunk;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.Maps;
import com.mojang.logging.LogUtils;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.shorts.ShortList;
import net.minecraft.block.*;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.BlockEntityTicker;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.entity.Entity;
import net.minecraft.fluid.Fluid;
import net.minecraft.fluid.FluidState;
import net.minecraft.fluid.Fluids;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.packet.s2c.play.ChunkData;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.server.world.ChunkLevelType;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.storage.NbtReadView;
import net.minecraft.structure.StructurePiece;
import net.minecraft.structure.StructureStart;
import net.minecraft.util.ErrorReporter;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.crash.CrashReport;
import net.minecraft.util.crash.CrashReportSection;
import net.minecraft.util.math.BlockBox;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.ChunkSectionPos;
import net.minecraft.util.profiler.Profiler;
import net.minecraft.util.profiler.Profilers;
import net.minecraft.world.Heightmap;
import net.minecraft.world.World;
import net.minecraft.world.chunk.light.ChunkLightProvider;
import net.minecraft.world.debug.DebugSubscriptionTypes;
import net.minecraft.world.debug.DebugTrackable;
import net.minecraft.world.debug.data.StructureDebugData;
import net.minecraft.world.event.listener.GameEventDispatcher;
import net.minecraft.world.event.listener.GameEventListener;
import net.minecraft.world.event.listener.SimpleGameEventDispatcher;
import net.minecraft.world.gen.chunk.BlendingData;
import net.minecraft.world.gen.chunk.DebugChunkGenerator;
import net.minecraft.world.tick.BasicTickScheduler;
import net.minecraft.world.tick.ChunkTickScheduler;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.function.Consumer;
import java.util.function.Supplier;

public class WorldChunk extends Chunk implements DebugTrackable {
	private static int DEBUG_BARRIER_Y;
	private static int DEBUG_GENERATOR_Y;
	private static int FLAG_NO_NEIGHBOR_UPDATE;
	private static int FLAG_FORCE_UPDATE;
	private static int FLAG_NOTIFY_NEIGHBORS;
	private static int POST_PROCESS_FLAGS;
	static Logger LOGGER;
	private static BlockEntityTickInvoker EMPTY_BLOCK_ENTITY_TICKER;
	private Map<BlockPos, WorldChunk.WrappedBlockEntityTickInvoker> blockEntityTickers;
	private boolean loadedToWorld;
	public World world;
	private Supplier<ChunkLevelType> levelTypeProvider;
	private WorldChunk.EntityLoader entityLoader;
	private Int2ObjectMap<GameEventDispatcher> gameEventDispatchers;
	private ChunkTickScheduler<Block> blockTickScheduler;
	private ChunkTickScheduler<Fluid> fluidTickScheduler;
	private WorldChunk.UnsavedListener unsavedListener;
	public WorldChunk(World world, ChunkPos pos) { throw new UnsupportedOperationException(); }
	public WorldChunk(World world, ChunkPos pos, UpgradeData upgradeData, ChunkTickScheduler<Block> blockTickScheduler, ChunkTickScheduler<Fluid> fluidTickScheduler, long inhabitedTime, ChunkSection [] sectionArrayInitializer, WorldChunk.EntityLoader entityLoader, BlendingData blendingData) { throw new UnsupportedOperationException(); }
	public WorldChunk(ServerWorld world, ProtoChunk protoChunk, WorldChunk.EntityLoader entityLoader) { throw new UnsupportedOperationException(); }
	public void setUnsavedListener(WorldChunk.UnsavedListener unsavedListener) { throw new UnsupportedOperationException(); }
	public void markNeedsSaving() { throw new UnsupportedOperationException(); }
	public BasicTickScheduler<Block> getBlockTickScheduler() { throw new UnsupportedOperationException(); }
	public BasicTickScheduler<Fluid> getFluidTickScheduler() { throw new UnsupportedOperationException(); }
	public Chunk.TickSchedulers getTickSchedulers(long time) { throw new UnsupportedOperationException(); }
	public GameEventDispatcher getGameEventDispatcher(int ySectionCoord) { throw new UnsupportedOperationException(); }
	public BlockState getBlockState(BlockPos pos) { throw new UnsupportedOperationException(); }
	private BlockState getDebugWorldBlockState(int x, int y, int z) { throw new UnsupportedOperationException(); }
	public FluidState getFluidState(BlockPos pos) { throw new UnsupportedOperationException(); }
	public FluidState getFluidState(int x, int y, int z) { throw new UnsupportedOperationException(); }
	public BlockState setBlockState(BlockPos pos, BlockState state, int flags) { throw new UnsupportedOperationException(); }
	public void addEntity(Entity entity) { throw new UnsupportedOperationException(); }
	private BlockEntity createBlockEntity(BlockPos pos) { throw new UnsupportedOperationException(); }
	public BlockEntity getBlockEntity(BlockPos pos) { throw new UnsupportedOperationException(); }
	public BlockEntity getBlockEntity(BlockPos pos, WorldChunk.CreationType creationType) { throw new UnsupportedOperationException(); }
	public void addBlockEntity(BlockEntity blockEntity) { throw new UnsupportedOperationException(); }
	private boolean canTickBlockEntities() { throw new UnsupportedOperationException(); }
	boolean canTickBlockEntity(BlockPos pos) { throw new UnsupportedOperationException(); }
	public void setBlockEntity(BlockEntity blockEntity) { throw new UnsupportedOperationException(); }
	public NbtCompound getPackedBlockEntityNbt(BlockPos pos, RegistryWrapper.WrapperLookup registries) { throw new UnsupportedOperationException(); }
	public void removeBlockEntity(BlockPos pos) { throw new UnsupportedOperationException(); }
	private <T extends BlockEntity>void removeGameEventListener(T blockEntity, ServerWorld world) { throw new UnsupportedOperationException(); }
	private void removeGameEventDispatcher(int ySectionCoord) { throw new UnsupportedOperationException(); }
	private void removeBlockEntityTicker(BlockPos pos) { throw new UnsupportedOperationException(); }
	public void loadEntities() { throw new UnsupportedOperationException(); }
	public boolean isEmpty() { throw new UnsupportedOperationException(); }
	public void loadFromPacket(PacketByteBuf buf, Map<Heightmap.Type, long[]> heightmaps, Consumer<ChunkData.BlockEntityVisitor> blockEntityVisitorConsumer) { throw new UnsupportedOperationException(); }
	public void loadBiomeFromPacket(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	public void setLoadedToWorld(boolean loadedToWorld) { throw new UnsupportedOperationException(); }
	public World getWorld() { throw new UnsupportedOperationException(); }
	public Map<BlockPos, BlockEntity> getBlockEntities() { throw new UnsupportedOperationException(); }
	public void runPostProcessing(ServerWorld world) { throw new UnsupportedOperationException(); }
	private BlockEntity loadBlockEntity(BlockPos pos, NbtCompound nbt) { throw new UnsupportedOperationException(); }
	public void disableTickSchedulers(long time) { throw new UnsupportedOperationException(); }
	public void addChunkTickSchedulers(ServerWorld world) { throw new UnsupportedOperationException(); }
	public void removeChunkTickSchedulers(ServerWorld world) { throw new UnsupportedOperationException(); }
	public void registerTracking(ServerWorld world, DebugTrackable.Tracker tracker) { throw new UnsupportedOperationException(); }
	public ChunkStatus getStatus() { throw new UnsupportedOperationException(); }
	public ChunkLevelType getLevelType() { throw new UnsupportedOperationException(); }
	public void setLevelTypeProvider(Supplier<ChunkLevelType> levelTypeProvider) { throw new UnsupportedOperationException(); }
	public void clear() { throw new UnsupportedOperationException(); }
	public void updateAllBlockEntities() { throw new UnsupportedOperationException(); }
	private <T extends BlockEntity>void updateGameEventListener(T blockEntity, ServerWorld world) { throw new UnsupportedOperationException(); }
	private <T extends BlockEntity>void updateTicker(T blockEntity) { throw new UnsupportedOperationException(); }
	private <T extends BlockEntity>BlockEntityTickInvoker wrapTicker(T blockEntity, BlockEntityTicker<T> ticker) { throw new UnsupportedOperationException(); }
	public enum CreationType {
		IMMEDIATE, QUEUED, CHECK;
	}
	class DirectBlockEntityTickInvoker<T> implements BlockEntityTickInvoker {
		private T blockEntity;
		private BlockEntityTicker<T> ticker;
		private boolean hasWarned;
		public DirectBlockEntityTickInvoker(T blockEntity, BlockEntityTicker<T> ticker) { throw new UnsupportedOperationException(); }
		public void tick() { throw new UnsupportedOperationException(); }
		public boolean isRemoved() { throw new UnsupportedOperationException(); }
		public BlockPos getPos() { throw new UnsupportedOperationException(); }
		public String getName() { throw new UnsupportedOperationException(); }
		public String toString() { throw new UnsupportedOperationException(); }
		public DirectBlockEntityTickInvoker() {}
	}
	public interface EntityLoader {
		void run(WorldChunk chunk);
	}
	public interface UnsavedListener {
		void setUnsaved(ChunkPos pos);
	}
	static class WrappedBlockEntityTickInvoker implements BlockEntityTickInvoker {
		private BlockEntityTickInvoker wrapped;
		public WrappedBlockEntityTickInvoker(BlockEntityTickInvoker initialTicker) { throw new UnsupportedOperationException(); }
		void setWrapped(BlockEntityTickInvoker newTicker) { throw new UnsupportedOperationException(); }
		public void tick() { throw new UnsupportedOperationException(); }
		public boolean isRemoved() { throw new UnsupportedOperationException(); }
		public BlockPos getPos() { throw new UnsupportedOperationException(); }
		public String getName() { throw new UnsupportedOperationException(); }
		public String toString() { throw new UnsupportedOperationException(); }
		public WrappedBlockEntityTickInvoker() {}
	}
	public WorldChunk() {}
}
