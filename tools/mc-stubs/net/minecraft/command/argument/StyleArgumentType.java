package net.minecraft.command.argument;

import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.serialization.DynamicOps;
import net.minecraft.command.CommandRegistryAccess;
import net.minecraft.nbt.NbtElement;
import net.minecraft.nbt.NbtOps;
import net.minecraft.nbt.SnbtParsing;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.util.packrat.Parser;
import java.util.Collection;
import java.util.List;

public class StyleArgumentType extends ParserBackedArgumentType<Style> {
	private static Collection<String> EXAMPLES;
	public static DynamicCommandExceptionType INVALID_STYLE_EXCEPTION;
	private static DynamicOps<NbtElement> OPS;
	private static Parser<NbtElement> PARSER;
	public StyleArgumentType(RegistryWrapper.WrapperLookup registries) { throw new UnsupportedOperationException(); }
	public static Style getStyle(CommandContext<ServerCommandSource> context, String style) { throw new UnsupportedOperationException(); }
	public static StyleArgumentType style(CommandRegistryAccess registryAccess) { throw new UnsupportedOperationException(); }
	public Collection<String> getExamples() { throw new UnsupportedOperationException(); }
	public StyleArgumentType() {}
}
