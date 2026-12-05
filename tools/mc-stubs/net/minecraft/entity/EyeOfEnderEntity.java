package net.minecraft.entity;

import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvents;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import org.jspecify.annotations.Nullable;

public class EyeOfEnderEntity extends Entity implements FlyingItemEntity {
	private static float MIN_RENDER_DISTANCE_SQUARED;
	private static float MAX_HORIZONTAL_TRAVEL_DISTANCE;
	private static int LIFESPAN_TICKS;
	private static int SHATTER_WORLD_EVENT;
	private static int BUBBLE_PARTICLE_COUNT;
	private static TrackedData<ItemStack> ITEM;
	private Vec3d targetPos;
	private int lifespan;
	private boolean dropsItem;
	public EyeOfEnderEntity(EntityType<? extends EyeOfEnderEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	public EyeOfEnderEntity(World world, double x, double y, double z) { throw new UnsupportedOperationException(); }
	public void setItem(ItemStack stack) { throw new UnsupportedOperationException(); }
	public ItemStack getStack() { throw new UnsupportedOperationException(); }
	protected void initDataTracker(DataTracker.Builder builder) { throw new UnsupportedOperationException(); }
	public boolean shouldRender(double distance) { throw new UnsupportedOperationException(); }
	public void initTargetPos(Vec3d pos) { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	private void addParticles(Vec3d pos, Vec3d velocity) { throw new UnsupportedOperationException(); }
	private static Vec3d updateVelocity(Vec3d velocity, Vec3d currentPos, Vec3d targetPos) { throw new UnsupportedOperationException(); }
	protected void writeCustomData(WriteView view) { throw new UnsupportedOperationException(); }
	protected void readCustomData(ReadView view) { throw new UnsupportedOperationException(); }
	private ItemStack getItem() { throw new UnsupportedOperationException(); }
	public float getBrightnessAtEyes() { throw new UnsupportedOperationException(); }
	public boolean isAttackable() { throw new UnsupportedOperationException(); }
	public boolean damage(ServerWorld world, DamageSource source, float amount) { throw new UnsupportedOperationException(); }
	public EyeOfEnderEntity() {}
}
