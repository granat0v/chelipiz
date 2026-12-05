package net.minecraft.test;

import com.mojang.logging.LogUtils;
import joptsimple.OptionParser;
import joptsimple.OptionSet;
import joptsimple.OptionSpec;
import net.minecraft.Bootstrap;
import net.minecraft.resource.ResourcePackManager;
import net.minecraft.resource.VanillaDataPackProvider;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.Util;
import net.minecraft.util.annotation.SuppressLinter;
import net.minecraft.world.level.storage.LevelStorage;
import org.apache.commons.io.FileUtils;
import org.slf4j.Logger;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.stream.Stream;

public class TestBootstrap {
	private static Logger LOGGER;
	private static String DEFAULT_UNIVERSE;
	private static String DEFAULT_WORLD;
	private static OptionParser PARSER;
	private static OptionSpec<String> UNIVERSE;
	private static OptionSpec<File> REPORT;
	private static OptionSpec<String> TESTS;
	private static OptionSpec<Boolean> VERIFY;
	private static OptionSpec<String> PACKS;
	private static OptionSpec<Void> HELP;
	public static void run(String[] args, Consumer<String> universeCallback) throws Exception { throw new UnsupportedOperationException(); }
	private static Optional<String> getOption(OptionSet options, OptionSpec<String> option) { throw new UnsupportedOperationException(); }
	private static void empty(String path) throws IOException { throw new UnsupportedOperationException(); }
	private static void copyPacks(String universe, String packDir) throws IOException { throw new UnsupportedOperationException(); }
}
