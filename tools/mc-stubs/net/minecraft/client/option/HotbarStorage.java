package net.minecraft.client.option;

import com.mojang.datafixers.DataFixer;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.DataResult;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.datafixer.DataFixTypes;
import net.minecraft.nbt.*;
import org.slf4j.Logger;
import java.nio.file.Path;

public class HotbarStorage {
	private static Logger LOGGER;
	public static int STORAGE_ENTRY_COUNT;
	private Path file;
	private DataFixer dataFixer;
	private HotbarStorageEntry[] entries;
	private boolean loaded;
	public HotbarStorage(Path directory, DataFixer dataFixer) { throw new UnsupportedOperationException(); }
	private void load() { throw new UnsupportedOperationException(); }
	public void save() { throw new UnsupportedOperationException(); }
	public HotbarStorageEntry getSavedHotbar(int i) { throw new UnsupportedOperationException(); }
	public HotbarStorage() {}
}
