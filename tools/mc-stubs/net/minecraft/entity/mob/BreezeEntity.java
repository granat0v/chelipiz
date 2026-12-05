package net.minecraft.entity.mob;

import com.mojang.serialization.Dynamic;
import net.minecraft.block.BlockRenderType;
import net.minecraft.block.BlockState;
import net.minecraft.entity.*;
import net.minecraft.entity.ai.brain.Brain;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.entity.ai.pathing.PathNodeType;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.projectile.ProjectileEntity;
import net.minecraft.particle.BlockStateParticleEffect;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.registry.tag.EntityTypeTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.profiler.Profiler;
import net.minecraft.util.profiler.Profilers;
import net.minecraft.world.World;
import net.minecraft.world.debug.DebugSubscriptionTypes;
import net.minecraft.world.debug.DebugTrackable;
import net.minecraft.world.debug.data.BreezeDebugData;
import org.jspecify.annotations.Nullable;
import java.util.Optional;

public class BreezeEntity extends HostileEntity {
	private static int ANIMATION_TICKS;
	private static int MIN_PARTICLE_COUNT;
	private static int SOUND_INTERVAL_TICKS;
	private static int JUMP_PARTICLE_COUNT;
	private static int MAX_JUMP_PARTICLE_COUNT;
	private static int WHIRL_SOUND_TICKS;
	private static float MOVEMENT_SPEED;
	private static int MIN_WHIRL_SOUND_INTERVAL;
	private static int MAX_WHIRL_SOUND_INTERVAL;
	public AnimationState idleAnimationState;
	public AnimationState slidingAnimationState;
	public AnimationState slidingBackAnimationState;
	public AnimationState longJumpingAnimationState;
	public AnimationState shootingAnimationState;
	public AnimationState inhalingAnimationState;
	private int longJumpingParticleAddCount;
	private int ticksUntilWhirlSound;
	private static ProjectileDeflection PROJECTILE_DEFLECTOR;
	public static DefaultAttributeContainer.Builder createBreezeAttributes() { throw new UnsupportedOperationException(); }
	public BreezeEntity(EntityType<? extends HostileEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	protected Brain<?> deserializeBrain(Dynamic<?> dynamic) { throw new UnsupportedOperationException(); }
	public Brain<BreezeEntity> getBrain() { throw new UnsupportedOperationException(); }
	protected Brain.Profile<BreezeEntity> createBrainProfile() { throw new UnsupportedOperationException(); }
	public void onTrackedDataSet(TrackedData<?> data) { throw new UnsupportedOperationException(); }
	private void stopAnimations() { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public BreezeEntity resetLongJumpingParticleAddCount() { throw new UnsupportedOperationException(); }
	public void addLongJumpingParticles() { throw new UnsupportedOperationException(); }
	public void addBlockParticles(int count) { throw new UnsupportedOperationException(); }
	public void playAmbientSound() { throw new UnsupportedOperationException(); }
	public void playWhirlSound() { throw new UnsupportedOperationException(); }
	public ProjectileDeflection getProjectileDeflection(ProjectileEntity projectile) { throw new UnsupportedOperationException(); }
	public SoundCategory getSoundCategory() { throw new UnsupportedOperationException(); }
	protected SoundEvent getDeathSound() { throw new UnsupportedOperationException(); }
	protected SoundEvent getHurtSound(DamageSource source) { throw new UnsupportedOperationException(); }
	protected SoundEvent getAmbientSound() { throw new UnsupportedOperationException(); }
	public Optional<LivingEntity> getHurtBy() { throw new UnsupportedOperationException(); }
	public boolean isWithinShortRange(Vec3d pos) { throw new UnsupportedOperationException(); }
	protected void mobTick(ServerWorld world) { throw new UnsupportedOperationException(); }
	public boolean canTarget(EntityType<?> type) { throw new UnsupportedOperationException(); }
	public int getMaxHeadRotation() { throw new UnsupportedOperationException(); }
	public int getMaxLookYawChange() { throw new UnsupportedOperationException(); }
	public double getChargeY() { throw new UnsupportedOperationException(); }
	public boolean isInvulnerableTo(ServerWorld world, DamageSource source) { throw new UnsupportedOperationException(); }
	public double getSwimHeight() { throw new UnsupportedOperationException(); }
	public boolean handleFallDamage(double fallDistance, float damagePerDistance, DamageSource damageSource) { throw new UnsupportedOperationException(); }
	protected Entity.MoveEffect getMoveEffect() { throw new UnsupportedOperationException(); }
	public LivingEntity getTarget() { throw new UnsupportedOperationException(); }
	public void registerTracking(ServerWorld world, DebugTrackable.Tracker tracker) { throw new UnsupportedOperationException(); }
	public BreezeEntity() {}
}
