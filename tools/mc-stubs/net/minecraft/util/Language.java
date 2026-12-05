package net.minecraft.util;

import com.google.common.collect.ImmutableList;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.mojang.logging.LogUtils;
import net.minecraft.text.OrderedText;
import net.minecraft.text.StringVisitable;
import net.minecraft.text.Style;
import net.minecraft.text.TextVisitFactory;
import org.slf4j.Logger;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Optional;
import java.util.function.BiConsumer;
import java.util.regex.Pattern;

public abstract class Language {
	private static Logger LOGGER;
	private static Gson GSON;
	private static Pattern TOKEN_PATTERN;
	public static String DEFAULT_LANGUAGE;
	private static Language instance;
	private static Language create() { throw new UnsupportedOperationException(); }
	private static void load(BiConsumer<String, String> entryConsumer, String path) { throw new UnsupportedOperationException(); }
	public static void load(InputStream inputStream, BiConsumer<String, String> entryConsumer) { throw new UnsupportedOperationException(); }
	public static Language getInstance() { throw new UnsupportedOperationException(); }
	public static void setInstance(Language language) { throw new UnsupportedOperationException(); }
	public String get(String key) { throw new UnsupportedOperationException(); }
	public abstract String get(String key, String fallback);
	public abstract boolean hasTranslation(String key);
	public abstract boolean isRightToLeft();
	public abstract OrderedText reorder(StringVisitable text);
	public List<OrderedText> reorder(List<StringVisitable> texts) { throw new UnsupportedOperationException(); }
}
