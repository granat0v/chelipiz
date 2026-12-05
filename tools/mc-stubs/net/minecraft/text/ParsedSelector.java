package net.minecraft.text;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import net.minecraft.command.EntitySelector;
import net.minecraft.command.EntitySelectorReader;

public record ParsedSelector(String raw, EntitySelector selector) {
	public static Codec<ParsedSelector> CODEC;
	public static DataResult<ParsedSelector> parse(String selector) { throw new UnsupportedOperationException(); }
	public boolean equals(Object o) { throw new UnsupportedOperationException(); }
	public int hashCode() { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
}
