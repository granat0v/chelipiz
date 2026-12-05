package net.minecraft.test;

import net.minecraft.text.Text;

public class UnknownTestException extends TestException {
	private Throwable cause;
	public UnknownTestException(Throwable cause) { throw new UnsupportedOperationException(); }
	public Text getText() { throw new UnsupportedOperationException(); }
	public UnknownTestException() {}
}
