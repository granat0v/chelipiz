package net.minecraft.command;

import com.google.common.annotations.VisibleForTesting;
import com.mojang.brigadier.RedirectModifier;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.context.ContextChain;
import com.mojang.brigadier.context.ContextChain.Stage;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.server.command.AbstractServerCommandSource;
import net.minecraft.server.function.Tracer;
import net.minecraft.text.Text;
import java.util.Collection;
import java.util.List;

public class SingleCommandAction<T> {
	public static DynamicCommandExceptionType FORK_LIMIT_EXCEPTION;
	private String command;
	private ContextChain<T> contextChain;
	public SingleCommandAction(String command, ContextChain<T> contextChain) { throw new UnsupportedOperationException(); }
	protected void execute(T baseSource, List<T> sources, CommandExecutionContext<T> context, Frame frame, ExecutionFlags flags) { throw new UnsupportedOperationException(); }
	protected void traceCommandStart(CommandExecutionContext<T> context, Frame frame) { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public static class MultiSource<T> extends SingleCommandAction<T> implements CommandAction<T> {
		private ExecutionFlags flags;
		private T baseSource;
		private List<T> sources;
		public MultiSource(String command, ContextChain<T> contextChain, ExecutionFlags flags, T baseSource, List<T> sources) { throw new UnsupportedOperationException(); }
		public void execute(CommandExecutionContext<T> context, Frame frame) { throw new UnsupportedOperationException(); }
		public MultiSource() {}
	}
	public static class SingleSource<T> extends SingleCommandAction<T> implements CommandAction<T> {
		private T source;
		public SingleSource(String command, ContextChain<T> contextChain, T source) { throw new UnsupportedOperationException(); }
		public void execute(CommandExecutionContext<T> context, Frame frame) { throw new UnsupportedOperationException(); }
		public SingleSource() {}
	}
	public static class Sourced<T> extends SingleCommandAction<T> implements SourcedCommandAction<T> {
		public Sourced(String command, ContextChain<T> contextChain) { throw new UnsupportedOperationException(); }
		public void execute(T source, CommandExecutionContext<T> context, Frame frame) { throw new UnsupportedOperationException(); }
		public Sourced() {}
	}
	public SingleCommandAction() {}
}
