package net.minecraft.entity.mob;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.goal.Goal;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.particle.TintedParticleEffect;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvent;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.function.ValueLists;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;
import org.jspecify.annotations.Nullable;
import java.util.EnumSet;
import java.util.function.IntFunction;

public abstract class SpellcastingIllagerEntity extends IllagerEntity {
	private static int INITIAL_SPELL_COOLDOWN;
	private static TrackedData<Byte> SPELL;
	protected int spellTicks;
	private SpellcastingIllagerEntity.Spell spell;
	public SpellcastingIllagerEntity(EntityType<? extends SpellcastingIllagerEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	protected void initDataTracker(DataTracker.Builder builder) { throw new UnsupportedOperationException(); }
	protected void readCustomData(ReadView view) { throw new UnsupportedOperationException(); }
	protected void writeCustomData(WriteView view) { throw new UnsupportedOperationException(); }
	public IllagerEntity.State getState() { throw new UnsupportedOperationException(); }
	public boolean isSpellcasting() { throw new UnsupportedOperationException(); }
	public void setSpell(SpellcastingIllagerEntity.Spell spell) { throw new UnsupportedOperationException(); }
	protected SpellcastingIllagerEntity.Spell getSpell() { throw new UnsupportedOperationException(); }
	protected void mobTick(ServerWorld world) { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	protected int getSpellTicks() { throw new UnsupportedOperationException(); }
	protected abstract SoundEvent getCastSpellSound();
	protected abstract class CastSpellGoal extends Goal {
		protected int spellCooldown;
		protected int startTime;
		public boolean canStart() { throw new UnsupportedOperationException(); }
		public boolean shouldContinue() { throw new UnsupportedOperationException(); }
		public void start() { throw new UnsupportedOperationException(); }
		public void tick() { throw new UnsupportedOperationException(); }
		protected abstract void castSpell();
		protected int getInitialCooldown() { throw new UnsupportedOperationException(); }
		protected abstract int getSpellTicks();
		protected abstract int startTimeDelay();
		protected abstract SoundEvent getSoundPrepare();
		protected abstract SpellcastingIllagerEntity.Spell getSpell();
	}
	protected class LookAtTargetGoal extends Goal {
		public LookAtTargetGoal() { throw new UnsupportedOperationException(); }
		public boolean canStart() { throw new UnsupportedOperationException(); }
		public void start() { throw new UnsupportedOperationException(); }
		public void stop() { throw new UnsupportedOperationException(); }
		public void tick() { throw new UnsupportedOperationException(); }
	}
	protected enum Spell {
		NONE, SUMMON_VEX, FANGS, WOLOLO, DISAPPEAR, BLINDNESS;
		Spell() {}
		private static IntFunction<SpellcastingIllagerEntity.Spell> BY_ID;
		public int id;
		public double[] particleVelocity;
		Spell(int id, double particleVelocityX, double particleVelocityY, double particleVelocityZ) { throw new UnsupportedOperationException(); }
		public static SpellcastingIllagerEntity.Spell byId(int id) { throw new UnsupportedOperationException(); }
	}
	public SpellcastingIllagerEntity() {}
}
