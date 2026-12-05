package net.minecraft.command.argument;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import net.minecraft.command.CommandSource;
import net.minecraft.server.command.CommandManager;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.text.Text;
import net.minecraft.util.math.Vec2f;
import net.minecraft.util.math.Vec3d;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.concurrent.CompletableFuture;

public class Vec2ArgumentType implements ArgumentType<PosArgument> {
	private static Collection<String> EXAMPLES;
	public static SimpleCommandExceptionType INCOMPLETE_EXCEPTION;
	private boolean centerIntegers;
	public Vec2ArgumentType(boolean centerIntegers) { throw new UnsupportedOperationException(); }
	public static Vec2ArgumentType vec2() { throw new UnsupportedOperationException(); }
	public static Vec2ArgumentType vec2(boolean centerIntegers) { throw new UnsupportedOperationException(); }
	public static Vec2f getVec2(CommandContext<ServerCommandSource> context, String name) { throw new UnsupportedOperationException(); }
	public PosArgument parse(StringReader stringReader) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	public <S>CompletableFuture<Suggestions> listSuggestions(CommandContext<S> context, SuggestionsBuilder builder) { throw new UnsupportedOperationException(); }
	public Collection<String> getExamples() { throw new UnsupportedOperationException(); }
	public Vec2ArgumentType() {}
}
