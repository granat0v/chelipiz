package net.minecraft.entity;

import net.minecraft.entity.ai.RangedAttackMob;
import net.minecraft.entity.projectile.ProjectileUtil;
import net.minecraft.item.CrossbowItem;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;
import org.jspecify.annotations.Nullable;

public interface CrossbowUser extends RangedAttackMob {
	void setCharging(boolean charging);
	LivingEntity getTarget();
	void postShoot();
	default void shoot(LivingEntity entity, float speed) { throw new UnsupportedOperationException(); }
}
