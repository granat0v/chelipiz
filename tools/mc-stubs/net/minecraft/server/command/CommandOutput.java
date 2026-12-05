package net.minecraft.server.command;

import net.minecraft.text.Text;

public interface CommandOutput {
	public static final CommandOutput DUMMY = null;
	void sendMessage(Text message);
	boolean shouldReceiveFeedback();
	boolean shouldTrackOutput();
	boolean shouldBroadcastConsoleToOps();
	default boolean cannotBeSilenced() { throw new UnsupportedOperationException(); }
}
