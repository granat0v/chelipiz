package net.minecraft.entity.passive;

import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.entity.*;
import net.minecraft.entity.ai.goal.*;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.particle.ParticleEffect;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.predicate.entity.EntityPredicates;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.*;
import org.jspecify.annotations.Nullable;
import java.util.function.Predicate;

public class OcelotEntity extends AnimalEntity {
	public static double CROUCHING_SPEED;
	public static double NORMAL_SPEED;
	public static double SPRINTING_SPEED;
	private static TrackedData<Boolean> TRUSTING;
	private OcelotEntity.FleeGoal<PlayerEntity> fleeGoal;
	private OcelotEntity.OcelotTemptGoal temptGoal;
	public OcelotEntity(EntityType<? extends OcelotEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	boolean isTrusting() { throw new UnsupportedOperationException(); }
	private void setTrusting(boolean trusting) { throw new UnsupportedOperationException(); }
	protected void writeCustomData(WriteView view) { throw new UnsupportedOperationException(); }
	protected void readCustomData(ReadView view) { throw new UnsupportedOperationException(); }
	protected void initDataTracker(DataTracker.Builder builder) { throw new UnsupportedOperationException(); }
	protected void initGoals() { throw new UnsupportedOperationException(); }
	public void mobTick(ServerWorld world) { throw new UnsupportedOperationException(); }
	public boolean canImmediatelyDespawn(double distanceSquared) { throw new UnsupportedOperationException(); }
	public static DefaultAttributeContainer.Builder createOcelotAttributes() { throw new UnsupportedOperationException(); }
	protected SoundEvent getAmbientSound() { throw new UnsupportedOperationException(); }
	public int getMinAmbientSoundDelay() { throw new UnsupportedOperationException(); }
	protected SoundEvent getHurtSound(DamageSource source) { throw new UnsupportedOperationException(); }
	protected SoundEvent getDeathSound() { throw new UnsupportedOperationException(); }
	public ActionResult interactMob(PlayerEntity player, Hand hand) { throw new UnsupportedOperationException(); }
	public void handleStatus(byte status) { throw new UnsupportedOperationException(); }
	private void showEmoteParticle(boolean positive) { throw new UnsupportedOperationException(); }
	protected void updateFleeing() { throw new UnsupportedOperationException(); }
	public OcelotEntity createChild(ServerWorld serverWorld, PassiveEntity passiveEntity) { throw new UnsupportedOperationException(); }
	public boolean isBreedingItem(ItemStack stack) { throw new UnsupportedOperationException(); }
	public static boolean canSpawn(EntityType<OcelotEntity> type, WorldAccess world, SpawnReason spawnReason, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	public boolean canSpawn(WorldView world) { throw new UnsupportedOperationException(); }
	public EntityData initialize(ServerWorldAccess world, LocalDifficulty difficulty, SpawnReason spawnReason, EntityData entityData) { throw new UnsupportedOperationException(); }
	public Vec3d getLeashOffset() { throw new UnsupportedOperationException(); }
	public boolean bypassesSteppingEffects() { throw new UnsupportedOperationException(); }
	static class FleeGoal<T> extends FleeEntityGoal<T> {
		private OcelotEntity ocelot;
		public FleeGoal(OcelotEntity ocelot, Class<T> fleeFromType, float distance, double slowSpeed, double fastSpeed) { throw new UnsupportedOperationException(); }
		public boolean canStart() { throw new UnsupportedOperationException(); }
		public boolean shouldContinue() { throw new UnsupportedOperationException(); }
		public FleeGoal() {}
	}
	static class OcelotTemptGoal extends TemptGoal {
		private OcelotEntity ocelot;
		public OcelotTemptGoal(OcelotEntity ocelot, double speed, Predicate<ItemStack> foodPredicate, boolean canBeScared) { throw new UnsupportedOperationException(); }
		protected boolean canBeScared() { throw new UnsupportedOperationException(); }
		public OcelotTemptGoal() {}
	}
	public OcelotEntity() {}
}
