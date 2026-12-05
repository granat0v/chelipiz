package net.minecraft.entity.mob;

import net.minecraft.entity.*;
import net.minecraft.entity.ai.goal.*;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.passive.CatEntity;
import net.minecraft.entity.passive.GoatEntity;
import net.minecraft.entity.passive.OcelotEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.loot.LootTables;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;
import net.minecraft.world.event.GameEvent;
import org.jspecify.annotations.Nullable;
import java.util.Collection;

public class CreeperEntity extends HostileEntity {
	private static TrackedData<Integer> FUSE_SPEED;
	private static TrackedData<Boolean> CHARGED;
	private static TrackedData<Boolean> IGNITED;
	private static boolean DEFAULT_CHARGED;
	private static boolean DEFAULT_IGNITED;
	private static short DEFAULT_FUSE;
	private static byte DEFAULT_EXPLOSION_RADIUS;
	private int lastFuseTime;
	private int currentFuseTime;
	private int fuseTime;
	private int explosionRadius;
	private boolean headsDropped;
	public CreeperEntity(EntityType<? extends CreeperEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	protected void initGoals() { throw new UnsupportedOperationException(); }
	public static DefaultAttributeContainer.Builder createCreeperAttributes() { throw new UnsupportedOperationException(); }
	public int getSafeFallDistance() { throw new UnsupportedOperationException(); }
	public boolean handleFallDamage(double fallDistance, float damagePerDistance, DamageSource damageSource) { throw new UnsupportedOperationException(); }
	protected void initDataTracker(DataTracker.Builder builder) { throw new UnsupportedOperationException(); }
	protected void writeCustomData(WriteView view) { throw new UnsupportedOperationException(); }
	protected void readCustomData(ReadView view) { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public void setTarget(LivingEntity target) { throw new UnsupportedOperationException(); }
	protected SoundEvent getHurtSound(DamageSource source) { throw new UnsupportedOperationException(); }
	protected SoundEvent getDeathSound() { throw new UnsupportedOperationException(); }
	public boolean onKilledOther(ServerWorld world, LivingEntity other, DamageSource damageSource) { throw new UnsupportedOperationException(); }
	public boolean tryAttack(ServerWorld world, Entity target) { throw new UnsupportedOperationException(); }
	public boolean isCharged() { throw new UnsupportedOperationException(); }
	public float getLerpedFuseTime(float tickProgress) { throw new UnsupportedOperationException(); }
	public int getFuseSpeed() { throw new UnsupportedOperationException(); }
	public void setFuseSpeed(int fuseSpeed) { throw new UnsupportedOperationException(); }
	public void onStruckByLightning(ServerWorld world, LightningEntity lightning) { throw new UnsupportedOperationException(); }
	protected ActionResult interactMob(PlayerEntity player, Hand hand) { throw new UnsupportedOperationException(); }
	private void explode() { throw new UnsupportedOperationException(); }
	private void spawnEffectsCloud() { throw new UnsupportedOperationException(); }
	public boolean isIgnited() { throw new UnsupportedOperationException(); }
	public void ignite() { throw new UnsupportedOperationException(); }
	public CreeperEntity() {}
}
