package net.minecraft.datafixer.fix;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.mojang.serialization.Dynamic;
import com.mojang.serialization.DynamicOps;
import net.minecraft.util.JsonHelper;
import net.minecraft.util.LenientJsonParser;
import net.minecraft.util.StrictJsonParser;
import java.util.Optional;

public class TextFixes {
	private static String EMPTY_TEXT;
	public static <T>Dynamic<T> text(DynamicOps<T> ops, String string) { throw new UnsupportedOperationException(); }
	public static <T>Dynamic<T> empty(DynamicOps<T> ops) { throw new UnsupportedOperationException(); }
	public static String text(String string) { throw new UnsupportedOperationException(); }
	public static String translate(String string) { throw new UnsupportedOperationException(); }
	public static <T>Dynamic<T> translate(DynamicOps<T> ops, String key) { throw new UnsupportedOperationException(); }
	public static String parseLenientJson(String json) { throw new UnsupportedOperationException(); }
	public static boolean isValidStrictJson(Dynamic<?> dynamic) { throw new UnsupportedOperationException(); }
	public static Optional<String> getTranslate(String json) { throw new UnsupportedOperationException(); }
}
