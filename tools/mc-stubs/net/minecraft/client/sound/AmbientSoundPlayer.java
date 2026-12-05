package net.minecraft.client.sound;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.util.ClientPlayerTickable;
import net.minecraft.sound.SoundEvents;

public class AmbientSoundPlayer implements ClientPlayerTickable {
	public static float MAX_TICKS_FOR_BASE_SOUND_LOOP;
	public static float MAX_TICKS_FOR_RARE_SOUND_LOOP;
	public static float MAX_TICKS_FOR_ULTRA_RARE_SOUND_LOOP;
	private static int DEFAULT_TICKS_UNTIL_PLAY;
	private ClientPlayerEntity player;
	private SoundManager soundManager;
	private int ticksUntilPlay;
	public AmbientSoundPlayer(ClientPlayerEntity player, SoundManager soundManager) { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public AmbientSoundPlayer() {}
}
