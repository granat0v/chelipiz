package net.minecraft.client.font;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.util.StringIdentifiable;

public enum FontType implements StringIdentifiable {
	BITMAP, TTF, SPACE, UNIHEX, REFERENCE;
	FontType() {}
	public static Codec<FontType> CODEC;
	private String id;
	private MapCodec<? extends FontLoader> loaderCodec;
	FontType(String id, MapCodec<? extends FontLoader> loaderCodec) { throw new UnsupportedOperationException(); }
	public String asString() { throw new UnsupportedOperationException(); }
	public MapCodec<? extends FontLoader> getLoaderCodec() { throw new UnsupportedOperationException(); }
}
