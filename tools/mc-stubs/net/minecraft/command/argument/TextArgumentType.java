package net.minecraft.command.argument;

import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.serialization.DynamicOps;
import net.minecraft.command.CommandRegistryAccess;
import net.minecraft.entity.Entity;
import net.minecraft.nbt.NbtElement;
import net.minecraft.nbt.NbtOps;
import net.minecraft.nbt.SnbtParsing;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.text.Text;
import net.minecraft.text.TextCodecs;
import net.minecraft.text.Texts;
import net.minecraft.util.packrat.Parser;
import org.jspecify.annotations.Nullable;
import java.util.Arrays;
import java.util.Collection;

public class TextArgumentType extends ParserBackedArgumentType<Text> {
	private static Collection<String> EXAMPLES;
	public static DynamicCommandExceptionType INVALID_COMPONENT_EXCEPTION;
	private static DynamicOps<NbtElement> OPS;
	private static Parser<NbtElement> PARSER;
	public TextArgumentType(RegistryWrapper.WrapperLookup registries) { throw new UnsupportedOperationException(); }
	public static Text getTextArgument(CommandContext<ServerCommandSource> context, String name) { throw new UnsupportedOperationException(); }
	public static Text parseTextArgument(CommandContext<ServerCommandSource> context, String name, Entity sender) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	public static Text parseTextArgument(CommandContext<ServerCommandSource> context, String name) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	public static TextArgumentType text(CommandRegistryAccess registryAccess) { throw new UnsupportedOperationException(); }
	public Collection<String> getExamples() { throw new UnsupportedOperationException(); }
	public TextArgumentType() {}
}
