package net.minecraft.entity.ai.brain.sensor;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.registry.tag.EntityTypeTags;
import net.minecraft.server.world.ServerWorld;

public class AxolotlAttackablesSensor extends NearestVisibleLivingEntitySensor {
	public static float TARGET_RANGE;
	private static double TARGET_RANGE_SQUARED;
	protected boolean matches(ServerWorld world, LivingEntity entity, LivingEntity target) { throw new UnsupportedOperationException(); }
	private boolean canHunt(LivingEntity axolotl, LivingEntity target) { throw new UnsupportedOperationException(); }
	private boolean isAlwaysHostileTo(LivingEntity target) { throw new UnsupportedOperationException(); }
	private boolean isInRange(LivingEntity axolotl, LivingEntity target) { throw new UnsupportedOperationException(); }
	protected MemoryModuleType<LivingEntity> getOutputMemoryModule() { throw new UnsupportedOperationException(); }
}
