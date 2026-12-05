package net.minecraft.entity.passive;

import net.minecraft.registry.DynamicRegistryManager;
import net.minecraft.registry.Registerable;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.random.Random;

public class WolfSoundVariants {
	public static RegistryKey<WolfSoundVariant> CLASSIC;
	public static RegistryKey<WolfSoundVariant> PUGLIN;
	public static RegistryKey<WolfSoundVariant> SAD;
	public static RegistryKey<WolfSoundVariant> ANGRY;
	public static RegistryKey<WolfSoundVariant> GRUMPY;
	public static RegistryKey<WolfSoundVariant> BIG;
	public static RegistryKey<WolfSoundVariant> CUTE;
	private static RegistryKey<WolfSoundVariant> of(WolfSoundVariants.Type type) { throw new UnsupportedOperationException(); }
	public static void bootstrap(Registerable<WolfSoundVariant> registry) { throw new UnsupportedOperationException(); }
	private static void register(Registerable<WolfSoundVariant> registry, RegistryKey<WolfSoundVariant> key, WolfSoundVariants.Type type) { throw new UnsupportedOperationException(); }
	public static RegistryEntry<WolfSoundVariant> select(DynamicRegistryManager registries, Random random) { throw new UnsupportedOperationException(); }
	public enum Type {
		CLASSIC, PUGLIN, SAD, ANGRY, GRUMPY, BIG, CUTE;
		Type() {}
		private String id;
		private String suffix;
		Type(String id, String suffix) { throw new UnsupportedOperationException(); }
		public String getId() { throw new UnsupportedOperationException(); }
		public String getSoundEventSuffix() { throw new UnsupportedOperationException(); }
	}
}
