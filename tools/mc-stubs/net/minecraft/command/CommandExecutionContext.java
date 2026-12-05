package net.minecraft.command;

import com.google.common.collect.Queues;
import com.mojang.brigadier.context.ContextChain;
import com.mojang.logging.LogUtils;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.server.command.AbstractServerCommandSource;
import net.minecraft.server.function.Procedure;
import net.minecraft.server.function.Tracer;
import net.minecraft.util.profiler.Profiler;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.util.Deque;
import java.util.List;

public class CommandExecutionContext<T> implements AutoCloseable {
	private static int MAX_COMMAND_QUEUE_LENGTH;
	private static Logger LOGGER;
	private int maxCommandChainLength;
	private int forkLimit;
	private Profiler profiler;
	private Tracer tracer;
	private int commandsRemaining;
	private boolean queueOverflowed;
	private Deque<CommandQueueEntry<T>> commandQueue;
	private List<CommandQueueEntry<T>> pendingCommands;
	private int currentDepth;
	public CommandExecutionContext(int maxCommandChainLength, int maxCommandForkCount, Profiler profiler) { throw new UnsupportedOperationException(); }
	private static <T extends AbstractServerCommandSource<T>>Frame frame(CommandExecutionContext<T> context, ReturnValueConsumer returnValueConsumer) { throw new UnsupportedOperationException(); }
	public static <T extends AbstractServerCommandSource<T>>void enqueueProcedureCall(CommandExecutionContext<T> context, Procedure<T> procedure, T source, ReturnValueConsumer returnValueConsumer) { throw new UnsupportedOperationException(); }
	public static <T extends AbstractServerCommandSource<T>>void enqueueCommand(CommandExecutionContext<T> context, String command, ContextChain<T> contextChain, T source, ReturnValueConsumer returnValueConsumer) { throw new UnsupportedOperationException(); }
	private void markQueueOverflowed() { throw new UnsupportedOperationException(); }
	public void enqueueCommand(CommandQueueEntry<T> entry) { throw new UnsupportedOperationException(); }
	public void escape(int depth) { throw new UnsupportedOperationException(); }
	public Frame.Control getEscapeControl(int depth) { throw new UnsupportedOperationException(); }
	public void run() { throw new UnsupportedOperationException(); }
	private void queuePendingCommands() { throw new UnsupportedOperationException(); }
	public void setTracer(Tracer tracer) { throw new UnsupportedOperationException(); }
	public Tracer getTracer() { throw new UnsupportedOperationException(); }
	public Profiler getProfiler() { throw new UnsupportedOperationException(); }
	public int getForkLimit() { throw new UnsupportedOperationException(); }
	public void decrementCommandQuota() { throw new UnsupportedOperationException(); }
	public void close() { throw new UnsupportedOperationException(); }
	public CommandExecutionContext() {}
}
