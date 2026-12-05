package net.minecraft.entity.ai.brain.task;

import com.google.common.collect.ImmutableMap;
import net.minecraft.entity.ai.brain.BlockPosLookTarget;
import net.minecraft.entity.ai.brain.MemoryModuleState;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.intprovider.IntProvider;
import net.minecraft.util.math.random.Random;

public class LookAroundTask extends MultiTickTask<MobEntity> {
	private IntProvider cooldown;
	private float maxYaw;
	private float minPitch;
	private float pitchRange;
	public LookAroundTask(IntProvider cooldown, float maxYaw, float minPitch, float maxPitch) { throw new UnsupportedOperationException(); }
	protected void run(ServerWorld world, MobEntity entity, long time) { throw new UnsupportedOperationException(); }
	public LookAroundTask() {}
}
