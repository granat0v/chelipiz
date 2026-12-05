package net.minecraft.world;

import com.mojang.datafixers.DataFixer;
import com.mojang.logging.LogUtils;
import net.minecraft.datafixer.DataFixTypes;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtHelper;
import net.minecraft.nbt.NbtIo;
import net.minecraft.nbt.NbtSizeTracker;
import net.minecraft.server.PlayerConfigEntry;
import net.minecraft.storage.NbtWriteView;
import net.minecraft.util.DateTimeFormatters;
import net.minecraft.util.ErrorReporter;
import net.minecraft.util.Util;
import net.minecraft.util.WorldSavePath;
import net.minecraft.world.level.storage.LevelStorage;
import org.slf4j.Logger;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.time.ZonedDateTime;
import java.util.Optional;

public class PlayerSaveHandler {
	private static Logger LOGGER;
	private File playerDataDir;
	protected DataFixer dataFixer;
	public PlayerSaveHandler(LevelStorage.Session session, DataFixer dataFixer) { throw new UnsupportedOperationException(); }
	public void savePlayerData(PlayerEntity player) { throw new UnsupportedOperationException(); }
	private void backupCorruptedPlayerData(PlayerConfigEntry playerConfigEntry, String extension) { throw new UnsupportedOperationException(); }
	private Optional<NbtCompound> loadPlayerData(PlayerConfigEntry playerConfigEntry, String extension) { throw new UnsupportedOperationException(); }
	public Optional<NbtCompound> loadPlayerData(PlayerConfigEntry playerConfigEntry) { throw new UnsupportedOperationException(); }
	public PlayerSaveHandler() {}
}
