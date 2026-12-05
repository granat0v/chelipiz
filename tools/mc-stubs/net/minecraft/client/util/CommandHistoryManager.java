package net.minecraft.client.util;

import com.mojang.logging.LogUtils;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.util.collection.ArrayListDeque;
import org.slf4j.Logger;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Collection;

public class CommandHistoryManager {
	private static Logger LOGGER;
	private static int MAX_HISTORY_SIZE;
	private static String HISTORY_FILENAME;
	private Path historyFilePath;
	private ArrayListDeque<String> history;
	public CommandHistoryManager(Path directoryPath) { throw new UnsupportedOperationException(); }
	public void add(String command) { throw new UnsupportedOperationException(); }
	private void write() { throw new UnsupportedOperationException(); }
	public Collection<String> getHistory() { throw new UnsupportedOperationException(); }
	public CommandHistoryManager() {}
}
