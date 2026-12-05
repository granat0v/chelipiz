package net.minecraft.server.command;

import com.mojang.brigadier.context.CommandContext;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.test.*;
import net.minecraft.util.math.BlockPos;
import java.util.Collection;
import java.util.LinkedList;
import java.util.List;
import java.util.function.Supplier;
import java.util.function.UnaryOperator;
import java.util.stream.Stream;

public class TestFinder implements TestInstanceFinder, TestInstanceBlockFinder {
	static TestInstanceFinder NOOP_TEST_FUNCTION_FINDER;
	static TestInstanceBlockFinder NOOP_TEST_INSTANCE_BLOCK_FINDER;
	private TestInstanceFinder instanceFinder;
	private TestInstanceBlockFinder blockFinder;
	private ServerCommandSource commandSource;
	public Stream<BlockPos> findTestPos() { throw new UnsupportedOperationException(); }
	public static TestFinder.Builder builder() { throw new UnsupportedOperationException(); }
	public TestFinder(ServerCommandSource commandSource, TestInstanceFinder instanceFinder, TestInstanceBlockFinder blockFinder) { throw new UnsupportedOperationException(); }
	public ServerCommandSource getCommandSource() { throw new UnsupportedOperationException(); }
	public Stream<RegistryEntry.Reference<TestInstance>> findTests() { throw new UnsupportedOperationException(); }
	public static class Builder {
		private UnaryOperator<Supplier<Stream<RegistryEntry.Reference<TestInstance>>>> testInstanceFinderMapper;
		private UnaryOperator<Supplier<Stream<BlockPos>>> testInstanceBlockFinderMapper;
		public Builder() { throw new UnsupportedOperationException(); }
		public Builder(UnaryOperator<Supplier<Stream<RegistryEntry.Reference<TestInstance>>>> testInstanceFinderMapper, UnaryOperator<Supplier<Stream<BlockPos>>> testInstanceBlockFinderMapper) { throw new UnsupportedOperationException(); }
		public TestFinder.Builder repeat(int count) { throw new UnsupportedOperationException(); }
		private static <Q>UnaryOperator<Supplier<Stream<Q>>> repeating(int count) { throw new UnsupportedOperationException(); }
		private TestFinder build(ServerCommandSource source, TestInstanceFinder instanceFinder, TestInstanceBlockFinder blockFinder) { throw new UnsupportedOperationException(); }
		public TestFinder surface(CommandContext<ServerCommandSource> context, int radius) { throw new UnsupportedOperationException(); }
		public TestFinder nearest(CommandContext<ServerCommandSource> context) { throw new UnsupportedOperationException(); }
		public TestFinder allStructures(CommandContext<ServerCommandSource> context) { throw new UnsupportedOperationException(); }
		public TestFinder targeted(CommandContext<ServerCommandSource> context) { throw new UnsupportedOperationException(); }
		public TestFinder failed(CommandContext<ServerCommandSource> context, boolean onlyRequired) { throw new UnsupportedOperationException(); }
		public TestFinder selector(CommandContext<ServerCommandSource> context, Collection<RegistryEntry.Reference<TestInstance>> selected) { throw new UnsupportedOperationException(); }
		public TestFinder failed(CommandContext<ServerCommandSource> context) { throw new UnsupportedOperationException(); }
	}
	public TestFinder() {}
}
