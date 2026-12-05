package net.minecraft.entity.mob;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.goal.*;
import net.minecraft.entity.ai.pathing.PathNodeType;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.SmallFireballEntity;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import java.util.EnumSet;

public class BlazeEntity extends HostileEntity {
	private static TrackedData<Byte> BLAZE_FLAGS;
	private static float DEFAULT_EYE_OFFSET;
	private static int EYE_OFFSET_RESET_INTERVAL;
	private static double EYE_OFFSET_MEAN;
	private static double EYE_OFFSET_SPREAD;
	private float eyeOffset;
	private int eyeOffsetCooldown;
	public BlazeEntity(EntityType<? extends BlazeEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	protected void initGoals() { throw new UnsupportedOperationException(); }
	public static DefaultAttributeContainer.Builder createBlazeAttributes() { throw new UnsupportedOperationException(); }
	protected void initDataTracker(DataTracker.Builder builder) { throw new UnsupportedOperationException(); }
	protected SoundEvent getAmbientSound() { throw new UnsupportedOperationException(); }
	protected SoundEvent getHurtSound(DamageSource source) { throw new UnsupportedOperationException(); }
	protected SoundEvent getDeathSound() { throw new UnsupportedOperationException(); }
	public float getBrightnessAtEyes() { throw new UnsupportedOperationException(); }
	public void tickMovement() { throw new UnsupportedOperationException(); }
	public boolean hurtByWater() { throw new UnsupportedOperationException(); }
	protected void mobTick(ServerWorld world) { throw new UnsupportedOperationException(); }
	public boolean isOnFire() { throw new UnsupportedOperationException(); }
	private boolean isFireActive() { throw new UnsupportedOperationException(); }
	void setFireActive(boolean fireActive) { throw new UnsupportedOperationException(); }
	static class ShootFireballGoal extends Goal {
		private BlazeEntity blaze;
		private int fireballsFired;
		private int fireballCooldown;
		private int targetNotVisibleTicks;
		public ShootFireballGoal(BlazeEntity blaze) { throw new UnsupportedOperationException(); }
		public boolean canStart() { throw new UnsupportedOperationException(); }
		public void start() { throw new UnsupportedOperationException(); }
		public void stop() { throw new UnsupportedOperationException(); }
		public boolean shouldRunEveryTick() { throw new UnsupportedOperationException(); }
		public void tick() { throw new UnsupportedOperationException(); }
		private double getFollowRange() { throw new UnsupportedOperationException(); }
		public ShootFireballGoal() {}
	}
	public BlazeEntity() {}
}
