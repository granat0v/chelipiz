package net.minecraft.client.resource.language;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.util.Language;
import java.util.IllegalFormatException;
import java.util.Locale;

public class I18n {
	private static Language language;
	public I18n() { throw new UnsupportedOperationException(); }
	static void setLanguage(Language language) { throw new UnsupportedOperationException(); }
	public static String translate(String key, Object... args) { throw new UnsupportedOperationException(); }
	public static boolean hasTranslation(String key) { throw new UnsupportedOperationException(); }
}
