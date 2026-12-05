package net.minecraft.entity.effect;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.mob.SilverfishEntity;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.random.Random;
import org.joml.Vector3f;
import java.util.function.ToIntFunction;

class InfestedStatusEffect extends StatusEffect {
	private static float SPAWN_ANGLE_RANGE;
	private static float VELOCITY_HORIZONTAL_SCALE;
	private static float VELOCITY_VERTICAL_SCALE;
	private float silverfishChance;
	private ToIntFunction<Random> silverfishCountFunction;
	public InfestedStatusEffect(StatusEffectCategory category, int color, float silverfishChance, ToIntFunction<Random> silverfishCountFunction) { throw new UnsupportedOperationException(); }
	public void onEntityDamage(ServerWorld world, LivingEntity entity, int amplifier, DamageSource source, float amount) { throw new UnsupportedOperationException(); }
	private void spawnSilverfish(ServerWorld world, LivingEntity entity, double x, double y, double z) { throw new UnsupportedOperationException(); }
	public InfestedStatusEffect() {}
}
