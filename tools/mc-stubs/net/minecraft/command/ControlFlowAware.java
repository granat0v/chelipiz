package net.minecraft.command;

import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.context.ContextChain;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import net.minecraft.server.command.AbstractServerCommandSource;
import net.minecraft.server.function.Tracer;
import org.jspecify.annotations.Nullable;

public interface ControlFlowAware<T> {
	void execute(T source, ContextChain<T> contextChain, ExecutionFlags flags, ExecutionControl<T> control);
	interface Command<T> extends com.mojang.brigadier.Command<T>, ControlFlowAware<T> {
		default int run(CommandContext<T> context) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	}
	abstract class Helper<T> implements ControlFlowAware<T> {
		public final void execute(T source, ContextChain<T> contextChain, ExecutionFlags flags, ExecutionControl<T> control) { throw new UnsupportedOperationException(); }
		protected void sendError(CommandSyntaxException exception, T source, ExecutionFlags flags, Tracer tracer) { throw new UnsupportedOperationException(); }
		protected abstract void executeInner(T source, ContextChain<T> contextChain, ExecutionFlags flags, ExecutionControl<T> control) throws CommandSyntaxException;
	}
}
