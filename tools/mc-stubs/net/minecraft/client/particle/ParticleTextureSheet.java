package net.minecraft.client.particle;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

public record ParticleTextureSheet(String name) {
	public static ParticleTextureSheet SINGLE_QUADS;
	public static ParticleTextureSheet ITEM_PICKUP;
	public static ParticleTextureSheet ELDER_GUARDIANS;
	public static ParticleTextureSheet NO_RENDER;
}
