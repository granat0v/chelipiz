package net.minecraft.entity.passive;

import com.google.common.collect.ImmutableList;
import org.apache.commons.lang3.tuple.Pair;
import com.mojang.logging.LogUtils;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.ai.brain.*;
import net.minecraft.entity.ai.brain.sensor.Sensor;
import net.minecraft.entity.ai.brain.sensor.SensorType;
import net.minecraft.entity.ai.brain.task.*;
import net.minecraft.entity.mob.PathAwareEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.Unit;
import net.minecraft.util.math.BlockPos;
import org.slf4j.Logger;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

public class SnifferBrain {
	private static Logger LOGGER;
	private static int SNIFF_SEARCH_RADIUS;
	static List<SensorType<? extends Sensor<? super SnifferEntity>>> SENSORS;
	static List<MemoryModuleType<?>> MEMORY_MODULES;
	private static int SNIFF_COOLDOWN_EXPIRY;
	private static float WALK_SPEED;
	private static float FLEE_SPEED;
	private static float TEMPT_SPEED;
	private static float FOLLOW_SPEED;
	protected static Brain<?> create(Brain<SnifferEntity> brain) { throw new UnsupportedOperationException(); }
	static SnifferEntity stopDiggingOrSniffing(SnifferEntity sniffer) { throw new UnsupportedOperationException(); }
	private static void addCoreActivities(Brain<SnifferEntity> brain) { throw new UnsupportedOperationException(); }
	private static void addSniffActivities(Brain<SnifferEntity> brain) { throw new UnsupportedOperationException(); }
	private static void addDigActivities(Brain<SnifferEntity> brain) { throw new UnsupportedOperationException(); }
	private static void addIdleActivities(Brain<SnifferEntity> brain) { throw new UnsupportedOperationException(); }
	static void updateActivities(SnifferEntity sniffer) { throw new UnsupportedOperationException(); }
	static class DiggingTask extends MultiTickTask<SnifferEntity> {
		public DiggingTask(int minRunTime, int maxRunTime) { throw new UnsupportedOperationException(); }
		protected boolean shouldRun(ServerWorld serverWorld, SnifferEntity snifferEntity) { throw new UnsupportedOperationException(); }
		protected boolean shouldKeepRunning(ServerWorld serverWorld, SnifferEntity snifferEntity, long l) { throw new UnsupportedOperationException(); }
		protected void run(ServerWorld serverWorld, SnifferEntity snifferEntity, long l) { throw new UnsupportedOperationException(); }
		protected void finishRunning(ServerWorld serverWorld, SnifferEntity snifferEntity, long l) { throw new UnsupportedOperationException(); }
		public DiggingTask() {}
	}
	static class FeelHappyTask extends MultiTickTask<SnifferEntity> {
		public FeelHappyTask(int minRunTime, int maxRunTime) { throw new UnsupportedOperationException(); }
		protected boolean shouldKeepRunning(ServerWorld serverWorld, SnifferEntity snifferEntity, long l) { throw new UnsupportedOperationException(); }
		protected void run(ServerWorld serverWorld, SnifferEntity snifferEntity, long l) { throw new UnsupportedOperationException(); }
		protected void finishRunning(ServerWorld serverWorld, SnifferEntity snifferEntity, long l) { throw new UnsupportedOperationException(); }
		public FeelHappyTask() {}
	}
	static class FinishDiggingTask extends MultiTickTask<SnifferEntity> {
		public FinishDiggingTask(int runTime) { throw new UnsupportedOperationException(); }
		protected boolean shouldRun(ServerWorld serverWorld, SnifferEntity snifferEntity) { throw new UnsupportedOperationException(); }
		protected boolean shouldKeepRunning(ServerWorld serverWorld, SnifferEntity snifferEntity, long l) { throw new UnsupportedOperationException(); }
		protected void run(ServerWorld serverWorld, SnifferEntity snifferEntity, long l) { throw new UnsupportedOperationException(); }
		protected void finishRunning(ServerWorld serverWorld, SnifferEntity snifferEntity, long l) { throw new UnsupportedOperationException(); }
		public FinishDiggingTask() {}
	}
	static class ScentingTask extends MultiTickTask<SnifferEntity> {
		public ScentingTask(int minRunTime, int maxRunTime) { throw new UnsupportedOperationException(); }
		protected boolean shouldRun(ServerWorld serverWorld, SnifferEntity snifferEntity) { throw new UnsupportedOperationException(); }
		protected boolean shouldKeepRunning(ServerWorld serverWorld, SnifferEntity snifferEntity, long l) { throw new UnsupportedOperationException(); }
		protected void run(ServerWorld serverWorld, SnifferEntity snifferEntity, long l) { throw new UnsupportedOperationException(); }
		protected void finishRunning(ServerWorld serverWorld, SnifferEntity snifferEntity, long l) { throw new UnsupportedOperationException(); }
		public ScentingTask() {}
	}
	static class SearchingTask extends MultiTickTask<SnifferEntity> {
		public SearchingTask() { throw new UnsupportedOperationException(); }
		protected boolean shouldRun(ServerWorld serverWorld, SnifferEntity snifferEntity) { throw new UnsupportedOperationException(); }
		protected boolean shouldKeepRunning(ServerWorld serverWorld, SnifferEntity snifferEntity, long l) { throw new UnsupportedOperationException(); }
		protected void run(ServerWorld serverWorld, SnifferEntity snifferEntity, long l) { throw new UnsupportedOperationException(); }
		protected void finishRunning(ServerWorld serverWorld, SnifferEntity snifferEntity, long l) { throw new UnsupportedOperationException(); }
	}
	static class SniffingTask extends MultiTickTask<SnifferEntity> {
		public SniffingTask(int minRunTime, int maxRunTime) { throw new UnsupportedOperationException(); }
		protected boolean shouldRun(ServerWorld serverWorld, SnifferEntity snifferEntity) { throw new UnsupportedOperationException(); }
		protected boolean shouldKeepRunning(ServerWorld serverWorld, SnifferEntity snifferEntity, long l) { throw new UnsupportedOperationException(); }
		protected void run(ServerWorld serverWorld, SnifferEntity snifferEntity, long l) { throw new UnsupportedOperationException(); }
		protected void finishRunning(ServerWorld serverWorld, SnifferEntity snifferEntity, long l) { throw new UnsupportedOperationException(); }
		public SniffingTask() {}
	}
}
