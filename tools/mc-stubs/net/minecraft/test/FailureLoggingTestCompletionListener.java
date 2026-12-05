package net.minecraft.test;

import com.mojang.logging.LogUtils;
import net.minecraft.util.Util;
import org.slf4j.Logger;

public class FailureLoggingTestCompletionListener implements TestCompletionListener {
	private static Logger LOGGER;
	public void onTestFailed(GameTestState test) { throw new UnsupportedOperationException(); }
	public void onTestPassed(GameTestState test) { throw new UnsupportedOperationException(); }
}
