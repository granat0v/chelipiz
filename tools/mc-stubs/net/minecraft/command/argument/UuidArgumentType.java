package net.minecraft.command.argument;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.text.Text;
import java.util.Arrays;
import java.util.Collection;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class UuidArgumentType implements ArgumentType<UUID> {
	public static SimpleCommandExceptionType INVALID_UUID;
	private static Collection<String> EXAMPLES;
	private static Pattern VALID_CHARACTERS;
	public static UUID getUuid(CommandContext<ServerCommandSource> context, String name) { throw new UnsupportedOperationException(); }
	public static UuidArgumentType uuid() { throw new UnsupportedOperationException(); }
	public UUID parse(StringReader stringReader) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	public Collection<String> getExamples() { throw new UnsupportedOperationException(); }
}
