package net.minecraft.util;

import net.minecraft.text.Text;

public class TextifiedException extends Exception {
	private Text messageText;
	public TextifiedException(Text messageText) { throw new UnsupportedOperationException(); }
	public TextifiedException(Text messageText, Throwable cause) { throw new UnsupportedOperationException(); }
	public Text getMessageText() { throw new UnsupportedOperationException(); }
	public TextifiedException() {}
}
