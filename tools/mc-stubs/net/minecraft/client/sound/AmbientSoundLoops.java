package net.minecraft.client.sound;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;

public class AmbientSoundLoops {
	public static class MusicLoop extends MovingSoundInstance {
		private ClientPlayerEntity player;
		public MusicLoop(ClientPlayerEntity player, SoundEvent soundEvent) { throw new UnsupportedOperationException(); }
		public void tick() { throw new UnsupportedOperationException(); }
		public MusicLoop() {}
	}
	public static class Underwater extends MovingSoundInstance {
		public static int MAX_TRANSITION_TIMER;
		private ClientPlayerEntity player;
		private int transitionTimer;
		public Underwater(ClientPlayerEntity player) { throw new UnsupportedOperationException(); }
		public void tick() { throw new UnsupportedOperationException(); }
		public Underwater() {}
	}
}
