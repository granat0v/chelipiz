package net.minecraft.entity.ai.brain.sensor;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.entity.passive.FrogEntity;
import net.minecraft.server.world.ServerWorld;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class FrogAttackablesSensor extends NearestVisibleLivingEntitySensor {
	public static float RANGE;
	protected boolean matches(ServerWorld world, LivingEntity entity, LivingEntity target) { throw new UnsupportedOperationException(); }
	private boolean isTargetUnreachable(LivingEntity entity, LivingEntity target) { throw new UnsupportedOperationException(); }
	protected MemoryModuleType<LivingEntity> getOutputMemoryModule() { throw new UnsupportedOperationException(); }
}
