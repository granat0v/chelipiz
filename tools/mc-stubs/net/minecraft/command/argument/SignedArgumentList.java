package net.minecraft.command.argument;

import com.mojang.brigadier.ParseResults;
import com.mojang.brigadier.context.CommandContextBuilder;
import com.mojang.brigadier.context.ParsedCommandNode;
import com.mojang.brigadier.tree.ArgumentCommandNode;
import org.jspecify.annotations.Nullable;
import java.util.ArrayList;
import java.util.List;

public record SignedArgumentList<S>(List<SignedArgumentList.ParsedArgument<S>> arguments) {
	public static <S>boolean isNotEmpty(ParseResults<S> parseResults) { throw new UnsupportedOperationException(); }
	public static <S>SignedArgumentList<S> of(ParseResults<S> parseResults) { throw new UnsupportedOperationException(); }
	private static <S>List<SignedArgumentList.ParsedArgument<S>> collectDecoratableArguments(String argumentName, CommandContextBuilder<S> builder) { throw new UnsupportedOperationException(); }
	public SignedArgumentList.ParsedArgument<S> get(String name) { throw new UnsupportedOperationException(); }
	public record ParsedArgument<S>(ArgumentCommandNode<S, ?> node, String value) {
		public String getNodeName() { throw new UnsupportedOperationException(); }
	}
}
