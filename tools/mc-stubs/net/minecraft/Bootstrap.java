package net.minecraft;

import com.mojang.logging.LogUtils;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.ComposterBlock;
import net.minecraft.block.FireBlock;
import net.minecraft.block.cauldron.CauldronBehavior;
import net.minecraft.block.dispenser.DispenserBehavior;
import net.minecraft.command.EntitySelectorOptions;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.attribute.DefaultAttributeRegistry;
import net.minecraft.entity.attribute.EntityAttribute;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.resource.featuretoggle.FeatureFlags;
import net.minecraft.server.command.CommandManager;
import net.minecraft.util.Language;
import net.minecraft.util.annotation.SuppressLinter;
import net.minecraft.util.logging.DebugLoggerPrintStream;
import net.minecraft.util.logging.LoggerPrintStream;
import net.minecraft.world.rule.GameRule;
import net.minecraft.world.rule.GameRuleVisitor;
import net.minecraft.world.rule.GameRules;
import org.slf4j.Logger;
import java.io.PrintStream;
import java.time.Duration;
import java.time.Instant;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.Function;
import java.util.function.Supplier;

public class Bootstrap {
	public static PrintStream SYSOUT;
	public static AtomicLong LOAD_TIME;
	private static boolean initialized;
	private static Logger LOGGER;
	public static void initialize() { throw new UnsupportedOperationException(); }
	private static <T>void collectMissingTranslations(Iterable<T> registry, Function<T, String> keyExtractor, Set<String> translationKeys) { throw new UnsupportedOperationException(); }
	private static void collectMissingGameRuleTranslations(Set<String> translations) { throw new UnsupportedOperationException(); }
	public static Set<String> getMissingTranslations() { throw new UnsupportedOperationException(); }
	public static void ensureBootstrapped(Supplier<String> callerGetter) { throw new UnsupportedOperationException(); }
	private static RuntimeException createNotBootstrappedException(Supplier<String> callerGetter) { throw new UnsupportedOperationException(); }
	public static void logMissing() { throw new UnsupportedOperationException(); }
	private static void setOutputStreams() { throw new UnsupportedOperationException(); }
	public static void println(String str) { throw new UnsupportedOperationException(); }
}
