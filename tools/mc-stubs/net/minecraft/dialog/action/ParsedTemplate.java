package net.minecraft.dialog.action;

import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import net.minecraft.command.MacroInvocation;
import java.util.List;
import java.util.Map;

public class ParsedTemplate {
	public static Codec<ParsedTemplate> CODEC;
	public static Codec<String> NAME_CODEC;
	private String raw;
	private MacroInvocation parsed;
	public ParsedTemplate(String raw, MacroInvocation parsed) { throw new UnsupportedOperationException(); }
	private static DataResult<ParsedTemplate> parse(String raw) { throw new UnsupportedOperationException(); }
	public String apply(Map<String, String> args) { throw new UnsupportedOperationException(); }
	public ParsedTemplate() {}
}
