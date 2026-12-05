package net.minecraft.util;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonPrimitive;
import com.google.gson.JsonSyntaxException;
import com.google.gson.Strictness;
import com.google.gson.internal.Streams;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.entry.RegistryEntry;
import org.apache.commons.lang3.StringUtils;
import org.jetbrains.annotations.Contract;
import org.jspecify.annotations.Nullable;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.io.StringWriter;
import java.io.UncheckedIOException;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.Map.Entry;

public class JsonHelper {
	private static Gson GSON;
	public static boolean hasString(JsonObject object, String element) { throw new UnsupportedOperationException(); }
	public static boolean isString(JsonElement element) { throw new UnsupportedOperationException(); }
	public static boolean hasNumber(JsonObject object, String element) { throw new UnsupportedOperationException(); }
	public static boolean isNumber(JsonElement element) { throw new UnsupportedOperationException(); }
	public static boolean hasBoolean(JsonObject object, String element) { throw new UnsupportedOperationException(); }
	public static boolean isBoolean(JsonElement object) { throw new UnsupportedOperationException(); }
	public static boolean hasArray(JsonObject object, String element) { throw new UnsupportedOperationException(); }
	public static boolean hasJsonObject(JsonObject object, String element) { throw new UnsupportedOperationException(); }
	public static boolean hasPrimitive(JsonObject object, String element) { throw new UnsupportedOperationException(); }
	public static boolean hasElement(JsonObject object, String element) { throw new UnsupportedOperationException(); }
	public static JsonElement getElement(JsonObject object, String name) { throw new UnsupportedOperationException(); }
	public static String asString(JsonElement element, String name) { throw new UnsupportedOperationException(); }
	public static String getString(JsonObject object, String element) { throw new UnsupportedOperationException(); }
	public static String getString(JsonObject object, String element, String defaultStr) { throw new UnsupportedOperationException(); }
	public static RegistryEntry<Item> asItem(JsonElement element, String name) { throw new UnsupportedOperationException(); }
	public static RegistryEntry<Item> getItem(JsonObject object, String key) { throw new UnsupportedOperationException(); }
	public static RegistryEntry<Item> getItem(JsonObject object, String key, RegistryEntry<Item> defaultValue) { throw new UnsupportedOperationException(); }
	public static boolean asBoolean(JsonElement element, String name) { throw new UnsupportedOperationException(); }
	public static boolean getBoolean(JsonObject object, String element) { throw new UnsupportedOperationException(); }
	public static boolean getBoolean(JsonObject object, String element, boolean defaultBoolean) { throw new UnsupportedOperationException(); }
	public static double asDouble(JsonElement object, String name) { throw new UnsupportedOperationException(); }
	public static double getDouble(JsonObject object, String element) { throw new UnsupportedOperationException(); }
	public static double getDouble(JsonObject object, String element, double defaultDouble) { throw new UnsupportedOperationException(); }
	public static float asFloat(JsonElement element, String name) { throw new UnsupportedOperationException(); }
	public static float getFloat(JsonObject object, String element) { throw new UnsupportedOperationException(); }
	public static float getFloat(JsonObject object, String element, float defaultFloat) { throw new UnsupportedOperationException(); }
	public static long asLong(JsonElement element, String name) { throw new UnsupportedOperationException(); }
	public static long getLong(JsonObject object, String name) { throw new UnsupportedOperationException(); }
	public static long getLong(JsonObject object, String element, long defaultLong) { throw new UnsupportedOperationException(); }
	public static int asInt(JsonElement element, String name) { throw new UnsupportedOperationException(); }
	public static int getInt(JsonObject object, String element) { throw new UnsupportedOperationException(); }
	public static int getInt(JsonObject object, String element, int defaultInt) { throw new UnsupportedOperationException(); }
	public static byte asByte(JsonElement element, String name) { throw new UnsupportedOperationException(); }
	public static byte getByte(JsonObject object, String element) { throw new UnsupportedOperationException(); }
	public static byte getByte(JsonObject object, String element, byte defaultByte) { throw new UnsupportedOperationException(); }
	public static char asChar(JsonElement element, String name) { throw new UnsupportedOperationException(); }
	public static char getChar(JsonObject object, String element) { throw new UnsupportedOperationException(); }
	public static char getChar(JsonObject object, String element, char defaultChar) { throw new UnsupportedOperationException(); }
	public static BigDecimal asBigDecimal(JsonElement element, String name) { throw new UnsupportedOperationException(); }
	public static BigDecimal getBigDecimal(JsonObject object, String element) { throw new UnsupportedOperationException(); }
	public static BigDecimal getBigDecimal(JsonObject object, String element, BigDecimal defaultBigDecimal) { throw new UnsupportedOperationException(); }
	public static BigInteger asBigInteger(JsonElement element, String name) { throw new UnsupportedOperationException(); }
	public static BigInteger getBigInteger(JsonObject object, String element) { throw new UnsupportedOperationException(); }
	public static BigInteger getBigInteger(JsonObject object, String element, BigInteger defaultBigInteger) { throw new UnsupportedOperationException(); }
	public static short asShort(JsonElement element, String name) { throw new UnsupportedOperationException(); }
	public static short getShort(JsonObject object, String element) { throw new UnsupportedOperationException(); }
	public static short getShort(JsonObject object, String element, short defaultShort) { throw new UnsupportedOperationException(); }
	public static JsonObject asObject(JsonElement element, String name) { throw new UnsupportedOperationException(); }
	public static JsonObject getObject(JsonObject object, String element) { throw new UnsupportedOperationException(); }
	public static JsonObject getObject(JsonObject object, String element, JsonObject defaultObject) { throw new UnsupportedOperationException(); }
	public static JsonArray asArray(JsonElement element, String name) { throw new UnsupportedOperationException(); }
	public static JsonArray getArray(JsonObject object, String element) { throw new UnsupportedOperationException(); }
	public static JsonArray getArray(JsonObject object, String name, JsonArray defaultArray) { throw new UnsupportedOperationException(); }
	public static <T>T deserialize(JsonElement element, String name, JsonDeserializationContext context, Class<? extends T> type) { throw new UnsupportedOperationException(); }
	public static <T>T deserialize(JsonObject object, String element, JsonDeserializationContext context, Class<? extends T> type) { throw new UnsupportedOperationException(); }
	public static <T>T deserialize(JsonObject object, String element, T defaultValue, JsonDeserializationContext context, Class<? extends T> type) { throw new UnsupportedOperationException(); }
	public static String getType(JsonElement element) { throw new UnsupportedOperationException(); }
	public static <T>T deserialize(Gson gson, Reader reader, Class<T> type) { throw new UnsupportedOperationException(); }
	public static <T>T deserializeNullable(Gson gson, Reader reader, TypeToken<T> typeToken) { throw new UnsupportedOperationException(); }
	public static <T>T deserialize(Gson gson, Reader reader, TypeToken<T> typeToken) { throw new UnsupportedOperationException(); }
	public static <T>T deserialize(Gson gson, String content, TypeToken<T> typeToken) { throw new UnsupportedOperationException(); }
	public static <T>T deserialize(Gson gson, String content, Class<T> type) { throw new UnsupportedOperationException(); }
	public static JsonObject deserialize(String content) { throw new UnsupportedOperationException(); }
	public static JsonObject deserialize(Reader reader) { throw new UnsupportedOperationException(); }
	public static JsonArray deserializeArray(String content) { throw new UnsupportedOperationException(); }
	public static JsonArray deserializeArray(Reader reader) { throw new UnsupportedOperationException(); }
	public static String toSortedString(JsonElement json) { throw new UnsupportedOperationException(); }
	public static void writeSorted(JsonWriter writer, JsonElement json, Comparator<String> comparator) throws IOException { throw new UnsupportedOperationException(); }
	private static Collection<Entry<String, JsonElement>> sort(Collection<Entry<String, JsonElement>> entries, Comparator<String> comparator) { throw new UnsupportedOperationException(); }
	public static boolean isTooLarge(JsonElement json, int maxLength) { throw new UnsupportedOperationException(); }
	static class CharacterCounter implements Appendable {
		private int length;
		private int maxLength;
		public CharacterCounter(int maxLength) { throw new UnsupportedOperationException(); }
		private Appendable addCharacters(int count) { throw new UnsupportedOperationException(); }
		public Appendable append(CharSequence charSequence) { throw new UnsupportedOperationException(); }
		public Appendable append(CharSequence charSequence, int from, int to) { throw new UnsupportedOperationException(); }
		public Appendable append(char c) { throw new UnsupportedOperationException(); }
		public CharacterCounter() {}
	}
}
