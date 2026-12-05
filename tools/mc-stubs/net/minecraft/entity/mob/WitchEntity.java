package net.minecraft.entity.mob;

import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.PotionContentsComponent;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.RangedAttackMob;
import net.minecraft.entity.ai.goal.*;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributeInstance;
import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.ProjectileEntity;
import net.minecraft.entity.projectile.thrown.SplashPotionEntity;
import net.minecraft.entity.raid.RaiderEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.potion.Potion;
import net.minecraft.potion.Potions;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.DamageTypeTags;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import net.minecraft.world.event.GameEvent;

public class WitchEntity extends RaiderEntity implements RangedAttackMob {
	private static float WITCH_SPEED;
	private static float SPEED_PENALTY;
	private static float PARTICLE_CHANCE;
	private static byte PARTICLE_STATUS;
	private static double SWIFTNESS_RANGE_SQUARED;
	private static Identifier DRINKING_SPEED_PENALTY_MODIFIER_ID;
	private static EntityAttributeModifier DRINKING_SPEED_PENALTY_MODIFIER;
	private static TrackedData<Boolean> DRINKING;
	private int drinkTimeLeft;
	private RaidGoal<RaiderEntity> raidGoal;
	private DisableableFollowTargetGoal<PlayerEntity> attackPlayerGoal;
	public WitchEntity(EntityType<? extends WitchEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	protected void initGoals() { throw new UnsupportedOperationException(); }
	protected void initDataTracker(DataTracker.Builder builder) { throw new UnsupportedOperationException(); }
	protected SoundEvent getAmbientSound() { throw new UnsupportedOperationException(); }
	protected SoundEvent getHurtSound(DamageSource source) { throw new UnsupportedOperationException(); }
	protected SoundEvent getDeathSound() { throw new UnsupportedOperationException(); }
	public void setDrinking(boolean drinking) { throw new UnsupportedOperationException(); }
	public boolean isDrinking() { throw new UnsupportedOperationException(); }
	public static DefaultAttributeContainer.Builder createWitchAttributes() { throw new UnsupportedOperationException(); }
	public void tickMovement() { throw new UnsupportedOperationException(); }
	private void tickDrinking() { throw new UnsupportedOperationException(); }
	private void tickPotionSelection() { throw new UnsupportedOperationException(); }
	private RegistryEntry<Potion> selectSelfPotion() { throw new UnsupportedOperationException(); }
	public SoundEvent getCelebratingSound() { throw new UnsupportedOperationException(); }
	public void handleStatus(byte status) { throw new UnsupportedOperationException(); }
	protected float modifyAppliedDamage(DamageSource source, float amount) { throw new UnsupportedOperationException(); }
	public void shootAt(LivingEntity target, float pullProgress) { throw new UnsupportedOperationException(); }
	private RegistryEntry<Potion> selectAttackPotion(LivingEntity target, double horizDist) { throw new UnsupportedOperationException(); }
	public void addBonusForWave(ServerWorld world, int wave, boolean unused) { throw new UnsupportedOperationException(); }
	public boolean canLead() { throw new UnsupportedOperationException(); }
	public WitchEntity() {}
}
