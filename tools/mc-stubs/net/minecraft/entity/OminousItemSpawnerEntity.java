package net.minecraft.entity;

import net.minecraft.block.piston.PistonBehavior;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.projectile.ProjectileEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ProjectileItem;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import net.minecraft.world.event.GameEvent;

public class OminousItemSpawnerEntity extends Entity {
	private static int MIN_SPAWN_ITEM_AFTER_TICKS;
	private static int MAX_SPAWN_ITEM_AFTER_TICKS;
	private static double PARTICLE_SPREAD;
	private static String SPAWN_ITEM_AFTER_TICKS_NBT_KEY;
	private static String ITEM_NBT_KEY;
	private static TrackedData<ItemStack> ITEM;
	public static int PRE_SPAWN_SOUND_OFFSET;
	private long spawnItemAfterTicks;
	public OminousItemSpawnerEntity(EntityType<? extends OminousItemSpawnerEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	public static OminousItemSpawnerEntity create(World world, ItemStack stack) { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	private void tickServer(ServerWorld world) { throw new UnsupportedOperationException(); }
	private void tickClient() { throw new UnsupportedOperationException(); }
	private void spawnItem() { throw new UnsupportedOperationException(); }
	private Entity spawnProjectile(ServerWorld world, ProjectileItem item, ItemStack stack) { throw new UnsupportedOperationException(); }
	protected void initDataTracker(DataTracker.Builder builder) { throw new UnsupportedOperationException(); }
	protected void readCustomData(ReadView view) { throw new UnsupportedOperationException(); }
	protected void writeCustomData(WriteView view) { throw new UnsupportedOperationException(); }
	protected boolean canAddPassenger(Entity passenger) { throw new UnsupportedOperationException(); }
	protected boolean couldAcceptPassenger() { throw new UnsupportedOperationException(); }
	protected void addPassenger(Entity passenger) { throw new UnsupportedOperationException(); }
	public PistonBehavior getPistonBehavior() { throw new UnsupportedOperationException(); }
	public boolean canAvoidTraps() { throw new UnsupportedOperationException(); }
	public void addParticles() { throw new UnsupportedOperationException(); }
	public ItemStack getItem() { throw new UnsupportedOperationException(); }
	private void setItem(ItemStack stack) { throw new UnsupportedOperationException(); }
	public final boolean damage(ServerWorld world, DamageSource source, float amount) { throw new UnsupportedOperationException(); }
	public OminousItemSpawnerEntity() {}
}
