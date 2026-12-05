package net.minecraft.command.argument;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import net.minecraft.predicate.NumberRange;
import net.minecraft.server.command.ServerCommandSource;
import java.util.Arrays;
import java.util.Collection;

public interface NumberRangeArgumentType<T> extends ArgumentType<T> {
	static NumberRangeArgumentType.IntRangeArgumentType intRange() { throw new UnsupportedOperationException(); }
	static NumberRangeArgumentType.FloatRangeArgumentType floatRange() { throw new UnsupportedOperationException(); }
	public static class FloatRangeArgumentType implements NumberRangeArgumentType<NumberRange.DoubleRange> {
		private static Collection<String> EXAMPLES;
		public static NumberRange.DoubleRange getRangeArgument(CommandContext<ServerCommandSource> context, String name) { throw new UnsupportedOperationException(); }
		public NumberRange.DoubleRange parse(StringReader stringReader) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
		public Collection<String> getExamples() { throw new UnsupportedOperationException(); }
	}
	public static class IntRangeArgumentType implements NumberRangeArgumentType<NumberRange.IntRange> {
		private static Collection<String> EXAMPLES;
		public static NumberRange.IntRange getRangeArgument(CommandContext<ServerCommandSource> context, String name) { throw new UnsupportedOperationException(); }
		public NumberRange.IntRange parse(StringReader stringReader) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
		public Collection<String> getExamples() { throw new UnsupportedOperationException(); }
	}
}
