package net.minecraft.world.event;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap;
import net.minecraft.advancement.criterion.Criteria;
import net.minecraft.entity.Entity;
import net.minecraft.particle.VibrationParticleEffect;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.GameEventTags;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.Util;
import net.minecraft.util.dynamic.Codecs;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.BlockStateRaycastContext;
import net.minecraft.world.World;
import net.minecraft.world.event.listener.GameEventListener;
import net.minecraft.world.event.listener.Vibration;
import net.minecraft.world.event.listener.VibrationSelector;
import org.jspecify.annotations.Nullable;
import java.util.List;
import java.util.Optional;
import java.util.function.ToIntFunction;

public interface Vibrations {
	public static final int MAX_SIGNAL_STRENGTH = 0;
	public static final int DEFAULT_FREQUENCY = 0;
	public static final List<RegistryKey<GameEvent>> RESONATIONS = null;
	public static final ToIntFunction<RegistryKey<GameEvent>> FREQUENCIES = null;
	ListenerData getVibrationListenerData();
	Callback getVibrationCallback();
	static int getFrequency(RegistryEntry<GameEvent> gameEvent) { throw new UnsupportedOperationException(); }
	static int getFrequency(RegistryKey<GameEvent> gameEvent) { throw new UnsupportedOperationException(); }
	static RegistryKey<GameEvent> getResonation(int frequency) { throw new UnsupportedOperationException(); }
	static int getSignalStrength(float distance, int range) { throw new UnsupportedOperationException(); }
	interface Callback {
		int getRange();
		PositionSource getPositionSource();
		boolean accepts(ServerWorld world, BlockPos pos, RegistryEntry<GameEvent> event, GameEvent.Emitter emitter);
		void accept(ServerWorld world, BlockPos pos, RegistryEntry<GameEvent> event, Entity sourceEntity, Entity entity, float distance);
		default TagKey<GameEvent> getTag() { throw new UnsupportedOperationException(); }
		default boolean triggersAvoidCriterion() { throw new UnsupportedOperationException(); }
		default boolean requiresTickingChunksAround() { throw new UnsupportedOperationException(); }
		default int getDelay(float distance) { throw new UnsupportedOperationException(); }
		default boolean canAccept(RegistryEntry<GameEvent> gameEvent, GameEvent.Emitter emitter) { throw new UnsupportedOperationException(); }
		default void onListen() { throw new UnsupportedOperationException(); }
	}
	final class ListenerData {
		public static String LISTENER_NBT_KEY;
		public static Codec<ListenerData> CODEC;
		public Vibration vibration;
		private int delay;
		public VibrationSelector vibrationSelector;
		private boolean spawnParticle;
		public ListenerData(Vibration vibration, VibrationSelector vibrationSelector, int delay, boolean spawnParticle) { throw new UnsupportedOperationException(); }
		public ListenerData() { throw new UnsupportedOperationException(); }
		public VibrationSelector getSelector() { throw new UnsupportedOperationException(); }
		public Vibration getVibration() { throw new UnsupportedOperationException(); }
		public void setVibration(Vibration vibration) { throw new UnsupportedOperationException(); }
		public int getDelay() { throw new UnsupportedOperationException(); }
		public void setDelay(int delay) { throw new UnsupportedOperationException(); }
		public void tickDelay() { throw new UnsupportedOperationException(); }
		public boolean shouldSpawnParticle() { throw new UnsupportedOperationException(); }
		public void setSpawnParticle(boolean spawnParticle) { throw new UnsupportedOperationException(); }
	}
	interface Ticker {
		static void tick(World world, ListenerData listenerData, Callback callback) { throw new UnsupportedOperationException(); }
		private static void tryListen(ServerWorld world, ListenerData listenerData, Callback callback) { throw new UnsupportedOperationException(); }
		private static void spawnVibrationParticle(ServerWorld world, ListenerData listenerData, Callback callback) { throw new UnsupportedOperationException(); }
		private static boolean accept(ServerWorld world, ListenerData listenerData, Callback callback, Vibration vibration) { throw new UnsupportedOperationException(); }
		private static boolean areChunksTickingAround(World world, BlockPos pos) { throw new UnsupportedOperationException(); }
	}
	class VibrationListener implements GameEventListener {
		private Vibrations receiver;
		public VibrationListener(Vibrations receiver) { throw new UnsupportedOperationException(); }
		public PositionSource getPositionSource() { throw new UnsupportedOperationException(); }
		public int getRange() { throw new UnsupportedOperationException(); }
		public boolean listen(ServerWorld world, RegistryEntry<GameEvent> event, GameEvent.Emitter emitter, Vec3d emitterPos) { throw new UnsupportedOperationException(); }
		public void forceListen(ServerWorld world, RegistryEntry<GameEvent> event, GameEvent.Emitter emitter, Vec3d emitterPos) { throw new UnsupportedOperationException(); }
		private void listen(ServerWorld world, ListenerData listenerData, RegistryEntry<GameEvent> event, GameEvent.Emitter emitter, Vec3d emitterPos, Vec3d listenerPos) { throw new UnsupportedOperationException(); }
		public static float getTravelDelay(BlockPos emitterPos, BlockPos listenerPos) { throw new UnsupportedOperationException(); }
		private static boolean isOccluded(World world, Vec3d emitterPos, Vec3d listenerPos) { throw new UnsupportedOperationException(); }
		public VibrationListener() {}
	}
}
