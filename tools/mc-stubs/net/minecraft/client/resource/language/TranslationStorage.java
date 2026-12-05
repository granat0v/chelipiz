package net.minecraft.client.resource.language;

import com.mojang.logging.LogUtils;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.resource.Resource;
import net.minecraft.resource.ResourceManager;
import net.minecraft.text.OrderedText;
import net.minecraft.text.StringVisitable;
import net.minecraft.util.DeprecatedLanguageData;
import net.minecraft.util.Identifier;
import net.minecraft.util.Language;
import org.slf4j.Logger;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public class TranslationStorage extends Language {
	private static Logger LOGGER;
	private Map<String, String> translations;
	private boolean rightToLeft;
	public TranslationStorage(Map<String, String> translations, boolean rightToLeft) { throw new UnsupportedOperationException(); }
	public static TranslationStorage load(ResourceManager resourceManager, List<String> definitions, boolean rightToLeft) { throw new UnsupportedOperationException(); }
	private static void load(String langCode, List<Resource> resourceRefs, Map<String, String> translations) { throw new UnsupportedOperationException(); }
	public String get(String key, String fallback) { throw new UnsupportedOperationException(); }
	public boolean hasTranslation(String key) { throw new UnsupportedOperationException(); }
	public boolean isRightToLeft() { throw new UnsupportedOperationException(); }
	public OrderedText reorder(StringVisitable text) { throw new UnsupportedOperationException(); }
	public TranslationStorage() {}
}
