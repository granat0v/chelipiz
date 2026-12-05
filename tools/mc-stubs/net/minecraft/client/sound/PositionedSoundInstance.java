package net.minecraft.client.sound;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.random.Random;

public class PositionedSoundInstance extends AbstractSoundInstance {
	public PositionedSoundInstance(SoundEvent sound, SoundCategory category, float volume, float pitch, Random random, BlockPos pos) { throw new UnsupportedOperationException(); }
	public static PositionedSoundInstance master(SoundEvent sound, float pitch) { throw new UnsupportedOperationException(); }
	public static PositionedSoundInstance master(RegistryEntry<SoundEvent> sound, float pitch) { throw new UnsupportedOperationException(); }
	public static PositionedSoundInstance master(SoundEvent sound, float pitch, float volume) { throw new UnsupportedOperationException(); }
	public static PositionedSoundInstance music(SoundEvent sound) { throw new UnsupportedOperationException(); }
	public static PositionedSoundInstance record(SoundEvent sound, Vec3d pos) { throw new UnsupportedOperationException(); }
	public static PositionedSoundInstance ambient(SoundEvent sound, float pitch, float volume) { throw new UnsupportedOperationException(); }
	public static PositionedSoundInstance ambient(SoundEvent sound) { throw new UnsupportedOperationException(); }
	public static PositionedSoundInstance ambient(SoundEvent sound, Random random, double x, double y, double z) { throw new UnsupportedOperationException(); }
	public PositionedSoundInstance(SoundEvent sound, SoundCategory category, float volume, float pitch, Random random, double x, double y, double z) { throw new UnsupportedOperationException(); }
	public PositionedSoundInstance(SoundEvent sound, SoundCategory category, float volume, float pitch, Random random, boolean repeat, int repeatDelay, SoundInstance.AttenuationType attenuationType, double x, double y, double z) { throw new UnsupportedOperationException(); }
	public PositionedSoundInstance(Identifier id, SoundCategory category, float volume, float pitch, Random random, boolean repeat, int repeatDelay, SoundInstance.AttenuationType attenuationType, double x, double y, double z, boolean relative) { throw new UnsupportedOperationException(); }
	public PositionedSoundInstance() {}
}
