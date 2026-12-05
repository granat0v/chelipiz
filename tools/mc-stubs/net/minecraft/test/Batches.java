package net.minecraft.test;

import com.google.common.collect.Lists;
import com.google.common.collect.Streams;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.BlockRotation;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Batches {
	private static int BATCH_SIZE;
	public static Decorator DEFAULT_DECORATOR;
	public static List<GameTestBatch> batch(Collection<RegistryEntry.Reference<TestInstance>> instances, Decorator decorator, ServerWorld world) { throw new UnsupportedOperationException(); }
	public static TestRunContext.Batcher defaultBatcher() { throw new UnsupportedOperationException(); }
	public static TestRunContext.Batcher batcher(int batchSize) { throw new UnsupportedOperationException(); }
	public static GameTestBatch create(Collection<GameTestState> states, RegistryEntry<TestEnvironmentDefinition> environment, int index) { throw new UnsupportedOperationException(); }
	public interface Decorator {
		Stream<GameTestState> decorate(RegistryEntry.Reference<TestInstance> instance, ServerWorld world);
	}
}
