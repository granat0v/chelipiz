package net.minecraft.util;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.Lists;
import com.google.common.io.Files;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.mojang.authlib.GameProfileRepository;
import com.mojang.logging.LogUtils;
import net.minecraft.server.PlayerConfigEntry;
import org.slf4j.Logger;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.TimeZone;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Stream;

public class UserCache implements NameToIdCache {
	private static Logger LOGGER;
	private static int MAX_SAVED_ENTRIES;
	private static int EXPIRY_MONTHS;
	private boolean offlineMode;
	private Map<String, Entry> byName;
	private Map<UUID, Entry> byUuid;
	private GameProfileRepository profileRepository;
	private Gson gson;
	private java.io.File cacheFile;
	private AtomicLong accessCount;
	public UserCache(GameProfileRepository profileRepository, java.io.File cacheFile) { throw new UnsupportedOperationException(); }
	private void add(Entry entry) { throw new UnsupportedOperationException(); }
	private Optional<PlayerConfigEntry> findProfileByName(GameProfileRepository repository, String name) { throw new UnsupportedOperationException(); }
	private Optional<PlayerConfigEntry> getOfflinePlayerProfile(String name) { throw new UnsupportedOperationException(); }
	public void setOfflineMode(boolean offlineMode) { throw new UnsupportedOperationException(); }
	public void add(PlayerConfigEntry player) { throw new UnsupportedOperationException(); }
	private Entry addToCache(PlayerConfigEntry player) { throw new UnsupportedOperationException(); }
	private long incrementAndGetAccessCount() { throw new UnsupportedOperationException(); }
	public Optional<PlayerConfigEntry> findByName(String name) { throw new UnsupportedOperationException(); }
	public Optional<PlayerConfigEntry> getByUuid(UUID uuid) { throw new UnsupportedOperationException(); }
	private static DateFormat getDateFormat() { throw new UnsupportedOperationException(); }
	private List<Entry> load() { throw new UnsupportedOperationException(); }
	public void save() { throw new UnsupportedOperationException(); }
	private Stream<Entry> getLastAccessedEntries(int limit) { throw new UnsupportedOperationException(); }
	private static JsonElement entryToJson(Entry entry, DateFormat dateFormat) { throw new UnsupportedOperationException(); }
	private static Optional<Entry> entryFromJson(JsonElement json, DateFormat dateFormat) { throw new UnsupportedOperationException(); }
	static class Entry {
		private PlayerConfigEntry player;
		public Date expirationDate;
		private long lastAccessed;
		public Entry(PlayerConfigEntry player, Date expirationDate) { throw new UnsupportedOperationException(); }
		public PlayerConfigEntry getPlayer() { throw new UnsupportedOperationException(); }
		public Date getExpirationDate() { throw new UnsupportedOperationException(); }
		public void setLastAccessed(long lastAccessed) { throw new UnsupportedOperationException(); }
		public long getLastAccessed() { throw new UnsupportedOperationException(); }
		public Entry() {}
	}
	public UserCache() {}
}
