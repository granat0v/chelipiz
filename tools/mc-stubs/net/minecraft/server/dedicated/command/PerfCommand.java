package net.minecraft.server.dedicated.command;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import com.mojang.logging.LogUtils;
import net.minecraft.SharedConstants;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.command.CommandManager;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.text.Text;
import net.minecraft.util.SystemDetails;
import net.minecraft.util.TimeHelper;
import net.minecraft.util.Util;
import net.minecraft.util.ZipCompressor;
import net.minecraft.util.path.PathUtil;
import net.minecraft.util.profiler.EmptyProfileResult;
import net.minecraft.util.profiler.ProfileResult;
import net.minecraft.util.profiler.RecordDumper;
import org.apache.commons.io.FileUtils;
import org.slf4j.Logger;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Locale;
import java.util.function.Consumer;

public class PerfCommand {
	private static Logger LOGGER;
	private static SimpleCommandExceptionType NOT_RUNNING_EXCEPTION;
	private static SimpleCommandExceptionType ALREADY_RUNNING_EXCEPTION;
	public static void register(CommandDispatcher<ServerCommandSource> dispatcher) { throw new UnsupportedOperationException(); }
	private static int executeStart(ServerCommandSource source) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private static int executeStop(ServerCommandSource source) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private static void saveReport(ServerCommandSource source, Path tempProfilingDirectory, MinecraftServer server) { throw new UnsupportedOperationException(); }
	private static void sendProfilingStoppedMessage(ServerCommandSource source, ProfileResult result) { throw new UnsupportedOperationException(); }
}
