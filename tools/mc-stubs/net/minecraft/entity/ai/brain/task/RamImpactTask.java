package net.minecraft.entity.ai.brain.task;

import com.google.common.collect.ImmutableMap;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.TargetPredicate;
import net.minecraft.entity.ai.brain.Brain;
import net.minecraft.entity.ai.brain.MemoryModuleState;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.entity.ai.brain.WalkTarget;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.passive.GoatEntity;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.intprovider.UniformIntProvider;
import java.util.List;
import java.util.Optional;
import java.util.function.Function;
import java.util.function.ToDoubleFunction;

public class RamImpactTask extends MultiTickTask<GoatEntity> {
	public static int RUN_TIME;
	public static float SPEED_STRENGTH_MULTIPLIER;
	private static byte STATUS_FINISH_RAM;
	private static float MIN_KNOCKBACK_SPEED;
	private static float MAX_KNOCKBACK_SPEED;
	private static float SPEED_EFFECT_MULTIPLIER;
	private static float KNOCKBACK_BLOCKED_FACTOR;
	private static float KNOCKBACK_UNBLOCKED_FACTOR;
	private static double RAM_REACHED_THRESHOLD;
	private Function<GoatEntity, UniformIntProvider> cooldownRangeFactory;
	private TargetPredicate targetPredicate;
	private float speed;
	private ToDoubleFunction<GoatEntity> strengthMultiplierFactory;
	private Function<GoatEntity, SoundEvent> impactSoundFactory;
	private Function<GoatEntity, SoundEvent> hornBreakSoundFactory;
	private Vec3d direction;
	public RamImpactTask(Function<GoatEntity, UniformIntProvider> cooldownRangeFactory, TargetPredicate targetPredicate, float speed, ToDoubleFunction<GoatEntity> strengthMultiplierFactory, Function<GoatEntity, SoundEvent> impactSoundFactory, Function<GoatEntity, SoundEvent> hornBreakSoundFactory) { throw new UnsupportedOperationException(); }
	protected boolean shouldRun(ServerWorld world, GoatEntity entity) { throw new UnsupportedOperationException(); }
	protected boolean shouldKeepRunning(ServerWorld world, GoatEntity entity, long time) { throw new UnsupportedOperationException(); }
	protected void run(ServerWorld world, GoatEntity entity, long time) { throw new UnsupportedOperationException(); }
	protected void keepRunning(ServerWorld world, GoatEntity entity, long time) { throw new UnsupportedOperationException(); }
	private boolean shouldSnapHorn(ServerWorld world, GoatEntity goat) { throw new UnsupportedOperationException(); }
	protected void finishRam(ServerWorld world, GoatEntity goat) { throw new UnsupportedOperationException(); }
	public RamImpactTask() {}
}
