package net.minecraft.server.function;

import net.minecraft.text.Text;

public class MacroException extends Exception {
	private Text message;
	public MacroException(Text message) { throw new UnsupportedOperationException(); }
	public Text getTextMessage() { throw new UnsupportedOperationException(); }
	public MacroException() {}
}
