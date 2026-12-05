package net.minecraft.command.argument;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.text.Text;
import net.minecraft.util.math.Direction;
import java.util.Arrays;
import java.util.Collection;
import java.util.EnumSet;

public class SwizzleArgumentType implements ArgumentType<EnumSet<Direction.Axis>> {
	private static Collection<String> EXAMPLES;
	private static SimpleCommandExceptionType INVALID_SWIZZLE_EXCEPTION;
	public static SwizzleArgumentType swizzle() { throw new UnsupportedOperationException(); }
	public static EnumSet<Direction.Axis> getSwizzle(CommandContext<ServerCommandSource> context, String name) { throw new UnsupportedOperationException(); }
	public EnumSet<Direction.Axis> parse(StringReader stringReader) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	public Collection<String> getExamples() { throw new UnsupportedOperationException(); }
}
