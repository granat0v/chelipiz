package net.minecraft.client.sound;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

public interface TickableSoundInstance extends SoundInstance {
	boolean isDone();
	void tick();
}
