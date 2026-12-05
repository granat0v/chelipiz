package net.minecraft.entity.passive;

import net.minecraft.entity.*;
import net.minecraft.entity.ai.TargetPredicate;
import net.minecraft.entity.ai.goal.ActiveTargetGoal;
import net.minecraft.entity.ai.goal.EscapeDangerGoal;
import net.minecraft.entity.ai.goal.Goal;
import net.minecraft.entity.ai.goal.TrackTargetGoal;
import net.minecraft.entity.mob.IllagerEntity;
import net.minecraft.entity.mob.ZombieEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.world.LocalDifficulty;
import net.minecraft.world.ServerWorldAccess;
import net.minecraft.world.World;
import org.jspecify.annotations.Nullable;
import java.util.EnumSet;

public class TraderLlamaEntity extends LlamaEntity {
	private static int DEFAULT_DESPAWN_DELAY;
	private int despawnDelay;
	public TraderLlamaEntity(EntityType<? extends TraderLlamaEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	public boolean isTrader() { throw new UnsupportedOperationException(); }
	protected LlamaEntity createChild() { throw new UnsupportedOperationException(); }
	protected void writeCustomData(WriteView view) { throw new UnsupportedOperationException(); }
	protected void readCustomData(ReadView view) { throw new UnsupportedOperationException(); }
	protected void initGoals() { throw new UnsupportedOperationException(); }
	public void setDespawnDelay(int despawnDelay) { throw new UnsupportedOperationException(); }
	protected void putPlayerOnBack(PlayerEntity player) { throw new UnsupportedOperationException(); }
	public void tickMovement() { throw new UnsupportedOperationException(); }
	private void tryDespawn() { throw new UnsupportedOperationException(); }
	private boolean canDespawn() { throw new UnsupportedOperationException(); }
	private boolean heldByTrader() { throw new UnsupportedOperationException(); }
	private boolean leashedByPlayer() { throw new UnsupportedOperationException(); }
	public EntityData initialize(ServerWorldAccess world, LocalDifficulty difficulty, SpawnReason spawnReason, EntityData entityData) { throw new UnsupportedOperationException(); }
	protected static class DefendTraderGoal extends TrackTargetGoal {
		private LlamaEntity llama;
		private LivingEntity offender;
		private int traderLastAttackedTime;
		public DefendTraderGoal(LlamaEntity llama) { throw new UnsupportedOperationException(); }
		public boolean canStart() { throw new UnsupportedOperationException(); }
		public void start() { throw new UnsupportedOperationException(); }
		public DefendTraderGoal() {}
	}
	public TraderLlamaEntity() {}
}
