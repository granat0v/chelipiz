package net.minecraft.test;

public class TestFailureLogger {
	private static TestCompletionListener completionListener;
	public static void setCompletionListener(TestCompletionListener listener) { throw new UnsupportedOperationException(); }
	public static void failTest(GameTestState test) { throw new UnsupportedOperationException(); }
	public static void passTest(GameTestState test) { throw new UnsupportedOperationException(); }
	public static void stop() { throw new UnsupportedOperationException(); }
}
