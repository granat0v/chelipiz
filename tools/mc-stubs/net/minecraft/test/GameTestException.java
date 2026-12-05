package net.minecraft.test;

import net.minecraft.text.Text;

public class GameTestException extends TestException {
	protected Text message;
	protected int tick;
	public GameTestException(Text message, int tick) { throw new UnsupportedOperationException(); }
	public Text getText() { throw new UnsupportedOperationException(); }
	public String getMessage() { throw new UnsupportedOperationException(); }
	public GameTestException() {}
}
