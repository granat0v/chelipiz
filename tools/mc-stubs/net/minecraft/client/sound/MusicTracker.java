package net.minecraft.client.sound;

import com.mojang.serialization.Codec;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.sound.MusicSound;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.text.Text;
import net.minecraft.util.StringIdentifiable;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.random.Random;
import org.jspecify.annotations.Nullable;

public class MusicTracker {
	private static int DEFAULT_TIME_UNTIL_NEXT_SONG;
	private Random random;
	private MinecraftClient client;
	private SoundInstance current;
	private MusicTracker.MusicFrequency musicFrequency;
	private float volume;
	private int timeUntilNextSong;
	private boolean shownToast;
	public MusicTracker(MinecraftClient client) { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	private static boolean shouldReplaceCurrentMusic(MusicSound musicSound, SoundInstance soundInstance) { throw new UnsupportedOperationException(); }
	public void play(MusicSound musicSound) { throw new UnsupportedOperationException(); }
	public void tryShowToast() { throw new UnsupportedOperationException(); }
	public void stop(MusicSound type) { throw new UnsupportedOperationException(); }
	public void stop() { throw new UnsupportedOperationException(); }
	private boolean canFadeTowardsVolume(float volume) { throw new UnsupportedOperationException(); }
	public boolean isPlayingType(MusicSound type) { throw new UnsupportedOperationException(); }
	public String getCurrentMusicTranslationKey() { throw new UnsupportedOperationException(); }
	public void setMusicFrequency(MusicTracker.MusicFrequency musicFrequency) { throw new UnsupportedOperationException(); }
	public static enum MusicFrequency implements StringIdentifiable {
		DEFAULT, FREQUENT, CONSTANT;
		MusicFrequency() {}
		public static Codec<MusicTracker.MusicFrequency> CODEC;
		private String name;
		private int delayBetweenTracks;
		private Text text;
		MusicFrequency(String name, String translationKey, int minutesBetweenTracks) { throw new UnsupportedOperationException(); }
		int getDelayBeforePlaying(MusicSound music, Random random) { throw new UnsupportedOperationException(); }
		public Text getText() { throw new UnsupportedOperationException(); }
		public String asString() { throw new UnsupportedOperationException(); }
	}
	public MusicTracker() {}
}
