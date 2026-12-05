package net.minecraft.block.entity;

import net.minecraft.block.BlockState;
import net.minecraft.block.CalibratedSculkSensorBlock;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.World;
import net.minecraft.world.event.GameEvent;
import net.minecraft.world.event.Vibrations;
import org.jspecify.annotations.Nullable;

public class CalibratedSculkSensorBlockEntity extends SculkSensorBlockEntity {
	private static int CALIBRATED_RANGE;
	public CalibratedSculkSensorBlockEntity(BlockPos blockPos, BlockState blockState) { throw new UnsupportedOperationException(); }
	public Vibrations.Callback createCallback() { throw new UnsupportedOperationException(); }
	protected class Callback extends SculkSensorBlockEntity.VibrationCallback {
		public Callback(BlockPos pos) { throw new UnsupportedOperationException(); }
		public int getRange() { throw new UnsupportedOperationException(); }
		public boolean accepts(ServerWorld world, BlockPos pos, RegistryEntry<GameEvent> event, GameEvent.Emitter emitter) { throw new UnsupportedOperationException(); }
		private int getCalibrationFrequency(World world, BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
		public Callback() {}
	}
	public CalibratedSculkSensorBlockEntity() {}
}
