package net.minecraft.server.command;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import net.minecraft.SharedConstants;
import net.minecraft.text.ClickEvent;
import net.minecraft.text.HoverEvent;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.profiling.jfr.FlightProfiler;
import net.minecraft.util.profiling.jfr.InstanceType;
import java.nio.file.Path;
import java.nio.file.Paths;

public class JfrCommand {
	private static SimpleCommandExceptionType JFR_START_FAILED_EXCEPTION;
	private static DynamicCommandExceptionType JFR_DUMP_FAILED_EXCEPTION;
	public JfrCommand() { throw new UnsupportedOperationException(); }
	public static void register(CommandDispatcher<ServerCommandSource> dispatcher) { throw new UnsupportedOperationException(); }
	private static int executeStart(ServerCommandSource source) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private static int executeStop(ServerCommandSource source) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
}
