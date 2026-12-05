package net.minecraft.command.argument;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.util.Identifier;
import java.util.Arrays;
import java.util.Collection;

public class IdentifierArgumentType implements ArgumentType<Identifier> {
	private static Collection<String> EXAMPLES;
	public static IdentifierArgumentType identifier() { throw new UnsupportedOperationException(); }
	public static Identifier getIdentifier(CommandContext<ServerCommandSource> context, String name) { throw new UnsupportedOperationException(); }
	public Identifier parse(StringReader stringReader) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	public Collection<String> getExamples() { throw new UnsupportedOperationException(); }
}
