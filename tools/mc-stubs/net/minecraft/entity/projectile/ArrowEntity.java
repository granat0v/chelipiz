package net.minecraft.entity.projectile;

import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.PotionContentsComponent;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.particle.TintedParticleEffect;
import net.minecraft.world.World;
import org.jspecify.annotations.Nullable;

public class ArrowEntity extends PersistentProjectileEntity {
	private static int MAX_POTION_DURATION_TICKS;
	private static int NO_POTION_COLOR;
	private static byte STATUS_CLEAR_POTION;
	private static int PARTICLE_SPAWN_INTERVAL;
	private static TrackedData<Integer> COLOR;
	public ArrowEntity(EntityType<? extends ArrowEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	public ArrowEntity(World world, double x, double y, double z, ItemStack stack, ItemStack shotFrom) { throw new UnsupportedOperationException(); }
	public ArrowEntity(World world, LivingEntity owner, ItemStack stack, ItemStack shotFrom) { throw new UnsupportedOperationException(); }
	private PotionContentsComponent getPotionContents() { throw new UnsupportedOperationException(); }
	private float getPotionDurationScale() { throw new UnsupportedOperationException(); }
	private void setPotionContents(PotionContentsComponent contents) { throw new UnsupportedOperationException(); }
	protected void setStack(ItemStack stack) { throw new UnsupportedOperationException(); }
	private void initColor() { throw new UnsupportedOperationException(); }
	public void addEffect(StatusEffectInstance effect) { throw new UnsupportedOperationException(); }
	protected void initDataTracker(DataTracker.Builder builder) { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	private void spawnPotionParticles(int amount) { throw new UnsupportedOperationException(); }
	public int getColor() { throw new UnsupportedOperationException(); }
	protected void onHit(LivingEntity target) { throw new UnsupportedOperationException(); }
	protected ItemStack getDefaultItemStack() { throw new UnsupportedOperationException(); }
	public void handleStatus(byte status) { throw new UnsupportedOperationException(); }
	public ArrowEntity() {}
}
