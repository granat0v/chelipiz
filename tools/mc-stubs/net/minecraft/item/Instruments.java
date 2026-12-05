package net.minecraft.item;

import net.minecraft.registry.Registerable;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;

public interface Instruments {
	public static final int GOAT_HORN_RANGE = 0;
	public static final float GOAT_HORN_USE_DURATION = 0f;
	public static final RegistryKey<Instrument> PONDER_GOAT_HORN = null;
	public static final RegistryKey<Instrument> SING_GOAT_HORN = null;
	public static final RegistryKey<Instrument> SEEK_GOAT_HORN = null;
	public static final RegistryKey<Instrument> FEEL_GOAT_HORN = null;
	public static final RegistryKey<Instrument> ADMIRE_GOAT_HORN = null;
	public static final RegistryKey<Instrument> CALL_GOAT_HORN = null;
	public static final RegistryKey<Instrument> YEARN_GOAT_HORN = null;
	public static final RegistryKey<Instrument> DREAM_GOAT_HORN = null;
	private static RegistryKey<Instrument> of(String id) { throw new UnsupportedOperationException(); }
	static void bootstrap(Registerable<Instrument> registry) { throw new UnsupportedOperationException(); }
	static void register(Registerable<Instrument> registry, RegistryKey<Instrument> key, RegistryEntry<SoundEvent> sound, float useDuration, float range) { throw new UnsupportedOperationException(); }
}
