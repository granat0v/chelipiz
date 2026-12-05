package net.minecraft.test;

import com.google.common.base.Stopwatch;
import com.google.common.collect.Lists;
import it.unimi.dsi.fastutil.objects.Object2LongMap;
import it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap;
import net.minecraft.block.Blocks;
import net.minecraft.block.entity.TestInstanceBlockEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.text.Text;
import net.minecraft.util.BlockRotation;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockBox;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3i;
import org.jspecify.annotations.Nullable;
import java.util.Collection;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.TimeUnit;
import java.util.stream.Stream;

public class GameTestState {
	private RegistryEntry.Reference<TestInstance> instanceEntry;
	private BlockPos testBlockPos;
	private ServerWorld world;
	private Collection<TestListener> listeners;
	private int tickLimit;
	private Collection<TimedTaskRunner> timedTaskRunners;
	private Object2LongMap<Runnable> ticksByRunnables;
	private boolean initialized;
	private boolean tickedOnce;
	private int tick;
	private boolean started;
	private TestAttemptConfig testAttemptConfig;
	private Stopwatch stopwatch;
	private boolean completed;
	private BlockRotation rotation;
	private TestException exception;
	private TestInstanceBlockEntity blockEntity;
	public GameTestState(RegistryEntry.Reference<TestInstance> instanceEntry, BlockRotation rotation, ServerWorld world, TestAttemptConfig testAttemptConfig) { throw new UnsupportedOperationException(); }
	public void setTestBlockPos(BlockPos testBlockPos) { throw new UnsupportedOperationException(); }
	public GameTestState startCountdown(int additionalExpectedStopTime) { throw new UnsupportedOperationException(); }
	public void initializeImmediately() { throw new UnsupportedOperationException(); }
	public void tick(TestRunContext context) { throw new UnsupportedOperationException(); }
	public void runAtTick(long tick, Runnable runnable) { throw new UnsupportedOperationException(); }
	public Identifier getId() { throw new UnsupportedOperationException(); }
	public BlockPos getPos() { throw new UnsupportedOperationException(); }
	public BlockPos getOrigin() { throw new UnsupportedOperationException(); }
	public Box getBoundingBox() { throw new UnsupportedOperationException(); }
	public TestInstanceBlockEntity getTestInstanceBlockEntity() { throw new UnsupportedOperationException(); }
	public ServerWorld getWorld() { throw new UnsupportedOperationException(); }
	public boolean isPassed() { throw new UnsupportedOperationException(); }
	public boolean isFailed() { throw new UnsupportedOperationException(); }
	public boolean isStarted() { throw new UnsupportedOperationException(); }
	public boolean isCompleted() { throw new UnsupportedOperationException(); }
	public long getElapsedMilliseconds() { throw new UnsupportedOperationException(); }
	public void completeIfSuccessful() { throw new UnsupportedOperationException(); }
	public void fail(Text message) { throw new UnsupportedOperationException(); }
	public void fail(TestException exception) { throw new UnsupportedOperationException(); }
	public TestException getThrowable() { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public void addListener(TestListener listener) { throw new UnsupportedOperationException(); }
	public GameTestState init() { throw new UnsupportedOperationException(); }
	public boolean isRequired() { throw new UnsupportedOperationException(); }
	public boolean isOptional() { throw new UnsupportedOperationException(); }
	public Identifier getStructure() { throw new UnsupportedOperationException(); }
	public BlockRotation getRotation() { throw new UnsupportedOperationException(); }
	public TestInstance getInstance() { throw new UnsupportedOperationException(); }
	public RegistryEntry.Reference<TestInstance> getInstanceEntry() { throw new UnsupportedOperationException(); }
	public int getTickLimit() { throw new UnsupportedOperationException(); }
	public boolean isFlaky() { throw new UnsupportedOperationException(); }
	public int getMaxAttempts() { throw new UnsupportedOperationException(); }
	public int getRequiredSuccesses() { throw new UnsupportedOperationException(); }
	public TestAttemptConfig getTestAttemptConfig() { throw new UnsupportedOperationException(); }
	public Stream<TestListener> streamListeners() { throw new UnsupportedOperationException(); }
	public GameTestState copy() { throw new UnsupportedOperationException(); }
	int getTick() { throw new UnsupportedOperationException(); }
	TimedTaskRunner createTimedTaskRunner() { throw new UnsupportedOperationException(); }
	private void complete() { throw new UnsupportedOperationException(); }
	private void tickTests() { throw new UnsupportedOperationException(); }
	private void start() { throw new UnsupportedOperationException(); }
	private TestInstanceBlockEntity placeTestInstance(BlockPos pos, BlockRotation blockRotation, ServerWorld serverWorld) { throw new UnsupportedOperationException(); }
	public GameTestState() {}
}
