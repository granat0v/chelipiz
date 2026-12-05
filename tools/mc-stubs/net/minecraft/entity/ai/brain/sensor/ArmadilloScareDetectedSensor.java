package net.minecraft.entity.ai.brain.sensor;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.server.world.ServerWorld;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.function.BiPredicate;
import java.util.function.Predicate;

public class ArmadilloScareDetectedSensor<T> extends Sensor<T> {
	private BiPredicate<T, LivingEntity> threateningEntityPredicate;
	private Predicate<T> canRollUpPredicate;
	private MemoryModuleType<Boolean> memoryModuleType;
	private int expiry;
	public ArmadilloScareDetectedSensor(int senseInterval, BiPredicate<T, LivingEntity> threateningEntityPredicate, Predicate<T> canRollUpPredicate, MemoryModuleType<Boolean> memoryModuleType, int expiry) { throw new UnsupportedOperationException(); }
	protected void sense(ServerWorld world, T entity) { throw new UnsupportedOperationException(); }
	public Set<MemoryModuleType<?>> getOutputMemoryModules() { throw new UnsupportedOperationException(); }
	public void tryDetectThreat(T entity) { throw new UnsupportedOperationException(); }
	public void onDetected(T entity) { throw new UnsupportedOperationException(); }
	public void clear(T entity) { throw new UnsupportedOperationException(); }
	public ArmadilloScareDetectedSensor() {}
}
