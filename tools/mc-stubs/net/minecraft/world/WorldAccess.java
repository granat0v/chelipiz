package net.minecraft.world;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.entity.Entity;
import net.minecraft.particle.ParticleEffect;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.server.MinecraftServer;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.block.NeighborUpdater;
import net.minecraft.world.chunk.ChunkManager;
import net.minecraft.world.event.GameEvent;
import net.minecraft.world.tick.OrderedTick;
import net.minecraft.world.tick.ScheduledTickView;
import net.minecraft.world.tick.TickPriority;
import org.jspecify.annotations.Nullable;

public interface WorldAccess extends RegistryWorldView, WorldView, ScheduledTickView {
	long getTickOrder();
	default <T>OrderedTick<T> createOrderedTick(BlockPos pos, T type, int delay, TickPriority priority) { throw new UnsupportedOperationException(); }
	default <T>OrderedTick<T> createOrderedTick(BlockPos pos, T type, int delay) { throw new UnsupportedOperationException(); }
	WorldProperties getLevelProperties();
	default long getTime() { throw new UnsupportedOperationException(); }
	MinecraftServer getServer();
	default Difficulty getDifficulty() { throw new UnsupportedOperationException(); }
	ChunkManager getChunkManager();
	default boolean isChunkLoaded(int chunkX, int chunkZ) { throw new UnsupportedOperationException(); }
	Random getRandom();
	default void updateNeighbors(BlockPos pos, Block block) { throw new UnsupportedOperationException(); }
	default void replaceWithStateForNeighborUpdate(Direction direction, BlockPos pos, BlockPos neighborPos, BlockState neighborState, int flags, int maxUpdateDepth) { throw new UnsupportedOperationException(); }
	default void playSound(Entity source, BlockPos pos, SoundEvent sound, SoundCategory category) { throw new UnsupportedOperationException(); }
	void playSound(Entity source, BlockPos pos, SoundEvent sound, SoundCategory category, float volume, float pitch);
	void addParticleClient(ParticleEffect parameters, double x, double y, double z, double velocityX, double velocityY, double velocityZ);
	void syncWorldEvent(Entity source, int eventId, BlockPos pos, int data);
	default void syncWorldEvent(int eventId, BlockPos pos, int data) { throw new UnsupportedOperationException(); }
	void emitGameEvent(RegistryEntry<GameEvent> event, Vec3d emitterPos, GameEvent.Emitter emitter);
	default void emitGameEvent(Entity entity, RegistryEntry<GameEvent> event, Vec3d pos) { throw new UnsupportedOperationException(); }
	default void emitGameEvent(Entity entity, RegistryEntry<GameEvent> event, BlockPos pos) { throw new UnsupportedOperationException(); }
	default void emitGameEvent(RegistryEntry<GameEvent> event, BlockPos pos, GameEvent.Emitter emitter) { throw new UnsupportedOperationException(); }
	default void emitGameEvent(RegistryKey<GameEvent> event, BlockPos pos, GameEvent.Emitter emitter) { throw new UnsupportedOperationException(); }
}
