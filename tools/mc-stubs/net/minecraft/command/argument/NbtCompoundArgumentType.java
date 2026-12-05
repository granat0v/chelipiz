package net.minecraft.command.argument;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.StringNbtReader;
import java.util.Arrays;
import java.util.Collection;

public class NbtCompoundArgumentType implements ArgumentType<NbtCompound> {
	private static Collection<String> EXAMPLES;
	public NbtCompoundArgumentType() { throw new UnsupportedOperationException(); }
	public static NbtCompoundArgumentType nbtCompound() { throw new UnsupportedOperationException(); }
	public static <S>NbtCompound getNbtCompound(CommandContext<S> context, String name) { throw new UnsupportedOperationException(); }
	public NbtCompound parse(StringReader stringReader) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	public Collection<String> getExamples() { throw new UnsupportedOperationException(); }
}
