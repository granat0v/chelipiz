package net.minecraft.server.dedicated;

import net.minecraft.server.command.ServerCommandSource;

public class PendingServerCommand {
	public String command;
	public ServerCommandSource source;
	public PendingServerCommand(String command, ServerCommandSource commandSource) { throw new UnsupportedOperationException(); }
	public PendingServerCommand() {}
}
