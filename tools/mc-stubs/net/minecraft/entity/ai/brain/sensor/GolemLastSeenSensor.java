package net.minecraft.entity.ai.brain.sensor;

import com.google.common.collect.ImmutableSet;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.server.world.ServerWorld;
import java.util.List;
import java.util.Optional;
import java.util.Set;

public class GolemLastSeenSensor extends Sensor<LivingEntity> {
	private static int RUN_TIME;
	private static int GOLEM_DETECTED_WARMUP;
	public GolemLastSeenSensor() { throw new UnsupportedOperationException(); }
	public GolemLastSeenSensor(int senseInterval) { throw new UnsupportedOperationException(); }
	protected void sense(ServerWorld world, LivingEntity entity) { throw new UnsupportedOperationException(); }
	public Set<MemoryModuleType<?>> getOutputMemoryModules() { throw new UnsupportedOperationException(); }
	public static void senseIronGolem(LivingEntity entity) { throw new UnsupportedOperationException(); }
	public static void rememberIronGolem(LivingEntity entity) { throw new UnsupportedOperationException(); }
}
