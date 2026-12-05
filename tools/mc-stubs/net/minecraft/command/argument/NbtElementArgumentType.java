package net.minecraft.command.argument;

import com.mojang.brigadier.context.CommandContext;
import net.minecraft.nbt.NbtElement;
import net.minecraft.nbt.NbtOps;
import net.minecraft.nbt.SnbtParsing;
import net.minecraft.util.packrat.Parser;
import java.util.Arrays;
import java.util.Collection;

public class NbtElementArgumentType extends ParserBackedArgumentType<NbtElement> {
	private static Collection<String> EXAMPLES;
	private static Parser<NbtElement> PARSER;
	public NbtElementArgumentType() { throw new UnsupportedOperationException(); }
	public static NbtElementArgumentType nbtElement() { throw new UnsupportedOperationException(); }
	public static <S>NbtElement getNbtElement(CommandContext<S> context, String name) { throw new UnsupportedOperationException(); }
	public Collection<String> getExamples() { throw new UnsupportedOperationException(); }
}
