package net.minecraft.entity.mob;

import net.minecraft.block.BlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.ai.TargetPredicate;
import net.minecraft.entity.ai.goal.*;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.passive.IronGolemEntity;
import net.minecraft.entity.passive.MerchantEntity;
import net.minecraft.entity.passive.SheepEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.raid.RaiderEntity;
import net.minecraft.scoreboard.Team;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.DyeColor;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.World;
import net.minecraft.world.event.GameEvent;
import net.minecraft.world.rule.GameRules;
import org.jspecify.annotations.Nullable;
import java.util.List;

public class EvokerEntity extends SpellcastingIllagerEntity {
	private SheepEntity wololoTarget;
	public EvokerEntity(EntityType<? extends EvokerEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	protected void initGoals() { throw new UnsupportedOperationException(); }
	public static DefaultAttributeContainer.Builder createEvokerAttributes() { throw new UnsupportedOperationException(); }
	public SoundEvent getCelebratingSound() { throw new UnsupportedOperationException(); }
	public boolean isInSameTeam(Entity other) { throw new UnsupportedOperationException(); }
	protected SoundEvent getAmbientSound() { throw new UnsupportedOperationException(); }
	protected SoundEvent getDeathSound() { throw new UnsupportedOperationException(); }
	protected SoundEvent getHurtSound(DamageSource source) { throw new UnsupportedOperationException(); }
	void setWololoTarget(SheepEntity wololoTarget) { throw new UnsupportedOperationException(); }
	SheepEntity getWololoTarget() { throw new UnsupportedOperationException(); }
	protected SoundEvent getCastSpellSound() { throw new UnsupportedOperationException(); }
	public void addBonusForWave(ServerWorld world, int wave, boolean unused) { throw new UnsupportedOperationException(); }
	class ConjureFangsGoal extends SpellcastingIllagerEntity.CastSpellGoal {
		protected int getSpellTicks() { throw new UnsupportedOperationException(); }
		protected int startTimeDelay() { throw new UnsupportedOperationException(); }
		protected void castSpell() { throw new UnsupportedOperationException(); }
		private void conjureFangs(double x, double z, double maxY, double y, float yaw, int warmup) { throw new UnsupportedOperationException(); }
		protected SoundEvent getSoundPrepare() { throw new UnsupportedOperationException(); }
		protected SpellcastingIllagerEntity.Spell getSpell() { throw new UnsupportedOperationException(); }
	}
	class LookAtTargetOrWololoTarget extends SpellcastingIllagerEntity.LookAtTargetGoal {
		public void tick() { throw new UnsupportedOperationException(); }
	}
	class SummonVexGoal extends SpellcastingIllagerEntity.CastSpellGoal {
		private TargetPredicate closeVexPredicate;
		public boolean canStart() { throw new UnsupportedOperationException(); }
		protected int getSpellTicks() { throw new UnsupportedOperationException(); }
		protected int startTimeDelay() { throw new UnsupportedOperationException(); }
		protected void castSpell() { throw new UnsupportedOperationException(); }
		protected SoundEvent getSoundPrepare() { throw new UnsupportedOperationException(); }
		protected SpellcastingIllagerEntity.Spell getSpell() { throw new UnsupportedOperationException(); }
	}
	public class WololoGoal extends SpellcastingIllagerEntity.CastSpellGoal {
		private TargetPredicate convertibleSheepPredicate;
		public boolean canStart() { throw new UnsupportedOperationException(); }
		public boolean shouldContinue() { throw new UnsupportedOperationException(); }
		public void stop() { throw new UnsupportedOperationException(); }
		protected void castSpell() { throw new UnsupportedOperationException(); }
		protected int getInitialCooldown() { throw new UnsupportedOperationException(); }
		protected int getSpellTicks() { throw new UnsupportedOperationException(); }
		protected int startTimeDelay() { throw new UnsupportedOperationException(); }
		protected SoundEvent getSoundPrepare() { throw new UnsupportedOperationException(); }
		protected SpellcastingIllagerEntity.Spell getSpell() { throw new UnsupportedOperationException(); }
	}
	public EvokerEntity() {}
}
