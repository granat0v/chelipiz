package net.minecraft.client.sound;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.util.math.Vec3d;

public record SoundListenerTransform(Vec3d position, Vec3d forward, Vec3d up) {
	public static SoundListenerTransform DEFAULT;
	public Vec3d right() { throw new UnsupportedOperationException(); }
}
