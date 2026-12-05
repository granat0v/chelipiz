package net.minecraft.entity.ai.brain.sensor;

import com.google.common.collect.ImmutableSet;
import net.minecraft.entity.ai.brain.Brain;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.entity.passive.VillagerEntity;
import net.minecraft.registry.RegistryKey;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.GlobalPos;
import net.minecraft.world.World;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class SecondaryPointsOfInterestSensor extends Sensor<VillagerEntity> {
	private static int RUN_TIME;
	private static int SEARCH_RADIUS_XZ;
	private static int SEARCH_RADIUS_Y;
	public SecondaryPointsOfInterestSensor() { throw new UnsupportedOperationException(); }
	protected void sense(ServerWorld world, VillagerEntity entity) { throw new UnsupportedOperationException(); }
	public Set<MemoryModuleType<?>> getOutputMemoryModules() { throw new UnsupportedOperationException(); }
}
