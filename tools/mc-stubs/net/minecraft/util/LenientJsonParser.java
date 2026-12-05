package net.minecraft.util;

import com.google.gson.JsonElement;
import com.google.gson.JsonIOException;
import com.google.gson.JsonParser;
import com.google.gson.JsonSyntaxException;
import java.io.Reader;

public class LenientJsonParser {
	public static JsonElement parse(Reader reader) throws JsonIOException, JsonSyntaxException { throw new UnsupportedOperationException(); }
	public static JsonElement parse(String json) throws JsonSyntaxException { throw new UnsupportedOperationException(); }
}
