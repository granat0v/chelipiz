package net.minecraft.util;

import com.google.gson.JsonElement;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.Codec;
import com.mojang.serialization.JsonOps;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import org.slf4j.Logger;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;

public record DeprecatedLanguageData(List<String> removed, Map<String, String> renamed) {
	private static Logger LOGGER;
	private static String DEPRECATED_LANG_PATH;
	public static DeprecatedLanguageData NONE;
	public static Codec<DeprecatedLanguageData> CODEC;
	public static DeprecatedLanguageData fromInputStream(InputStream stream) { throw new UnsupportedOperationException(); }
	public static DeprecatedLanguageData fromPath(String path) { throw new UnsupportedOperationException(); }
	public static DeprecatedLanguageData create() { throw new UnsupportedOperationException(); }
	public void apply(Map<String, String> translations) { throw new UnsupportedOperationException(); }
}
