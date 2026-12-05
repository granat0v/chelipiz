package net.minecraft.block.jukebox;

import net.minecraft.registry.Registerable;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;

public interface JukeboxSongs {
	public static final RegistryKey<JukeboxSong> THIRTEEN = null;
	public static final RegistryKey<JukeboxSong> CAT = null;
	public static final RegistryKey<JukeboxSong> BLOCKS = null;
	public static final RegistryKey<JukeboxSong> CHIRP = null;
	public static final RegistryKey<JukeboxSong> FAR = null;
	public static final RegistryKey<JukeboxSong> MALL = null;
	public static final RegistryKey<JukeboxSong> MELLOHI = null;
	public static final RegistryKey<JukeboxSong> STAL = null;
	public static final RegistryKey<JukeboxSong> STRAD = null;
	public static final RegistryKey<JukeboxSong> WARD = null;
	public static final RegistryKey<JukeboxSong> ELEVEN = null;
	public static final RegistryKey<JukeboxSong> WAIT = null;
	public static final RegistryKey<JukeboxSong> PIGSTEP = null;
	public static final RegistryKey<JukeboxSong> OTHERSIDE = null;
	public static final RegistryKey<JukeboxSong> FIVE = null;
	public static final RegistryKey<JukeboxSong> RELIC = null;
	public static final RegistryKey<JukeboxSong> PRECIPICE = null;
	public static final RegistryKey<JukeboxSong> CREATOR = null;
	public static final RegistryKey<JukeboxSong> CREATOR_MUSIC_BOX = null;
	public static final RegistryKey<JukeboxSong> TEARS = null;
	public static final RegistryKey<JukeboxSong> LAVA_CHICKEN = null;
	private static RegistryKey<JukeboxSong> of(String id) { throw new UnsupportedOperationException(); }
	private static void register(Registerable<JukeboxSong> registry, RegistryKey<JukeboxSong> key, RegistryEntry.Reference<SoundEvent> soundEvent, int lengthInSeconds, int comparatorOutput) { throw new UnsupportedOperationException(); }
	static void bootstrap(Registerable<JukeboxSong> registry) { throw new UnsupportedOperationException(); }
}
