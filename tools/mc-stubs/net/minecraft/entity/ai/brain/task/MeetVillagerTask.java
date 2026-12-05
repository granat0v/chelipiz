package net.minecraft.entity.ai.brain.task;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.brain.EntityLookTarget;
import net.minecraft.entity.ai.brain.LivingTargetCache;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.entity.ai.brain.WalkTarget;
import net.minecraft.util.math.GlobalPos;

public class MeetVillagerTask {
	private static float WALK_SPEED;
	private static double MEETING_RANGE;
	private static double TALK_DISTANCE_SQ;
	private static int MEET_CHANCE;
	public static SingleTickTask<LivingEntity> create() { throw new UnsupportedOperationException(); }
}
