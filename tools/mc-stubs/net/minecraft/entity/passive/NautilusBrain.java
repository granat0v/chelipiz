package net.minecraft.entity.passive;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import org.apache.commons.lang3.tuple.Pair;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.TargetPredicate;
import net.minecraft.entity.ai.brain.*;
import net.minecraft.entity.ai.brain.sensor.Sensor;
import net.minecraft.entity.ai.brain.sensor.SensorType;
import net.minecraft.entity.ai.brain.task.*;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.tag.EntityTypeTags;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.intprovider.UniformIntProvider;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.rule.GameRules;
import java.util.Optional;
import java.util.function.Predicate;

public class NautilusBrain {
	private static float IDLE_MOVE_SPEED;
	private static float TEMPT_MOVE_SPEED;
	private static float BREED_MOVE_SPEED;
	private static float FLEE_MOVE_SPEED;
	private static UniformIntProvider ATTACK_TARGET_COOLDOWN;
	private static float DASH_ATTACK_SPEED;
	private static float DASH_ATTACK_MAX_SPEED;
	private static int ANGRY_AT_MEMORY_DURATION;
	private static int DASH_ATTACK_COOLDOWN;
	private static double DASH_ATTACK_RANGE;
	private static double DASH_ATTACK_MIN_RANGE;
	public static TargetPredicate FIGHT_TARGET_PREDICATE;
	protected static ImmutableList<SensorType<? extends Sensor<? super NautilusEntity>>> SENSORS;
	protected static ImmutableList<MemoryModuleType<?>> MEMORY_MODULES;
	protected static void initialize(AbstractNautilusEntity nautilus, Random random) { throw new UnsupportedOperationException(); }
	protected static Brain.Profile<NautilusEntity> createProfile() { throw new UnsupportedOperationException(); }
	protected static Brain<?> create(Brain<NautilusEntity> brain) { throw new UnsupportedOperationException(); }
	private static void addCoreActivities(Brain<NautilusEntity> brain) { throw new UnsupportedOperationException(); }
	private static void addIdleActivities(Brain<NautilusEntity> brain) { throw new UnsupportedOperationException(); }
	private static void addFightActivities(Brain<NautilusEntity> brain) { throw new UnsupportedOperationException(); }
	public static Optional<? extends LivingEntity> findAttackTarget(ServerWorld world, AbstractNautilusEntity nautilus) { throw new UnsupportedOperationException(); }
	protected static void onDamage(ServerWorld world, AbstractNautilusEntity nautilus, LivingEntity attacker) { throw new UnsupportedOperationException(); }
	private static boolean isTarget(LivingEntity entity) { throw new UnsupportedOperationException(); }
	public static void updateActivities(NautilusEntity nautilus) { throw new UnsupportedOperationException(); }
	public static Predicate<ItemStack> getNautilusFoodPredicate() { throw new UnsupportedOperationException(); }
}
