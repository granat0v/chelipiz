package net.minecraft.nbt;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.DynamicOps;
import com.mojang.serialization.Lifecycle;
import net.minecraft.text.Text;
import net.minecraft.util.packrat.PackratParser;

public class StringNbtReader<T> {
	public static SimpleCommandExceptionType TRAILING;
	public static SimpleCommandExceptionType EXPECTED_COMPOUND;
	public static char COMMA;
	public static char COLON;
	private static StringNbtReader<NbtElement> DEFAULT_READER;
	public static Codec<NbtCompound> STRINGIFIED_CODEC;
	public static Codec<NbtCompound> NBT_COMPOUND_CODEC;
	private DynamicOps<T> ops;
	private PackratParser<T> parser;
	public StringNbtReader(DynamicOps<T> ops, PackratParser<T> parser) { throw new UnsupportedOperationException(); }
	public DynamicOps<T> getOps() { throw new UnsupportedOperationException(); }
	public static <T>StringNbtReader<T> fromOps(DynamicOps<T> ops) { throw new UnsupportedOperationException(); }
	public static NbtCompound readCompound(String snbt) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	public T read(String snbt) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	public T read(StringReader reader) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	public T readAsArgument(StringReader reader) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	public static NbtCompound readCompoundAsArgument(StringReader reader) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private static NbtCompound expectCompound(StringReader reader, NbtElement element) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	public StringNbtReader() {}
}
