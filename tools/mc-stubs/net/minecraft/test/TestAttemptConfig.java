package net.minecraft.test;

public record TestAttemptConfig(int numberOfTries, boolean haltOnFailure) {
	private static TestAttemptConfig ONCE;
	public static TestAttemptConfig once() { throw new UnsupportedOperationException(); }
	public boolean isDisabled() { throw new UnsupportedOperationException(); }
	public boolean shouldTestAgain(int attempt, int successes) { throw new UnsupportedOperationException(); }
	public boolean needsMultipleAttempts() { throw new UnsupportedOperationException(); }
}
