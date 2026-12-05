package net.minecraft.command;

import net.minecraft.server.command.AbstractServerCommandSource;
import java.util.function.Consumer;

public class IsolatedCommandAction<T> implements CommandAction<T> {
	private Consumer<ExecutionControl<T>> controlConsumer;
	private ReturnValueConsumer returnValueConsumer;
	public IsolatedCommandAction(Consumer<ExecutionControl<T>> controlConsumer, ReturnValueConsumer returnValueConsumer) { throw new UnsupportedOperationException(); }
	public void execute(CommandExecutionContext<T> context, Frame frame) { throw new UnsupportedOperationException(); }
	public IsolatedCommandAction() {}
}
