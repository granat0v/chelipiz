package net.minecraft.client.resource.language;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.text.Text;
import net.minecraft.util.dynamic.Codecs;

public record LanguageDefinition(String region, String name, boolean rightToLeft) {
	public static Codec<LanguageDefinition> CODEC;
	public Text getDisplayText() { throw new UnsupportedOperationException(); }
}
