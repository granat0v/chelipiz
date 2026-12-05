package net.minecraft.entity.ai.brain.task;

import com.google.common.collect.ImmutableMap;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.TargetPredicate;
import net.minecraft.entity.ai.brain.Brain;
import net.minecraft.entity.ai.brain.MemoryModuleState;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.passive.AnimalEntity;
import net.minecraft.entity.passive.TameableEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.TypeFilter;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class DashAttackTask extends MultiTickTask<AnimalEntity> {
	private static float EFFECT_BONUS_MULTIPLIER;
	private static float MIN_KNOCKBACK;
	private static float MAX_KNOCKBACK;
	private int cooldownTicks;
	private TargetPredicate predicate;
	private float speed;
	private float knockbackStrength;
	private double maxDistance;
	private double maxEntitySpeed;
	private SoundEvent sound;
	private Vec3d velocity;
	private Vec3d lastPos;
	public DashAttackTask(int cooldownTicks, TargetPredicate predicate, float speed, float knockbackStrength, double maxEntitySpeed, double maxDistance, SoundEvent sound) { throw new UnsupportedOperationException(); }
	protected boolean shouldRun(ServerWorld world, AnimalEntity entity) { throw new UnsupportedOperationException(); }
	protected boolean shouldKeepRunning(ServerWorld world, AnimalEntity entity, long time) { throw new UnsupportedOperationException(); }
	protected void run(ServerWorld world, AnimalEntity entity, long time) { throw new UnsupportedOperationException(); }
	protected void keepRunning(ServerWorld world, AnimalEntity entity, long time) { throw new UnsupportedOperationException(); }
	private void attack(ServerWorld world, AnimalEntity entity, LivingEntity target) { throw new UnsupportedOperationException(); }
	private void knockbackTarget(AnimalEntity entity, LivingEntity target) { throw new UnsupportedOperationException(); }
	protected void finishRunning(ServerWorld world, AnimalEntity entity, long time) { throw new UnsupportedOperationException(); }
	public DashAttackTask() {}
}
