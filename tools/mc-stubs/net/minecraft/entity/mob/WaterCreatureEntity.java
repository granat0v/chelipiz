package net.minecraft.entity.mob;

import net.minecraft.block.Blocks;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.ai.pathing.PathNodeType;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.World;
import net.minecraft.world.WorldAccess;
import net.minecraft.world.WorldView;

public abstract class WaterCreatureEntity extends PathAwareEntity {
	public static int MIN_AMBIENT_SOUND_DELAY;
	private static int MAX_AIR;
	private static float DROWN_DAMAGE;
	private static int SPAWN_DEPTH_OFFSET;
	public WaterCreatureEntity(EntityType<? extends WaterCreatureEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	public boolean canSpawn(WorldView world) { throw new UnsupportedOperationException(); }
	public int getMinAmbientSoundDelay() { throw new UnsupportedOperationException(); }
	protected int getExperienceToDrop(ServerWorld world) { throw new UnsupportedOperationException(); }
	protected void tickWaterBreathingAir(ServerWorld world, int currentAir) { throw new UnsupportedOperationException(); }
	public void baseTick() { throw new UnsupportedOperationException(); }
	public boolean isPushedByFluids() { throw new UnsupportedOperationException(); }
	public boolean canBeLeashed() { throw new UnsupportedOperationException(); }
	public static boolean canSpawn(EntityType<? extends WaterCreatureEntity> type, WorldAccess world, SpawnReason reason, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	public WaterCreatureEntity() {}
}
