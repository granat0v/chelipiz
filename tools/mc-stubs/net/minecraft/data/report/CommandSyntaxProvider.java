package net.minecraft.data.report;

import com.mojang.brigadier.CommandDispatcher;
import net.minecraft.command.argument.ArgumentHelper;
import net.minecraft.data.DataOutput;
import net.minecraft.data.DataProvider;
import net.minecraft.data.DataWriter;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.server.command.CommandManager;
import net.minecraft.server.command.ServerCommandSource;
import java.nio.file.Path;
import java.util.concurrent.CompletableFuture;

public class CommandSyntaxProvider implements DataProvider {
	private DataOutput output;
	private CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture;
	public CommandSyntaxProvider(DataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) { throw new UnsupportedOperationException(); }
	public CompletableFuture<?> run(DataWriter writer) { throw new UnsupportedOperationException(); }
	public String getName() { throw new UnsupportedOperationException(); }
	public CommandSyntaxProvider() {}
}
