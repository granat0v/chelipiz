package net.minecraft.server.command;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.ContextChain;
import net.minecraft.command.*;
import java.util.List;

public class ReturnCommand {
	public static <T extends AbstractServerCommandSource<T>>void register(CommandDispatcher<T> dispatcher) { throw new UnsupportedOperationException(); }
	static class FailCommand<T> implements ControlFlowAware.Command<T> {
		public void execute(T abstractServerCommandSource, ContextChain<T> contextChain, ExecutionFlags executionFlags, ExecutionControl<T> executionControl) { throw new UnsupportedOperationException(); }
	}
	static class ReturnRunRedirector<T> implements Forkable.RedirectModifier<T> {
		public void execute(T abstractServerCommandSource, List<T> list, ContextChain<T> contextChain, ExecutionFlags executionFlags, ExecutionControl<T> executionControl) { throw new UnsupportedOperationException(); }
	}
	static class ValueCommand<T> implements ControlFlowAware.Command<T> {
		public void execute(T abstractServerCommandSource, ContextChain<T> contextChain, ExecutionFlags executionFlags, ExecutionControl<T> executionControl) { throw new UnsupportedOperationException(); }
	}
}
