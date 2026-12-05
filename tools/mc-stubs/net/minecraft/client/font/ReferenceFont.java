package net.minecraft.client.font;

import com.mojang.datafixers.util.Either;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.util.Identifier;

public record ReferenceFont(Identifier id) implements FontLoader {
	public static MapCodec<ReferenceFont> CODEC;
	public FontType getType() { throw new UnsupportedOperationException(); }
	public Either<FontLoader.Loadable, FontLoader.Reference> build() { throw new UnsupportedOperationException(); }
}
