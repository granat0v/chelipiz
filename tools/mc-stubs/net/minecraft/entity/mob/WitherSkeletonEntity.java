package net.minecraft.entity.mob;

import net.minecraft.entity.*;
import net.minecraft.entity.ai.goal.ActiveTargetGoal;
import net.minecraft.entity.ai.pathing.PathNodeType;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.projectile.PersistentProjectileEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.LocalDifficulty;
import net.minecraft.world.ServerWorldAccess;
import net.minecraft.world.World;
import org.jspecify.annotations.Nullable;

public class WitherSkeletonEntity extends AbstractSkeletonEntity {
	private static int WITHER_EFFECT_DURATION;
	public WitherSkeletonEntity(EntityType<? extends WitherSkeletonEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	protected void initGoals() { throw new UnsupportedOperationException(); }
	protected SoundEvent getAmbientSound() { throw new UnsupportedOperationException(); }
	protected SoundEvent getHurtSound(DamageSource source) { throw new UnsupportedOperationException(); }
	protected SoundEvent getDeathSound() { throw new UnsupportedOperationException(); }
	SoundEvent getStepSound() { throw new UnsupportedOperationException(); }
	public TagKey<Item> getPreferredWeapons() { throw new UnsupportedOperationException(); }
	public boolean canPickupItem(ItemStack stack) { throw new UnsupportedOperationException(); }
	protected void initEquipment(Random random, LocalDifficulty localDifficulty) { throw new UnsupportedOperationException(); }
	protected void updateEnchantments(ServerWorldAccess world, Random random, LocalDifficulty localDifficulty) { throw new UnsupportedOperationException(); }
	public EntityData initialize(ServerWorldAccess world, LocalDifficulty difficulty, SpawnReason spawnReason, EntityData entityData) { throw new UnsupportedOperationException(); }
	public boolean tryAttack(ServerWorld world, Entity target) { throw new UnsupportedOperationException(); }
	protected PersistentProjectileEntity createArrowProjectile(ItemStack arrow, float damageModifier, ItemStack shotFrom) { throw new UnsupportedOperationException(); }
	public boolean canHaveStatusEffect(StatusEffectInstance effect) { throw new UnsupportedOperationException(); }
	public WitherSkeletonEntity() {}
}
