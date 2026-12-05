package net.minecraft.client.sound;

import it.unimi.dsi.fastutil.objects.Object2ObjectArrayMap;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.util.ClientPlayerTickable;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.sound.BiomeAdditionsSound;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.LightType;
import net.minecraft.world.World;
import net.minecraft.world.attribute.AmbientSounds;
import net.minecraft.world.attribute.EnvironmentAttributes;
import net.minecraft.world.attribute.WorldEnvironmentAttributeAccess;
import org.jspecify.annotations.Nullable;
import java.util.Objects;

public class BiomeEffectSoundPlayer implements ClientPlayerTickable {
	private static int MAX_STRENGTH;
	private static float MOOD_INCREMENT_PER_TICK;
	private ClientPlayerEntity player;
	private SoundManager soundManager;
	private Random random;
	private Object2ObjectArrayMap<RegistryEntry<SoundEvent>, BiomeEffectSoundPlayer.MusicLoop> soundLoops;
	private float moodPercentage;
	private RegistryEntry<SoundEvent> currentLoopSound;
	public BiomeEffectSoundPlayer(ClientPlayerEntity player, SoundManager soundManager) { throw new UnsupportedOperationException(); }
	public float getMoodPercentage() { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public static class MusicLoop extends MovingSoundInstance {
		private int delta;
		private int strength;
		public MusicLoop(SoundEvent sound) { throw new UnsupportedOperationException(); }
		public void tick() { throw new UnsupportedOperationException(); }
		public void fadeOut() { throw new UnsupportedOperationException(); }
		public void fadeIn() { throw new UnsupportedOperationException(); }
		public MusicLoop() {}
	}
	public BiomeEffectSoundPlayer() {}
}
