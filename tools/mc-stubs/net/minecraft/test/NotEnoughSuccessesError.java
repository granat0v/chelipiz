package net.minecraft.test;

class NotEnoughSuccessesError extends Throwable {
	public NotEnoughSuccessesError(int attempts, int successes, GameTestState test) { throw new UnsupportedOperationException(); }
	public NotEnoughSuccessesError() {}
}
