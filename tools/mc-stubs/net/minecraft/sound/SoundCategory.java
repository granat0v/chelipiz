package net.minecraft.sound;

public enum SoundCategory {
	MASTER, MUSIC, RECORDS, WEATHER, BLOCKS, HOSTILE, NEUTRAL, PLAYERS, AMBIENT, VOICE, UI;
	SoundCategory() {}
	private String name;
	SoundCategory(String name) { throw new UnsupportedOperationException(); }
	public String getName() { throw new UnsupportedOperationException(); }
}
