package net.minecraft.server.command;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.context.ContextChain;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import com.mojang.logging.LogUtils;
import net.minecraft.command.*;
import net.minecraft.command.argument.CommandFunctionArgumentType;
import net.minecraft.command.permission.LeveledPermissionPredicate;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.function.CommandFunction;
import net.minecraft.server.function.MacroException;
import net.minecraft.server.function.Procedure;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.TimeHelper;
import net.minecraft.util.Util;
import net.minecraft.util.profiler.ProfileResult;
import org.apache.commons.io.IOUtils;
import org.slf4j.Logger;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Collection;
import java.util.Locale;

public class DebugCommand {
	static Logger LOGGER;
	private static SimpleCommandExceptionType NOT_RUNNING_EXCEPTION;
	private static SimpleCommandExceptionType ALREADY_RUNNING_EXCEPTION;
	static SimpleCommandExceptionType NO_RECURSION_EXCEPTION;
	static SimpleCommandExceptionType NO_RETURN_RUN_EXCEPTION;
	public static void register(CommandDispatcher<ServerCommandSource> dispatcher) { throw new UnsupportedOperationException(); }
	private static int executeStart(ServerCommandSource source) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private static int executeStop(ServerCommandSource source) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	static class Command extends ControlFlowAware.Helper<ServerCommandSource> implements ControlFlowAware.Command<ServerCommandSource> {
		public void executeInner(ServerCommandSource serverCommandSource, ContextChain<ServerCommandSource> contextChain, ExecutionFlags executionFlags, ExecutionControl<ServerCommandSource> executionControl) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	}
	static class Tracer implements CommandOutput, net.minecraft.server.function.Tracer {
		public static int MARGIN;
		private PrintWriter writer;
		private int lastIndentWidth;
		private boolean expectsCommandResult;
		public Tracer(PrintWriter writer) { throw new UnsupportedOperationException(); }
		private void writeIndent(int width) { throw new UnsupportedOperationException(); }
		private void writeIndentWithoutRememberingWidth(int width) { throw new UnsupportedOperationException(); }
		private void writeNewLine() { throw new UnsupportedOperationException(); }
		public void traceCommandStart(int depth, String command) { throw new UnsupportedOperationException(); }
		public void traceCommandEnd(int depth, String command, int result) { throw new UnsupportedOperationException(); }
		public void traceFunctionCall(int depth, Identifier function, int size) { throw new UnsupportedOperationException(); }
		public void traceError(String message) { throw new UnsupportedOperationException(); }
		public void sendMessage(Text message) { throw new UnsupportedOperationException(); }
		public boolean shouldReceiveFeedback() { throw new UnsupportedOperationException(); }
		public boolean shouldTrackOutput() { throw new UnsupportedOperationException(); }
		public boolean shouldBroadcastConsoleToOps() { throw new UnsupportedOperationException(); }
		public boolean cannotBeSilenced() { throw new UnsupportedOperationException(); }
		public void close() { throw new UnsupportedOperationException(); }
		public Tracer() {}
	}
}
