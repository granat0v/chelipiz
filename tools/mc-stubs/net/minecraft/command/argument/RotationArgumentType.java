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

public class RotationArgumentType implements ArgumentType<PosArgument> {
	private static Collection<String> EXAMPLES;
	public static SimpleCommandExceptionType INCOMPLETE_ROTATION_EXCEPTION;
	public static RotationArgumentType rotation() { throw new UnsupportedOperationException(); }
	public static PosArgument getRotation(CommandContext<ServerCommandSource> context, String name) { throw new UnsupportedOperationException(); }
	public PosArgument parse(StringReader stringReader) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	public Collection<String> getExamples() { throw new UnsupportedOperationException(); }
}
