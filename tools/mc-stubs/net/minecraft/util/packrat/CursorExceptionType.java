package net.minecraft.util.packrat;

import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;

public interface CursorExceptionType<T> {
	T create(String input, int cursor);
	static CursorExceptionType<CommandSyntaxException> create(SimpleCommandExceptionType type) { throw new UnsupportedOperationException(); }
	static CursorExceptionType<CommandSyntaxException> create(DynamicCommandExceptionType type, String arg) { throw new UnsupportedOperationException(); }
}
