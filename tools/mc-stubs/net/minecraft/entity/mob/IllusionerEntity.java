package net.minecraft.entity.mob;

import net.minecraft.entity.*;
import net.minecraft.entity.ai.RangedAttackMob;
import net.minecraft.entity.ai.goal.*;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.passive.IronGolemEntity;
import net.minecraft.entity.passive.MerchantEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.PersistentProjectileEntity;
import net.minecraft.entity.projectile.ProjectileEntity;
import net.minecraft.entity.projectile.ProjectileUtil;
import net.minecraft.entity.raid.RaiderEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.Difficulty;
import net.minecraft.world.LocalDifficulty;
import net.minecraft.world.ServerWorldAccess;
import net.minecraft.world.World;
import org.jspecify.annotations.Nullable;

public class IllusionerEntity extends SpellcastingIllagerEntity implements RangedAttackMob {
	private static int MIRROR_COPY_COUNT;
	private static int MIRROR_SPELL_TIMER_DURATION;
	public static int MIRROR_SPELL_DURATION;
	private int mirrorSpellTimer;
	private Vec3d[][] mirrorCopyOffsets;
	public IllusionerEntity(EntityType<? extends IllusionerEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	protected void initGoals() { throw new UnsupportedOperationException(); }
	public static DefaultAttributeContainer.Builder createIllusionerAttributes() { throw new UnsupportedOperationException(); }
	public EntityData initialize(ServerWorldAccess world, LocalDifficulty difficulty, SpawnReason spawnReason, EntityData entityData) { throw new UnsupportedOperationException(); }
	public void tickMovement() { throw new UnsupportedOperationException(); }
	public SoundEvent getCelebratingSound() { throw new UnsupportedOperationException(); }
	public Vec3d[] getMirrorCopyOffsets(float tickProgress) { throw new UnsupportedOperationException(); }
	protected SoundEvent getAmbientSound() { throw new UnsupportedOperationException(); }
	protected SoundEvent getDeathSound() { throw new UnsupportedOperationException(); }
	protected SoundEvent getHurtSound(DamageSource source) { throw new UnsupportedOperationException(); }
	protected SoundEvent getCastSpellSound() { throw new UnsupportedOperationException(); }
	public void addBonusForWave(ServerWorld world, int wave, boolean unused) { throw new UnsupportedOperationException(); }
	public void shootAt(LivingEntity target, float pullProgress) { throw new UnsupportedOperationException(); }
	public IllagerEntity.State getState() { throw new UnsupportedOperationException(); }
	class BlindTargetGoal extends SpellcastingIllagerEntity.CastSpellGoal {
		private int targetId;
		public boolean canStart() { throw new UnsupportedOperationException(); }
		public void start() { throw new UnsupportedOperationException(); }
		protected int getSpellTicks() { throw new UnsupportedOperationException(); }
		protected int startTimeDelay() { throw new UnsupportedOperationException(); }
		protected void castSpell() { throw new UnsupportedOperationException(); }
		protected SoundEvent getSoundPrepare() { throw new UnsupportedOperationException(); }
		protected SpellcastingIllagerEntity.Spell getSpell() { throw new UnsupportedOperationException(); }
	}
	class GiveInvisibilityGoal extends SpellcastingIllagerEntity.CastSpellGoal {
		public boolean canStart() { throw new UnsupportedOperationException(); }
		protected int getSpellTicks() { throw new UnsupportedOperationException(); }
		protected int startTimeDelay() { throw new UnsupportedOperationException(); }
		protected void castSpell() { throw new UnsupportedOperationException(); }
		protected SoundEvent getSoundPrepare() { throw new UnsupportedOperationException(); }
		protected SpellcastingIllagerEntity.Spell getSpell() { throw new UnsupportedOperationException(); }
	}
	public IllusionerEntity() {}
}
