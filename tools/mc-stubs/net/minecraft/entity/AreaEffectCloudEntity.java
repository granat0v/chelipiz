package net.minecraft.entity;

import com.google.common.collect.Maps;
import net.minecraft.block.piston.PistonBehavior;
import net.minecraft.component.ComponentType;
import net.minecraft.component.ComponentsAccess;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.PotionContentsComponent;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.particle.ParticleEffect;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.particle.TintedParticleEffect;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.math.ColorHelper;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;
import org.jspecify.annotations.Nullable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class AreaEffectCloudEntity extends Entity implements Ownable {
	private static int PARTICLE_INTERVAL;
	private static TrackedData<Float> RADIUS;
	private static TrackedData<Boolean> WAITING;
	private static TrackedData<ParticleEffect> PARTICLE;
	private static float MAX_RADIUS;
	private static int DEFAULT_DURATION_ON_USE;
	private static int DEFAULT_RADIUS_ON_USE_INT;
	private static float DEFAULT_RADIUS_ON_USE;
	private static float DEFAULT_RADIUS_GROWTH;
	private static float DEFAULT_POTION_DURATION_SCALE;
	private static float DEFAULT_RADIUS_SHRINK;
	private static float DEFAULT_RADIUS;
	public static float DIAMETER;
	public static float CLOUD_HEIGHT;
	public static int DEFAULT_DURATION;
	public static int DEFAULT_LINGERING_DURATION;
	private static int DEFAULT_WAIT_TIME;
	private static int DEFAULT_REAPPLICATION_DELAY;
	private static TintedParticleEffect DEFAULT_PARTICLE_EFFECT;
	private ParticleEffect customParticle;
	private PotionContentsComponent potionContentsComponent;
	private float potionDurationScale;
	private Map<Entity, Integer> affectedEntities;
	private int duration;
	private int waitTime;
	private int reapplicationDelay;
	private int durationOnUse;
	private float radiusOnUse;
	private float radiusGrowth;
	private LazyEntityReference<LivingEntity> owner;
	public AreaEffectCloudEntity(EntityType<? extends AreaEffectCloudEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	public AreaEffectCloudEntity(World world, double x, double y, double z) { throw new UnsupportedOperationException(); }
	protected void initDataTracker(DataTracker.Builder builder) { throw new UnsupportedOperationException(); }
	public void setRadius(float radius) { throw new UnsupportedOperationException(); }
	public void calculateDimensions() { throw new UnsupportedOperationException(); }
	public float getRadius() { throw new UnsupportedOperationException(); }
	public void setPotionContents(PotionContentsComponent potionContentsComponent) { throw new UnsupportedOperationException(); }
	public void setParticleType(ParticleEffect customParticle) { throw new UnsupportedOperationException(); }
	public void setPotionDurationScale(float potionDurationScale) { throw new UnsupportedOperationException(); }
	private void updateParticle() { throw new UnsupportedOperationException(); }
	public void addEffect(StatusEffectInstance effect) { throw new UnsupportedOperationException(); }
	public ParticleEffect getParticleType() { throw new UnsupportedOperationException(); }
	protected void setWaiting(boolean waiting) { throw new UnsupportedOperationException(); }
	public boolean isWaiting() { throw new UnsupportedOperationException(); }
	public int getDuration() { throw new UnsupportedOperationException(); }
	public void setDuration(int duration) { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	private void clientTick() { throw new UnsupportedOperationException(); }
	private void serverTick(ServerWorld world) { throw new UnsupportedOperationException(); }
	public float getRadiusOnUse() { throw new UnsupportedOperationException(); }
	public void setRadiusOnUse(float radiusOnUse) { throw new UnsupportedOperationException(); }
	public float getRadiusGrowth() { throw new UnsupportedOperationException(); }
	public void setRadiusGrowth(float radiusGrowth) { throw new UnsupportedOperationException(); }
	public int getDurationOnUse() { throw new UnsupportedOperationException(); }
	public void setDurationOnUse(int durationOnUse) { throw new UnsupportedOperationException(); }
	public int getWaitTime() { throw new UnsupportedOperationException(); }
	public void setWaitTime(int waitTime) { throw new UnsupportedOperationException(); }
	public void setOwner(LivingEntity owner) { throw new UnsupportedOperationException(); }
	public LivingEntity getOwner() { throw new UnsupportedOperationException(); }
	protected void readCustomData(ReadView view) { throw new UnsupportedOperationException(); }
	protected void writeCustomData(WriteView view) { throw new UnsupportedOperationException(); }
	public void onTrackedDataSet(TrackedData<?> data) { throw new UnsupportedOperationException(); }
	public PistonBehavior getPistonBehavior() { throw new UnsupportedOperationException(); }
	public EntityDimensions getDimensions(EntityPose pose) { throw new UnsupportedOperationException(); }
	public final boolean damage(ServerWorld world, DamageSource source, float amount) { throw new UnsupportedOperationException(); }
	public <T>T get(ComponentType<? extends T> type) { throw new UnsupportedOperationException(); }
	protected void copyComponentsFrom(ComponentsAccess from) { throw new UnsupportedOperationException(); }
	protected <T>boolean setApplicableComponent(ComponentType<T> type, T value) { throw new UnsupportedOperationException(); }
	public AreaEffectCloudEntity() {}
}
