package net.minecraft.entity.boss.dragon.phase;

import net.minecraft.entity.boss.dragon.EnderDragonEntity;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.projectile.PersistentProjectileEntity;
import net.minecraft.entity.projectile.WindChargeEntity;

public abstract class AbstractSittingPhase extends AbstractPhase {
	public AbstractSittingPhase(EnderDragonEntity dragon) { throw new UnsupportedOperationException(); }
	public boolean isSittingOrHovering() { throw new UnsupportedOperationException(); }
	public float modifyDamageTaken(DamageSource damageSource, float damage) { throw new UnsupportedOperationException(); }
	public AbstractSittingPhase() {}
}
