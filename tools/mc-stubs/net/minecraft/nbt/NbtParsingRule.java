package net.minecraft.nbt;

import com.mojang.brigadier.StringReader;
import com.mojang.serialization.Dynamic;
import com.mojang.serialization.DynamicOps;
import net.minecraft.util.packrat.ParsingRule;
import net.minecraft.util.packrat.ParsingState;
import org.jspecify.annotations.Nullable;

public class NbtParsingRule<T> implements ParsingRule<StringReader, Dynamic<?>> {
	private StringNbtReader<T> nbtReader;
	public NbtParsingRule(DynamicOps<T> ops) { throw new UnsupportedOperationException(); }
	public Dynamic<T> parse(ParsingState<StringReader> parsingState) { throw new UnsupportedOperationException(); }
	public NbtParsingRule() {}
}
