package net.minecraft.sound;

import net.minecraft.registry.entry.RegistryEntry;

public class MusicType {
	private static int MENU_MIN_DELAY;
	private static int MENU_MAX_DELAY;
	private static int GAME_MIN_DELAY;
	private static int GAME_MAX_DELAY;
	private static int END_MIN_DELAY;
	public static MusicSound MENU;
	public static MusicSound CREATIVE;
	public static MusicSound CREDITS;
	public static MusicSound DRAGON;
	public static MusicSound END;
	public static MusicSound UNDERWATER;
	public static MusicSound GAME;
	public static MusicSound createIngameMusic(RegistryEntry<SoundEvent> sound) { throw new UnsupportedOperationException(); }
}
