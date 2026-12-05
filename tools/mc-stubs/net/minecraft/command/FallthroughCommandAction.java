package net.minecraft.command;

import net.minecraft.server.command.AbstractServerCommandSource;

public class FallthroughCommandAction<T> implements CommandAction<T> {
	private static FallthroughCommandAction INSTANCE;
	public static <T extends AbstractServerCommandSource<T>>CommandAction<T> getInstance() { throw new UnsupportedOperationException(); }
	public void execute(CommandExecutionContext<T> context, Frame frame) { throw new UnsupportedOperationException(); }
}
