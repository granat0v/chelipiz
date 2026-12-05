package net.minecraft.server;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.io.Files;
import com.google.gson.*;
import com.mojang.logging.LogUtils;
import net.minecraft.server.dedicated.management.listener.ManagementListener;
import net.minecraft.util.JsonHelper;
import net.minecraft.util.Util;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public abstract class ServerConfigList<K, V> {
	private static Logger LOGGER;
	private static Gson GSON;
	private File file;
	private Map<String, V> map;
	protected ManagementListener managementListener;
	public ServerConfigList(File file, ManagementListener managementListener) { throw new UnsupportedOperationException(); }
	public File getFile() { throw new UnsupportedOperationException(); }
	public boolean add(V entry) { throw new UnsupportedOperationException(); }
	public V get(K key) { throw new UnsupportedOperationException(); }
	public boolean remove(K key) { throw new UnsupportedOperationException(); }
	public boolean remove(ServerConfigEntry<K> entry) { throw new UnsupportedOperationException(); }
	public void clear() { throw new UnsupportedOperationException(); }
	public String[] getNames() { throw new UnsupportedOperationException(); }
	public boolean isEmpty() { throw new UnsupportedOperationException(); }
	protected String toString(K profile) { throw new UnsupportedOperationException(); }
	protected boolean contains(K object) { throw new UnsupportedOperationException(); }
	private void removeInvalidEntries() { throw new UnsupportedOperationException(); }
	protected abstract ServerConfigEntry<K> fromJson(JsonObject json);
	public Collection<V> values() { throw new UnsupportedOperationException(); }
	public void save() throws IOException { throw new UnsupportedOperationException(); }
	public void load() throws IOException { throw new UnsupportedOperationException(); }
	public ServerConfigList() {}
}
