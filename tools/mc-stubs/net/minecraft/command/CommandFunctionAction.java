package net.minecraft.command;

import net.minecraft.server.command.AbstractServerCommandSource;
import net.minecraft.server.function.Procedure;
import net.minecraft.server.function.Tracer;
import java.util.List;

public class CommandFunctionAction<T> implements SourcedCommandAction<T> {
	private Procedure<T> function;
	private ReturnValueConsumer returnValueConsumer;
	private boolean propagateReturn;
	public CommandFunctionAction(Procedure<T> function, ReturnValueConsumer returnValueConsumer, boolean propagateReturn) { throw new UnsupportedOperationException(); }
	public void execute(T source, CommandExecutionContext<T> context, Frame frame) { throw new UnsupportedOperationException(); }
	public CommandFunctionAction() {}
}
