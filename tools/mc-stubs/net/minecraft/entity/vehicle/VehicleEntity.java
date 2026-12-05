package net.minecraft.entity.vehicle;

import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.world.World;
import net.minecraft.world.event.GameEvent;
import net.minecraft.world.explosion.Explosion;
import net.minecraft.world.rule.GameRules;

public abstract class VehicleEntity extends Entity {
	private static int DAMAGE_WOBBLE_TICKS_ON_HIT;
	private static float DAMAGE_WOBBLE_STRENGTH_MULTIPLIER;
	private static float DAMAGE_WOBBLE_KILL_THRESHOLD;
	protected static TrackedData<Integer> DAMAGE_WOBBLE_TICKS;
	protected static TrackedData<Integer> DAMAGE_WOBBLE_SIDE;
	protected static TrackedData<Float> DAMAGE_WOBBLE_STRENGTH;
	public VehicleEntity(EntityType<?> entityType, World world) { throw new UnsupportedOperationException(); }
	public boolean clientDamage(DamageSource source) { throw new UnsupportedOperationException(); }
	public boolean damage(ServerWorld world, DamageSource source, float amount) { throw new UnsupportedOperationException(); }
	protected boolean shouldAlwaysKill(DamageSource source) { throw new UnsupportedOperationException(); }
	public boolean isImmuneToExplosion(Explosion explosion) { throw new UnsupportedOperationException(); }
	public void killAndDropItem(ServerWorld world, Item item) { throw new UnsupportedOperationException(); }
	protected void initDataTracker(DataTracker.Builder builder) { throw new UnsupportedOperationException(); }
	public void setDamageWobbleTicks(int ticks) { throw new UnsupportedOperationException(); }
	public void setDamageWobbleSide(int side) { throw new UnsupportedOperationException(); }
	public void setDamageWobbleStrength(float strength) { throw new UnsupportedOperationException(); }
	public float getDamageWobbleStrength() { throw new UnsupportedOperationException(); }
	public int getDamageWobbleTicks() { throw new UnsupportedOperationException(); }
	public int getDamageWobbleSide() { throw new UnsupportedOperationException(); }
	protected void killAndDropSelf(ServerWorld world, DamageSource damageSource) { throw new UnsupportedOperationException(); }
	public int getDefaultPortalCooldown() { throw new UnsupportedOperationException(); }
	protected abstract Item asItem();
	public VehicleEntity() {}
}
