package net.minecraft.entity.ai.brain.task;

import com.google.common.collect.ImmutableMap;
import net.minecraft.entity.EntityAttachmentType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.MathHelper;
import net.minecraft.entity.ai.brain.MemoryModuleState;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.mob.WardenEntity;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Unit;
import net.minecraft.util.math.Vec3d;

public class SonicBoomTask extends MultiTickTask<WardenEntity> {
	private static int HORIZONTAL_RANGE;
	private static int VERTICAL_RANGE;
	private static double VERTICAL_KNOCKBACK_MULTIPLIER;
	private static double HORIZONTAL_KNOCKBACK_MULTIPLIER;
	private static float SONIC_BOOM_DAMAGE;
	private static float SOUND_VOLUME;
	private static float SOUND_PITCH;
	private static byte STATUS_SONIC_BOOM;
	public static int COOLDOWN;
	private static int SOUND_DELAY;
	private static int RUN_TIME;
	public SonicBoomTask() { throw new UnsupportedOperationException(); }
	protected boolean shouldRun(ServerWorld world, WardenEntity entity) { throw new UnsupportedOperationException(); }
	protected boolean shouldKeepRunning(ServerWorld world, WardenEntity entity, long time) { throw new UnsupportedOperationException(); }
	protected void run(ServerWorld world, WardenEntity entity, long time) { throw new UnsupportedOperationException(); }
	protected void keepRunning(ServerWorld world, WardenEntity entity, long time) { throw new UnsupportedOperationException(); }
	protected void finishRunning(ServerWorld world, WardenEntity entity, long time) { throw new UnsupportedOperationException(); }
	public static void cooldown(LivingEntity warden, int cooldown) { throw new UnsupportedOperationException(); }
}
