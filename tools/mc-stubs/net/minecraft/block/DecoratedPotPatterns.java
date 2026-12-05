package net.minecraft.block;

import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import org.jspecify.annotations.Nullable;
import java.util.Map;

public class DecoratedPotPatterns {
	public static RegistryKey<DecoratedPotPattern> BLANK;
	public static RegistryKey<DecoratedPotPattern> ANGLER;
	public static RegistryKey<DecoratedPotPattern> ARCHER;
	public static RegistryKey<DecoratedPotPattern> ARMS_UP;
	public static RegistryKey<DecoratedPotPattern> BLADE;
	public static RegistryKey<DecoratedPotPattern> BREWER;
	public static RegistryKey<DecoratedPotPattern> BURN;
	public static RegistryKey<DecoratedPotPattern> DANGER;
	public static RegistryKey<DecoratedPotPattern> EXPLORER;
	public static RegistryKey<DecoratedPotPattern> FLOW;
	public static RegistryKey<DecoratedPotPattern> FRIEND;
	public static RegistryKey<DecoratedPotPattern> GUSTER;
	public static RegistryKey<DecoratedPotPattern> HEART;
	public static RegistryKey<DecoratedPotPattern> HEARTBREAK;
	public static RegistryKey<DecoratedPotPattern> HOWL;
	public static RegistryKey<DecoratedPotPattern> MINER;
	public static RegistryKey<DecoratedPotPattern> MOURNER;
	public static RegistryKey<DecoratedPotPattern> PLENTY;
	public static RegistryKey<DecoratedPotPattern> PRIZE;
	public static RegistryKey<DecoratedPotPattern> SCRAPE;
	public static RegistryKey<DecoratedPotPattern> SHEAF;
	public static RegistryKey<DecoratedPotPattern> SHELTER;
	public static RegistryKey<DecoratedPotPattern> SKULL;
	public static RegistryKey<DecoratedPotPattern> SNORT;
	private static Map<Item, RegistryKey<DecoratedPotPattern>> SHERD_TO_PATTERN;
	public static RegistryKey<DecoratedPotPattern> fromSherd(Item sherd) { throw new UnsupportedOperationException(); }
	private static RegistryKey<DecoratedPotPattern> of(String path) { throw new UnsupportedOperationException(); }
	public static DecoratedPotPattern registerAndGetDefault(Registry<DecoratedPotPattern> registry) { throw new UnsupportedOperationException(); }
	private static DecoratedPotPattern register(Registry<DecoratedPotPattern> registry, RegistryKey<DecoratedPotPattern> key, String id) { throw new UnsupportedOperationException(); }
}
