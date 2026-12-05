package net.minecraft.entity.ai.brain.sensor;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.entity.passive.ArmadilloEntity;
import net.minecraft.entity.passive.FrogBrain;
import net.minecraft.entity.passive.NautilusBrain;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import java.util.function.Supplier;

public class SensorType<U> {
	public static SensorType<DummySensor> DUMMY;
	public static SensorType<NearestItemsSensor> NEAREST_ITEMS;
	public static SensorType<NearestLivingEntitiesSensor<LivingEntity>> NEAREST_LIVING_ENTITIES;
	public static SensorType<NearestPlayersSensor> NEAREST_PLAYERS;
	public static SensorType<NearestBedSensor> NEAREST_BED;
	public static SensorType<HurtBySensor> HURT_BY;
	public static SensorType<VillagerHostilesSensor> VILLAGER_HOSTILES;
	public static SensorType<VillagerBabiesSensor> VILLAGER_BABIES;
	public static SensorType<SecondaryPointsOfInterestSensor> SECONDARY_POIS;
	public static SensorType<GolemLastSeenSensor> GOLEM_DETECTED;
	public static SensorType<ArmadilloScareDetectedSensor<ArmadilloEntity>> ARMADILLO_SCARE_DETECTED;
	public static SensorType<PiglinSpecificSensor> PIGLIN_SPECIFIC_SENSOR;
	public static SensorType<PiglinBruteSpecificSensor> PIGLIN_BRUTE_SPECIFIC_SENSOR;
	public static SensorType<HoglinSpecificSensor> HOGLIN_SPECIFIC_SENSOR;
	public static SensorType<NearestVisibleAdultSensor> NEAREST_ADULT;
	public static SensorType<NearestVisibleAdultSensor> NEAREST_ADULT_ANY_TYPE;
	public static SensorType<AxolotlAttackablesSensor> AXOLOTL_ATTACKABLES;
	public static SensorType<TemptationsSensor> FOOD_TEMPTATIONS;
	public static SensorType<TemptationsSensor> FROG_TEMPTATIONS;
	public static SensorType<TemptationsSensor> NAUTILUS_TEMPTATIONS;
	public static SensorType<FrogAttackablesSensor> FROG_ATTACKABLES;
	public static SensorType<IsInWaterSensor> IS_IN_WATER;
	public static SensorType<WardenAttackablesSensor> WARDEN_ENTITY_SENSOR;
	public static SensorType<BreezeAttackablesSensor> BREEZE_ATTACK_ENTITY_SENSOR;
	private Supplier<U> factory;
	public SensorType(Supplier<U> factory) { throw new UnsupportedOperationException(); }
	public U create() { throw new UnsupportedOperationException(); }
	private static <U extends Sensor<?>>SensorType<U> register(String id, Supplier<U> factory) { throw new UnsupportedOperationException(); }
	public SensorType() {}
}
