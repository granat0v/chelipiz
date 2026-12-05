package net.minecraft.test;

import com.google.common.collect.Lists;
import java.util.Collection;
import java.util.function.Consumer;
import java.util.stream.Collectors;

public class TestSet {
	private static char NOT_STARTED;
	private static char RUNNING;
	private static char PASS;
	private static char OPTIONAL_FAIL;
	private static char REQUIRED_FAIL;
	private Collection<GameTestState> tests;
	private Collection<TestListener> listeners;
	public TestSet() { throw new UnsupportedOperationException(); }
	public TestSet(Collection<GameTestState> tests) { throw new UnsupportedOperationException(); }
	public void add(GameTestState test) { throw new UnsupportedOperationException(); }
	public void addListener(TestListener listener) { throw new UnsupportedOperationException(); }
	public void addListener(Consumer<GameTestState> onFailed) { throw new UnsupportedOperationException(); }
	public int getFailedRequiredTestCount() { throw new UnsupportedOperationException(); }
	public int getFailedOptionalTestCount() { throw new UnsupportedOperationException(); }
	public int getCompletedTestCount() { throw new UnsupportedOperationException(); }
	public boolean failed() { throw new UnsupportedOperationException(); }
	public boolean hasFailedOptionalTests() { throw new UnsupportedOperationException(); }
	public Collection<GameTestState> getRequiredTests() { throw new UnsupportedOperationException(); }
	public Collection<GameTestState> getOptionalTests() { throw new UnsupportedOperationException(); }
	public int getTestCount() { throw new UnsupportedOperationException(); }
	public boolean isDone() { throw new UnsupportedOperationException(); }
	public String getResultString() { throw new UnsupportedOperationException(); }
	public void remove(GameTestState state) { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
}
