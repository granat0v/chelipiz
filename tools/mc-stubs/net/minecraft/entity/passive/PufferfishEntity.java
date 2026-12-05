package net.minecraft.entity.passive;

import net.minecraft.entity.EntityDimensions;
import net.minecraft.entity.EntityPose;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.TargetPredicate;
import net.minecraft.entity.ai.goal.Goal;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.s2c.play.GameStateChangeS2CPacket;
import net.minecraft.registry.tag.EntityTypeTags;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.world.World;
import java.util.List;

public class PufferfishEntity extends FishEntity {
	private static TrackedData<Integer> PUFF_STATE;
	public int inflateTicks;
	public int deflateTicks;
	private static TargetPredicate.EntityPredicate BLOW_UP_FILTER;
	static TargetPredicate BLOW_UP_TARGET_PREDICATE;
	public static int NOT_PUFFED;
	public static int SEMI_PUFFED;
	public static int FULLY_PUFFED;
	private static int DEFAULT_PUFF_STATE;
	public PufferfishEntity(EntityType<? extends PufferfishEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	protected void initDataTracker(DataTracker.Builder builder) { throw new UnsupportedOperationException(); }
	public int getPuffState() { throw new UnsupportedOperationException(); }
	public void setPuffState(int puffState) { throw new UnsupportedOperationException(); }
	public void onTrackedDataSet(TrackedData<?> data) { throw new UnsupportedOperationException(); }
	protected void writeCustomData(WriteView view) { throw new UnsupportedOperationException(); }
	protected void readCustomData(ReadView view) { throw new UnsupportedOperationException(); }
	public ItemStack getBucketItem() { throw new UnsupportedOperationException(); }
	protected void initGoals() { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public void tickMovement() { throw new UnsupportedOperationException(); }
	private void sting(ServerWorld world, MobEntity target) { throw new UnsupportedOperationException(); }
	public void onPlayerCollision(PlayerEntity player) { throw new UnsupportedOperationException(); }
	protected SoundEvent getDeathSound() { throw new UnsupportedOperationException(); }
	protected SoundEvent getHurtSound(DamageSource source) { throw new UnsupportedOperationException(); }
	protected SoundEvent getFlopSound() { throw new UnsupportedOperationException(); }
	public EntityDimensions getBaseDimensions(EntityPose pose) { throw new UnsupportedOperationException(); }
	private static float getScaleForPuffState(int puffState) { throw new UnsupportedOperationException(); }
	static class InflateGoal extends Goal {
		private PufferfishEntity pufferfish;
		public InflateGoal(PufferfishEntity pufferfish) { throw new UnsupportedOperationException(); }
		public boolean canStart() { throw new UnsupportedOperationException(); }
		public void start() { throw new UnsupportedOperationException(); }
		public void stop() { throw new UnsupportedOperationException(); }
		public InflateGoal() {}
	}
	public PufferfishEntity() {}
}
