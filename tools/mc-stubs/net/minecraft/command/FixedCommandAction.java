package net.minecraft.command;

import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.context.ContextChain;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import net.minecraft.server.command.AbstractServerCommandSource;
import net.minecraft.server.function.Tracer;

public class FixedCommandAction<T> implements SourcedCommandAction<T> {
	private String command;
	private ExecutionFlags flags;
	private CommandContext<T> context;
	public FixedCommandAction(String command, ExecutionFlags flags, CommandContext<T> context) { throw new UnsupportedOperationException(); }
	public void execute(T source, CommandExecutionContext<T> executionContext, Frame frame) { throw new UnsupportedOperationException(); }
	public FixedCommandAction() {}
}
