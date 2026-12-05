package net.minecraft.block.entity;

import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import net.minecraft.block.BlockState;
import net.minecraft.block.SculkShriekerBlock;
import net.minecraft.entity.*;
import net.minecraft.entity.mob.WardenEntity;
import net.minecraft.entity.projectile.ProjectileEntity;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.GameEventTags;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.Util;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.Difficulty;
import net.minecraft.world.World;
import net.minecraft.world.event.BlockPositionSource;
import net.minecraft.world.event.GameEvent;
import net.minecraft.world.event.PositionSource;
import net.minecraft.world.event.Vibrations;
import net.minecraft.world.event.listener.GameEventListener;
import net.minecraft.world.rule.GameRules;
import org.jspecify.annotations.Nullable;
import java.util.OptionalInt;

public class SculkShriekerBlockEntity extends BlockEntity implements GameEventListener.Holder<Vibrations.VibrationListener>, Vibrations {
	private static int WARNING_SOUND_SPREAD;
	private static int WARDEN_SPAWN_TRIES;
	private static int WARDEN_SPAWN_HORIZONTAL_RANGE;
	private static int WARDEN_SPAWN_VERTICAL_RANGE;
	private static int DARKNESS_RANGE;
	private static int SHRIEK_DELAY;
	private static int MAX_WARNING_LEVEL;
	private static Int2ObjectMap<SoundEvent> WARNING_SOUNDS;
	private int warningLevel;
	private Vibrations.Callback vibrationCallback;
	private Vibrations.ListenerData vibrationListenerData;
	private Vibrations.VibrationListener vibrationListener;
	public SculkShriekerBlockEntity(BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	public Vibrations.ListenerData getVibrationListenerData() { throw new UnsupportedOperationException(); }
	public Vibrations.Callback getVibrationCallback() { throw new UnsupportedOperationException(); }
	protected void readData(ReadView view) { throw new UnsupportedOperationException(); }
	protected void writeData(WriteView view) { throw new UnsupportedOperationException(); }
	public static ServerPlayerEntity findResponsiblePlayerFromEntity(Entity entity) { throw new UnsupportedOperationException(); }
	public void shriek(ServerWorld world, ServerPlayerEntity player) { throw new UnsupportedOperationException(); }
	private boolean trySyncWarningLevel(ServerWorld world, ServerPlayerEntity player) { throw new UnsupportedOperationException(); }
	private void shriek(ServerWorld world, Entity entity) { throw new UnsupportedOperationException(); }
	private boolean canWarn(ServerWorld world) { throw new UnsupportedOperationException(); }
	public void onBlockReplaced(BlockPos pos, BlockState oldState) { throw new UnsupportedOperationException(); }
	public void warn(ServerWorld world) { throw new UnsupportedOperationException(); }
	private void playWarningSound(World world) { throw new UnsupportedOperationException(); }
	private boolean trySpawnWarden(ServerWorld world) { throw new UnsupportedOperationException(); }
	public Vibrations.VibrationListener getEventListener() { throw new UnsupportedOperationException(); }
	class VibrationCallback implements Vibrations.Callback {
		private static int RANGE;
		private PositionSource positionSource;
		public int getRange() { throw new UnsupportedOperationException(); }
		public PositionSource getPositionSource() { throw new UnsupportedOperationException(); }
		public TagKey<GameEvent> getTag() { throw new UnsupportedOperationException(); }
		public boolean accepts(ServerWorld world, BlockPos pos, RegistryEntry<GameEvent> event, GameEvent.Emitter emitter) { throw new UnsupportedOperationException(); }
		public void accept(ServerWorld world, BlockPos pos, RegistryEntry<GameEvent> event, Entity sourceEntity, Entity entity, float distance) { throw new UnsupportedOperationException(); }
		public void onListen() { throw new UnsupportedOperationException(); }
		public boolean requiresTickingChunksAround() { throw new UnsupportedOperationException(); }
	}
	public SculkShriekerBlockEntity() {}
}
