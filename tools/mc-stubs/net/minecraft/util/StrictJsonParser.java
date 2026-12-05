package net.minecraft.util;

import com.google.gson.JsonElement;
import com.google.gson.JsonIOException;
import com.google.gson.JsonParser;
import com.google.gson.JsonSyntaxException;
import com.google.gson.Strictness;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.MalformedJsonException;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;

public class StrictJsonParser {
	public static JsonElement parse(Reader reader) throws JsonIOException, JsonSyntaxException { throw new UnsupportedOperationException(); }
	public static JsonElement parse(String json) throws JsonSyntaxException { throw new UnsupportedOperationException(); }
}
