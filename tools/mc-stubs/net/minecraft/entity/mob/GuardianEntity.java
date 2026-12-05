package net.minecraft.entity.mob;

import net.minecraft.entity.*;
import net.minecraft.entity.ai.TargetPredicate;
import net.minecraft.entity.ai.control.LookControl;
import net.minecraft.entity.ai.control.MoveControl;
import net.minecraft.entity.ai.goal.*;
import net.minecraft.entity.ai.pathing.EntityNavigation;
import net.minecraft.entity.ai.pathing.PathNodeType;
import net.minecraft.entity.ai.pathing.SwimNavigation;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.damage.DamageTypes;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.passive.AxolotlEntity;
import net.minecraft.entity.passive.SquidEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.registry.tag.DamageTypeTags;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.Difficulty;
import net.minecraft.world.World;
import net.minecraft.world.WorldAccess;
import net.minecraft.world.WorldView;
import org.jspecify.annotations.Nullable;
import java.util.EnumSet;

public class GuardianEntity extends HostileEntity {
	protected static int WARMUP_TIME;
	private static TrackedData<Boolean> SPIKES_RETRACTED;
	private static TrackedData<Integer> BEAM_TARGET_ID;
	private float tailAngle;
	private float lastTailAngle;
	private float spikesExtensionRate;
	private float spikesExtension;
	private float lastSpikesExtension;
	private LivingEntity cachedBeamTarget;
	private int beamTicks;
	private boolean flopping;
	protected WanderAroundGoal wanderGoal;
	public GuardianEntity(EntityType<? extends GuardianEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	protected void initGoals() { throw new UnsupportedOperationException(); }
	public static DefaultAttributeContainer.Builder createGuardianAttributes() { throw new UnsupportedOperationException(); }
	protected EntityNavigation createNavigation(World world) { throw new UnsupportedOperationException(); }
	protected void initDataTracker(DataTracker.Builder builder) { throw new UnsupportedOperationException(); }
	public boolean areSpikesRetracted() { throw new UnsupportedOperationException(); }
	void setSpikesRetracted(boolean retracted) { throw new UnsupportedOperationException(); }
	public int getWarmupTime() { throw new UnsupportedOperationException(); }
	void setBeamTarget(int entityId) { throw new UnsupportedOperationException(); }
	public boolean hasBeamTarget() { throw new UnsupportedOperationException(); }
	public LivingEntity getBeamTarget() { throw new UnsupportedOperationException(); }
	public void onTrackedDataSet(TrackedData<?> data) { throw new UnsupportedOperationException(); }
	public int getMinAmbientSoundDelay() { throw new UnsupportedOperationException(); }
	protected SoundEvent getAmbientSound() { throw new UnsupportedOperationException(); }
	protected SoundEvent getHurtSound(DamageSource source) { throw new UnsupportedOperationException(); }
	protected SoundEvent getDeathSound() { throw new UnsupportedOperationException(); }
	protected Entity.MoveEffect getMoveEffect() { throw new UnsupportedOperationException(); }
	public float getPathfindingFavor(BlockPos pos, WorldView world) { throw new UnsupportedOperationException(); }
	public void tickMovement() { throw new UnsupportedOperationException(); }
	protected SoundEvent getFlopSound() { throw new UnsupportedOperationException(); }
	public float getTailAngle(float tickProgress) { throw new UnsupportedOperationException(); }
	public float getSpikesExtension(float tickProgress) { throw new UnsupportedOperationException(); }
	public float getBeamProgress(float tickProgress) { throw new UnsupportedOperationException(); }
	public float getBeamTicks() { throw new UnsupportedOperationException(); }
	public boolean canSpawn(WorldView world) { throw new UnsupportedOperationException(); }
	public static boolean canSpawn(EntityType<? extends GuardianEntity> type, WorldAccess world, SpawnReason spawnReason, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	public boolean damage(ServerWorld world, DamageSource source, float amount) { throw new UnsupportedOperationException(); }
	public int getMaxLookPitchChange() { throw new UnsupportedOperationException(); }
	protected void travelInWater(Vec3d movementInput, double gravity, boolean falling, double y) { throw new UnsupportedOperationException(); }
	static class FireBeamGoal extends Goal {
		private GuardianEntity guardian;
		private int beamTicks;
		private boolean elder;
		public FireBeamGoal(GuardianEntity guardian) { throw new UnsupportedOperationException(); }
		public boolean canStart() { throw new UnsupportedOperationException(); }
		public boolean shouldContinue() { throw new UnsupportedOperationException(); }
		public void start() { throw new UnsupportedOperationException(); }
		public void stop() { throw new UnsupportedOperationException(); }
		public boolean shouldRunEveryTick() { throw new UnsupportedOperationException(); }
		public void tick() { throw new UnsupportedOperationException(); }
		public FireBeamGoal() {}
	}
	static class GuardianMoveControl extends MoveControl {
		private GuardianEntity guardian;
		public GuardianMoveControl(GuardianEntity guardian) { throw new UnsupportedOperationException(); }
		public void tick() { throw new UnsupportedOperationException(); }
		public GuardianMoveControl() {}
	}
	static class GuardianTargetPredicate implements TargetPredicate.EntityPredicate {
		private GuardianEntity owner;
		public GuardianTargetPredicate(GuardianEntity owner) { throw new UnsupportedOperationException(); }
		public boolean test(LivingEntity livingEntity, ServerWorld serverWorld) { throw new UnsupportedOperationException(); }
		public GuardianTargetPredicate() {}
	}
	public GuardianEntity() {}
}
