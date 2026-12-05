package net.minecraft.client.font;

import com.mojang.datafixers.util.Either;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.resource.ResourceManager;
import net.minecraft.util.Identifier;
import java.io.IOException;

public interface FontLoader {
	public static final MapCodec<FontLoader> CODEC = null;
	FontType getType();
	Either<FontLoader.Loadable, FontLoader.Reference> build();
	interface Loadable {
		Font load(ResourceManager resourceManager) throws IOException;
	}
	record Provider(FontLoader definition, FontFilterType.FilterMap filter) {
		public static Codec<FontLoader.Provider> CODEC;
	}
	record Reference(Identifier id) {
	}
}
