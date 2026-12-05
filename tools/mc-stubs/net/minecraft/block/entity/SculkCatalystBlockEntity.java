package net.minecraft.block.entity;

import com.google.common.annotations.VisibleForTesting;
import net.minecraft.advancement.criterion.Criteria;
import net.minecraft.block.BlockState;
import net.minecraft.block.SculkCatalystBlock;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.Nullables;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.World;
import net.minecraft.world.event.BlockPositionSource;
import net.minecraft.world.event.GameEvent;
import net.minecraft.world.event.PositionSource;
import net.minecraft.world.event.listener.GameEventListener;

public class SculkCatalystBlockEntity extends BlockEntity implements GameEventListener.Holder<SculkCatalystBlockEntity.Listener> {
	private SculkCatalystBlockEntity.Listener eventListener;
	public SculkCatalystBlockEntity(BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	public static void tick(World world, BlockPos pos, BlockState state, SculkCatalystBlockEntity blockEntity) { throw new UnsupportedOperationException(); }
	protected void readData(ReadView view) { throw new UnsupportedOperationException(); }
	protected void writeData(WriteView view) { throw new UnsupportedOperationException(); }
	public SculkCatalystBlockEntity.Listener getEventListener() { throw new UnsupportedOperationException(); }
	public static class Listener implements GameEventListener {
		public static int RANGE;
		public SculkSpreadManager spreadManager;
		private BlockState state;
		private PositionSource positionSource;
		public Listener(BlockState state, PositionSource positionSource) { throw new UnsupportedOperationException(); }
		public PositionSource getPositionSource() { throw new UnsupportedOperationException(); }
		public int getRange() { throw new UnsupportedOperationException(); }
		public GameEventListener.TriggerOrder getTriggerOrder() { throw new UnsupportedOperationException(); }
		public boolean listen(ServerWorld world, RegistryEntry<GameEvent> event, GameEvent.Emitter emitter, Vec3d emitterPos) { throw new UnsupportedOperationException(); }
		public SculkSpreadManager getSpreadManager() { throw new UnsupportedOperationException(); }
		private void bloom(ServerWorld world, BlockPos pos, BlockState state, Random random) { throw new UnsupportedOperationException(); }
		private void triggerCriteria(World world, LivingEntity deadEntity) { throw new UnsupportedOperationException(); }
		public Listener() {}
	}
	public SculkCatalystBlockEntity() {}
}
