package net.minecraft.test;

import com.google.common.collect.Lists;
import com.mojang.logging.LogUtils;
import net.minecraft.util.Util;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.util.Collection;

public class TestManager {
	public static TestManager INSTANCE;
	private static Logger LOGGER;
	private Collection<GameTestState> tests;
	private TestRunContext runContext;
	private State state;
	public TestManager() { throw new UnsupportedOperationException(); }
	public void start(GameTestState test) { throw new UnsupportedOperationException(); }
	public void clear() { throw new UnsupportedOperationException(); }
	public void setRunContext(TestRunContext runContext) { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	enum State {
		IDLE, RUNNING, HALTING;
	}
}
