package net.minecraft.text;

import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import net.minecraft.component.type.ProfileComponent;
import net.minecraft.util.Identifier;

public interface StyleSpriteSource {
	public static final Codec<StyleSpriteSource> FONT_CODEC = null;
	public static final StyleSpriteSource.Font DEFAULT = null;
	record Font(Identifier id) implements StyleSpriteSource {
	}
	record Player(ProfileComponent profile, boolean hat) implements StyleSpriteSource {
	}
	record Sprite(Identifier atlasId, Identifier spriteId) implements StyleSpriteSource {
	}
}
