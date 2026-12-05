package net.minecraft.command;

public record Frame(int depth, ReturnValueConsumer returnValueConsumer, Frame.Control frameControl) {
	public void succeed(int returnValue) { throw new UnsupportedOperationException(); }
	public void fail() { throw new UnsupportedOperationException(); }
	public void doReturn() { throw new UnsupportedOperationException(); }
	public interface Control {
		void discard();
	}
}
