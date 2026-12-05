package net.minecraft.entity.projectile;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.particle.EffectParticleEffect;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.world.World;
import org.jspecify.annotations.Nullable;

public class SpectralArrowEntity extends PersistentProjectileEntity {
	private static int DEFAULT_DURATION;
	private int duration;
	public SpectralArrowEntity(EntityType<? extends SpectralArrowEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	public SpectralArrowEntity(World world, LivingEntity owner, ItemStack stack, ItemStack shotFrom) { throw new UnsupportedOperationException(); }
	public SpectralArrowEntity(World world, double x, double y, double z, ItemStack stack, ItemStack shotFrom) { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	protected void onHit(LivingEntity target) { throw new UnsupportedOperationException(); }
	protected void readCustomData(ReadView view) { throw new UnsupportedOperationException(); }
	protected void writeCustomData(WriteView view) { throw new UnsupportedOperationException(); }
	protected ItemStack getDefaultItemStack() { throw new UnsupportedOperationException(); }
	public SpectralArrowEntity() {}
}
