package net.minecraft.data;

import com.google.common.base.Stopwatch;
import com.mojang.logging.LogUtils;
import net.minecraft.Bootstrap;
import net.minecraft.GameVersion;
import org.slf4j.Logger;
import java.io.IOException;
import java.nio.file.Path;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;

public class DataGenerator {
	private static Logger LOGGER;
	private Path outputPath;
	private DataOutput output;
	private GameVersion gameVersion;
	private boolean ignoreCache;
	public Set<String> providerNames;
	public Map<String, DataProvider> runningProviders;
	public DataGenerator(Path outputPath, GameVersion gameVersion, boolean ignoreCache) { throw new UnsupportedOperationException(); }
	public void run() throws IOException { throw new UnsupportedOperationException(); }
	public Pack createVanillaPack(boolean shouldRun) { throw new UnsupportedOperationException(); }
	public Pack createVanillaSubPack(boolean shouldRun, String packName) { throw new UnsupportedOperationException(); }
	public class Pack {
		private boolean shouldRun;
		private String packName;
		private DataOutput output;
		public Pack(boolean shouldRun, String packName, DataOutput output) { throw new UnsupportedOperationException(); }
		public <T extends DataProvider>T addProvider(DataProvider.Factory<T> factory) { throw new UnsupportedOperationException(); }
		public Pack() {}
	}
	public DataGenerator() {}
}
