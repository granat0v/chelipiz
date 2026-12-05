package net.minecraft.block.enums;

import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.StringIdentifiable;

public enum NoteBlockInstrument implements StringIdentifiable {
	HARP, BASEDRUM, SNARE, HAT, BASS, FLUTE, BELL, GUITAR, CHIME, XYLOPHONE, IRON_XYLOPHONE, COW_BELL, DIDGERIDOO, BIT, BANJO, PLING, ZOMBIE, SKELETON, CREEPER, DRAGON, WITHER_SKELETON, PIGLIN, CUSTOM_HEAD;
	NoteBlockInstrument() {}
	private String name;
	private RegistryEntry<SoundEvent> sound;
	private NoteBlockInstrument.Type type;
	NoteBlockInstrument(String name, RegistryEntry<SoundEvent> sound, NoteBlockInstrument.Type type) { throw new UnsupportedOperationException(); }
	public String asString() { throw new UnsupportedOperationException(); }
	public RegistryEntry<SoundEvent> getSound() { throw new UnsupportedOperationException(); }
	public boolean canBePitched() { throw new UnsupportedOperationException(); }
	public boolean hasCustomSound() { throw new UnsupportedOperationException(); }
	public boolean isNotBaseBlock() { throw new UnsupportedOperationException(); }
	enum Type {
		BASE_BLOCK, MOB_HEAD, CUSTOM;
	}
}
