package net.minecraft.entity.ai.brain.task;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.mob.BreezeEntity;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.RaycastContext;

public class BreezeMovementUtil {
	private static double MAX_MOVE_DISTANCE;
	private static float BEHIND_TARGET_ANGLE_SPREAD;
	private static float BEHIND_TARGET_MIN_DIST;
	private static float BEHIND_TARGET_MAX_DIST;
	public static Vec3d getRandomPosBehindTarget(LivingEntity target, Random random) { throw new UnsupportedOperationException(); }
	public static boolean canMoveTo(BreezeEntity breeze, Vec3d pos) { throw new UnsupportedOperationException(); }
	private static double getMaxMoveDistance(BreezeEntity breeze) { throw new UnsupportedOperationException(); }
}
