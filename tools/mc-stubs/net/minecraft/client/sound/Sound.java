package net.minecraft.client.sound;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.resource.ResourceFinder;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.floatprovider.FloatSupplier;
import net.minecraft.util.math.random.Random;
import org.jspecify.annotations.Nullable;

public class Sound implements SoundContainer<Sound> {
	public static ResourceFinder FINDER;
	private Identifier id;
	private FloatSupplier volume;
	private FloatSupplier pitch;
	private int weight;
	private Sound.RegistrationType registrationType;
	private boolean stream;
	private boolean preload;
	private int attenuation;
	public Sound(Identifier id, FloatSupplier volume, FloatSupplier pitch, int weight, Sound.RegistrationType registrationType, boolean stream, boolean preload, int attenuation) { throw new UnsupportedOperationException(); }
	public Identifier getIdentifier() { throw new UnsupportedOperationException(); }
	public Identifier getLocation() { throw new UnsupportedOperationException(); }
	public FloatSupplier getVolume() { throw new UnsupportedOperationException(); }
	public FloatSupplier getPitch() { throw new UnsupportedOperationException(); }
	public int getWeight() { throw new UnsupportedOperationException(); }
	public Sound getSound(Random random) { throw new UnsupportedOperationException(); }
	public void preload(SoundSystem soundSystem) { throw new UnsupportedOperationException(); }
	public Sound.RegistrationType getRegistrationType() { throw new UnsupportedOperationException(); }
	public boolean isStreamed() { throw new UnsupportedOperationException(); }
	public boolean isPreloaded() { throw new UnsupportedOperationException(); }
	public int getAttenuation() { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public enum RegistrationType {
		FILE, SOUND_EVENT;
		RegistrationType() {}
		private String name;
		RegistrationType(String name) { throw new UnsupportedOperationException(); }
		public static Sound.RegistrationType getByName(String name) { throw new UnsupportedOperationException(); }
	}
	public Sound() {}
}
