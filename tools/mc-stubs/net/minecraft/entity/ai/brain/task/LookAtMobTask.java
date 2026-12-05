package net.minecraft.entity.ai.brain.task;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.entity.ai.brain.EntityLookTarget;
import net.minecraft.entity.ai.brain.LivingTargetCache;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import java.util.Optional;
import java.util.function.Predicate;

public class LookAtMobTask {
	public static Task<LivingEntity> create(SpawnGroup spawnGroup, float maxDistance) { throw new UnsupportedOperationException(); }
	public static SingleTickTask<LivingEntity> create(EntityType<?> type, float maxDistance) { throw new UnsupportedOperationException(); }
	public static SingleTickTask<LivingEntity> create(float maxDistance) { throw new UnsupportedOperationException(); }
	public static SingleTickTask<LivingEntity> create(Predicate<LivingEntity> predicate, float maxDistance) { throw new UnsupportedOperationException(); }
}
