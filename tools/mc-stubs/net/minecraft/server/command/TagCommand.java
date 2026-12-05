package net.minecraft.server.command;

import com.google.common.collect.Sets;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import net.minecraft.command.CommandSource;
import net.minecraft.command.argument.EntityArgumentType;
import net.minecraft.entity.Entity;
import net.minecraft.text.Text;
import net.minecraft.text.Texts;
import java.util.Collection;
import java.util.Set;

public class TagCommand {
	private static SimpleCommandExceptionType ADD_FAILED_EXCEPTION;
	private static SimpleCommandExceptionType REMOVE_FAILED_EXCEPTION;
	public static void register(CommandDispatcher<ServerCommandSource> dispatcher) { throw new UnsupportedOperationException(); }
	private static Collection<String> getTags(Collection<? extends Entity> entities) { throw new UnsupportedOperationException(); }
	private static int executeAdd(ServerCommandSource source, Collection<? extends Entity> targets, String tag) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private static int executeRemove(ServerCommandSource source, Collection<? extends Entity> targets, String tag) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private static int executeList(ServerCommandSource source, Collection<? extends Entity> targets) { throw new UnsupportedOperationException(); }
}
