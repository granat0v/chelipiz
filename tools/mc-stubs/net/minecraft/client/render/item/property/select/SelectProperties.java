package net.minecraft.client.render.item.property.select;

import com.mojang.serialization.Codec;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.util.Identifier;
import net.minecraft.util.dynamic.Codecs;

public class SelectProperties {
	public static Codecs.IdMapper<Identifier, SelectProperty.Type<?, ?>> ID_MAPPER;
	public static Codec<SelectProperty.Type<?, ?>> CODEC;
	public static void bootstrap() { throw new UnsupportedOperationException(); }
}
