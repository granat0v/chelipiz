package net.minecraft.entity.mob;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.projectile.ArrowEntity;
import net.minecraft.entity.projectile.PersistentProjectileEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.world.World;
import org.jspecify.annotations.Nullable;

public class ParchedEntity extends AbstractSkeletonEntity {
	public ParchedEntity(EntityType<? extends AbstractSkeletonEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	protected PersistentProjectileEntity createArrowProjectile(ItemStack arrow, float damageModifier, ItemStack shotFrom) { throw new UnsupportedOperationException(); }
	public static DefaultAttributeContainer.Builder createParchedAttributes() { throw new UnsupportedOperationException(); }
	protected SoundEvent getAmbientSound() { throw new UnsupportedOperationException(); }
	protected SoundEvent getHurtSound(DamageSource source) { throw new UnsupportedOperationException(); }
	protected SoundEvent getDeathSound() { throw new UnsupportedOperationException(); }
	SoundEvent getStepSound() { throw new UnsupportedOperationException(); }
	protected int getHardAttackInterval() { throw new UnsupportedOperationException(); }
	protected int getRegularAttackInterval() { throw new UnsupportedOperationException(); }
	public boolean canHaveStatusEffect(StatusEffectInstance effect) { throw new UnsupportedOperationException(); }
	public ParchedEntity() {}
}
