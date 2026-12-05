package net.minecraft.client.resource.language;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Maps;
import com.mojang.logging.LogUtils;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.resource.metadata.LanguageResourceMetadata;
import net.minecraft.resource.ResourceManager;
import net.minecraft.resource.ResourcePack;
import net.minecraft.resource.SynchronousResourceReloader;
import net.minecraft.util.Language;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.io.IOException;
import java.util.*;
import java.util.function.Consumer;
import java.util.stream.Stream;

public class LanguageManager implements SynchronousResourceReloader {
	private static Logger LOGGER;
	private static LanguageDefinition ENGLISH_US;
	private Map<String, LanguageDefinition> languageDefs;
	private String currentLanguageCode;
	private Consumer<TranslationStorage> reloadCallback;
	public LanguageManager(String languageCode, Consumer<TranslationStorage> reloadCallback) { throw new UnsupportedOperationException(); }
	private static Map<String, LanguageDefinition> loadAvailableLanguages(Stream<ResourcePack> packs) { throw new UnsupportedOperationException(); }
	public void reload(ResourceManager manager) { throw new UnsupportedOperationException(); }
	public void setLanguage(String languageCode) { throw new UnsupportedOperationException(); }
	public String getLanguage() { throw new UnsupportedOperationException(); }
	public SortedMap<String, LanguageDefinition> getAllLanguages() { throw new UnsupportedOperationException(); }
	public LanguageDefinition getLanguage(String code) { throw new UnsupportedOperationException(); }
	public LanguageManager() {}
}
