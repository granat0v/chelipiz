package net.minecraft.command;

public interface ReturnValueConsumer {
	public static final ReturnValueConsumer EMPTY = null;
	void onResult(boolean successful, int returnValue);
	default void onSuccess(int returnValue) { throw new UnsupportedOperationException(); }
	default void onFailure() { throw new UnsupportedOperationException(); }
	static ReturnValueConsumer chain(ReturnValueConsumer first, ReturnValueConsumer second) { throw new UnsupportedOperationException(); }
}
