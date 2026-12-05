package net.minecraft.client.texture;

import com.mojang.serialization.Codec;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.util.StringIdentifiable;

public enum MipmapStrategy implements StringIdentifiable {
	AUTO, MEAN, CUTOUT, STRICT_CUTOUT, DARK_CUTOUT;
	MipmapStrategy() {}
	public static Codec<MipmapStrategy> CODEC;
	private String name;
	MipmapStrategy(String name) { throw new UnsupportedOperationException(); }
	public String asString() { throw new UnsupportedOperationException(); }
}
