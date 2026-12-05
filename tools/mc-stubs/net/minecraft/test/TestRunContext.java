package net.minecraft.test;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.Lists;
import com.mojang.logging.LogUtils;
import it.unimi.dsi.fastutil.longs.LongArraySet;
import it.unimi.dsi.fastutil.longs.LongSet;
import net.minecraft.block.entity.TestInstanceBlockEntity;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.Util;
import net.minecraft.util.math.ChunkPos;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class TestRunContext {
	public static int DEFAULT_TESTS_PER_ROW;
	private static Logger LOGGER;
	public ServerWorld world;
	private TestManager manager;
	private List<GameTestState> states;
	private ImmutableList<GameTestBatch> batches;
	public List<BatchListener> batchListeners;
	private List<GameTestState> toBeRetried;
	private Batcher batcher;
	private boolean stopped;
	private RegistryEntry<TestEnvironmentDefinition> environment;
	private TestStructureSpawner reuseSpawner;
	private TestStructureSpawner initialSpawner;
	public boolean stopAfterFailure;
	private boolean clearBetweenBatches;
	public TestRunContext(Batcher batcher, Collection<GameTestBatch> batches, ServerWorld world, TestManager manager, TestStructureSpawner reuseSpawner, TestStructureSpawner initialSpawner, boolean stopAfterFailure, boolean clearBetweenBatches) { throw new UnsupportedOperationException(); }
	public List<GameTestState> getStates() { throw new UnsupportedOperationException(); }
	public void start() { throw new UnsupportedOperationException(); }
	public void clear() { throw new UnsupportedOperationException(); }
	public void retry(GameTestState state) { throw new UnsupportedOperationException(); }
	void runBatch(int batchIndex) { throw new UnsupportedOperationException(); }
	void clearEnvironment() { throw new UnsupportedOperationException(); }
	private void onFinish() { throw new UnsupportedOperationException(); }
	public void addBatchListener(BatchListener batchListener) { throw new UnsupportedOperationException(); }
	private Collection<GameTestState> prepareStructures(Collection<GameTestState> oldStates) { throw new UnsupportedOperationException(); }
	private Optional<GameTestState> prepareStructure(GameTestState oldState) { throw new UnsupportedOperationException(); }
	public interface Batcher {
		Collection<GameTestBatch> batch(Collection<GameTestState> states);
	}
	public static class Builder {
		private ServerWorld world;
		private TestManager manager;
		private Batcher batcher;
		private TestStructureSpawner reuseSpawner;
		private TestStructureSpawner initialSpawner;
		private Collection<GameTestBatch> batches;
		private boolean stopAfterFailure;
		private boolean clearBetweenBatches;
		public Builder(Collection<GameTestBatch> batches, ServerWorld world) { throw new UnsupportedOperationException(); }
		public static Builder of(Collection<GameTestBatch> batches, ServerWorld world) { throw new UnsupportedOperationException(); }
		public static Builder ofStates(Collection<GameTestState> states, ServerWorld world) { throw new UnsupportedOperationException(); }
		public Builder stopAfterFailure() { throw new UnsupportedOperationException(); }
		public Builder clearBetweenBatches() { throw new UnsupportedOperationException(); }
		public Builder initialSpawner(TestStructureSpawner initialSpawner) { throw new UnsupportedOperationException(); }
		public Builder reuseSpawner(TestStructurePlacer reuseSpawner) { throw new UnsupportedOperationException(); }
		public Builder batcher(Batcher batcher) { throw new UnsupportedOperationException(); }
		public TestRunContext build() { throw new UnsupportedOperationException(); }
		public Builder() {}
	}
	public interface TestStructureSpawner {
		public static final TestStructureSpawner REUSE = null;
		public static final TestStructureSpawner NOOP = null;
		Optional<GameTestState> spawnStructure(GameTestState oldState);
		default void onBatch(ServerWorld world) { throw new UnsupportedOperationException(); }
	}
	public TestRunContext() {}
}
