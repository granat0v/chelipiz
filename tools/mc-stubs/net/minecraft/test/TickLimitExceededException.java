package net.minecraft.test;

import net.minecraft.text.Text;

public class TickLimitExceededException extends TestException {
	protected Text message;
	public TickLimitExceededException(Text message) { throw new UnsupportedOperationException(); }
	public Text getText() { throw new UnsupportedOperationException(); }
	public TickLimitExceededException() {}
}
