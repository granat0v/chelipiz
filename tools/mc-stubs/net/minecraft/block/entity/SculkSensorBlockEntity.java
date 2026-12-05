package net.minecraft.block.entity;

import net.minecraft.block.BlockState;
import net.minecraft.block.SculkSensorBlock;
import net.minecraft.entity.Entity;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.event.BlockPositionSource;
import net.minecraft.world.event.GameEvent;
import net.minecraft.world.event.PositionSource;
import net.minecraft.world.event.Vibrations;
import net.minecraft.world.event.listener.GameEventListener;
import org.jspecify.annotations.Nullable;

public class SculkSensorBlockEntity extends BlockEntity implements GameEventListener.Holder<Vibrations.VibrationListener>, Vibrations {
	private Vibrations.ListenerData listenerData;
	private Vibrations.VibrationListener listener;
	private Vibrations.Callback callback;
	private int lastVibrationFrequency;
	public SculkSensorBlockEntity(BlockEntityType<?> blockEntityType, BlockPos blockPos, BlockState blockState) { throw new UnsupportedOperationException(); }
	public SculkSensorBlockEntity(BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	public Vibrations.Callback createCallback() { throw new UnsupportedOperationException(); }
	protected void readData(ReadView view) { throw new UnsupportedOperationException(); }
	protected void writeData(WriteView view) { throw new UnsupportedOperationException(); }
	public Vibrations.ListenerData getVibrationListenerData() { throw new UnsupportedOperationException(); }
	public Vibrations.Callback getVibrationCallback() { throw new UnsupportedOperationException(); }
	public int getLastVibrationFrequency() { throw new UnsupportedOperationException(); }
	public void setLastVibrationFrequency(int lastVibrationFrequency) { throw new UnsupportedOperationException(); }
	public Vibrations.VibrationListener getEventListener() { throw new UnsupportedOperationException(); }
	protected class VibrationCallback implements Vibrations.Callback {
		public static int RANGE;
		protected BlockPos pos;
		private PositionSource positionSource;
		public VibrationCallback(BlockPos pos) { throw new UnsupportedOperationException(); }
		public int getRange() { throw new UnsupportedOperationException(); }
		public PositionSource getPositionSource() { throw new UnsupportedOperationException(); }
		public boolean triggersAvoidCriterion() { throw new UnsupportedOperationException(); }
		public boolean accepts(ServerWorld world, BlockPos pos, RegistryEntry<GameEvent> event, GameEvent.Emitter emitter) { throw new UnsupportedOperationException(); }
		public void accept(ServerWorld world, BlockPos pos, RegistryEntry<GameEvent> event, Entity sourceEntity, Entity entity, float distance) { throw new UnsupportedOperationException(); }
		public void onListen() { throw new UnsupportedOperationException(); }
		public boolean requiresTickingChunksAround() { throw new UnsupportedOperationException(); }
		public VibrationCallback() {}
	}
	public SculkSensorBlockEntity() {}
}
