package net.minecraft.entity.mob;

import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.*;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvents;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.world.World;
import org.jspecify.annotations.Nullable;

public class EvokerFangsEntity extends Entity implements Ownable {
	public static int ANIMATION_DURATION;
	public static int ANIMATION_END_OFFSET;
	public static int PARTICLE_SPAWN_TICKS_LEFT;
	private int warmup;
	private boolean startedAttack;
	private int ticksLeft;
	private boolean playingAnimation;
	private LazyEntityReference<LivingEntity> owner;
	public EvokerFangsEntity(EntityType<? extends EvokerFangsEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	public EvokerFangsEntity(World world, double x, double y, double z, float yaw, int warmup, LivingEntity owner) { throw new UnsupportedOperationException(); }
	protected void initDataTracker(DataTracker.Builder builder) { throw new UnsupportedOperationException(); }
	public void setOwner(LivingEntity owner) { throw new UnsupportedOperationException(); }
	public LivingEntity getOwner() { throw new UnsupportedOperationException(); }
	protected void readCustomData(ReadView view) { throw new UnsupportedOperationException(); }
	protected void writeCustomData(WriteView view) { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	private void damage(LivingEntity target) { throw new UnsupportedOperationException(); }
	public void handleStatus(byte status) { throw new UnsupportedOperationException(); }
	public float getAnimationProgress(float tickProgress) { throw new UnsupportedOperationException(); }
	public boolean damage(ServerWorld world, DamageSource source, float amount) { throw new UnsupportedOperationException(); }
	public EvokerFangsEntity() {}
}
