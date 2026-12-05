package net.minecraft.test;

import com.google.common.base.MoreObjects;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.block.entity.TestInstanceBlockEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.Util;
import net.minecraft.util.math.BlockPos;
import org.apache.commons.lang3.exception.ExceptionUtils;
import java.util.Locale;
import java.util.Optional;

class StructureTestListener implements TestListener {
	private int attempt;
	private int successes;
	public void onStarted(GameTestState test) { throw new UnsupportedOperationException(); }
	public void onPassed(GameTestState test, TestRunContext context) { throw new UnsupportedOperationException(); }
	public void onFailed(GameTestState test, TestRunContext context) { throw new UnsupportedOperationException(); }
	public void onRetry(GameTestState lastState, GameTestState nextState, TestRunContext context) { throw new UnsupportedOperationException(); }
	public static void passTest(GameTestState test, String output) { throw new UnsupportedOperationException(); }
	protected static void failTest(GameTestState test, Throwable output) { throw new UnsupportedOperationException(); }
	protected static void finishFailedTest(GameTestState test, Throwable output) { throw new UnsupportedOperationException(); }
	protected static void sendMessageToAllPlayers(ServerWorld world, Formatting formatting, String message) { throw new UnsupportedOperationException(); }
	private void retry(GameTestState state, TestRunContext context, boolean lastPassed) { throw new UnsupportedOperationException(); }
	private static void finishPassedTest(GameTestState test, String output) { throw new UnsupportedOperationException(); }
	private static Optional<TestInstanceBlockEntity> getTestInstanceBlockEntity(GameTestState state) { throw new UnsupportedOperationException(); }
}
