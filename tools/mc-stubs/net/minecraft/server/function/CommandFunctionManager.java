package net.minecraft.server.function;

import com.google.common.collect.ImmutableList;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.logging.LogUtils;
import net.minecraft.command.CommandExecutionContext;
import net.minecraft.command.ReturnValueConsumer;
import net.minecraft.command.permission.LeveledPermissionPredicate;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.command.CommandManager;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.util.Identifier;
import net.minecraft.util.profiler.Profiler;
import net.minecraft.util.profiler.Profilers;
import org.slf4j.Logger;
import java.util.Collection;
import java.util.List;
import java.util.Optional;

public class CommandFunctionManager {
	private static Logger LOGGER;
	private static Identifier TICK_TAG_ID;
	private static Identifier LOAD_TAG_ID;
	private MinecraftServer server;
	private List<CommandFunction<ServerCommandSource>> tickFunctions;
	private boolean justLoaded;
	private FunctionLoader loader;
	public CommandFunctionManager(MinecraftServer server, FunctionLoader loader) { throw new UnsupportedOperationException(); }
	public CommandDispatcher<ServerCommandSource> getDispatcher() { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	private void executeAll(Collection<CommandFunction<ServerCommandSource>> functions, Identifier label) { throw new UnsupportedOperationException(); }
	public void execute(CommandFunction<ServerCommandSource> function, ServerCommandSource source) { throw new UnsupportedOperationException(); }
	public void setFunctions(FunctionLoader loader) { throw new UnsupportedOperationException(); }
	private void load(FunctionLoader loader) { throw new UnsupportedOperationException(); }
	public ServerCommandSource getScheduledCommandSource() { throw new UnsupportedOperationException(); }
	public Optional<CommandFunction<ServerCommandSource>> getFunction(Identifier id) { throw new UnsupportedOperationException(); }
	public List<CommandFunction<ServerCommandSource>> getTag(Identifier id) { throw new UnsupportedOperationException(); }
	public Iterable<Identifier> getAllFunctions() { throw new UnsupportedOperationException(); }
	public Iterable<Identifier> getFunctionTags() { throw new UnsupportedOperationException(); }
	public CommandFunctionManager() {}
}
