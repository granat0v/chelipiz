package net.minecraft.client.render.item.property.bool;

import com.mojang.serialization.MapCodec;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.util.Identifier;
import net.minecraft.util.dynamic.Codecs;

public class BooleanProperties {
	public static Codecs.IdMapper<Identifier, MapCodec<? extends BooleanProperty>> ID_MAPPER;
	public static MapCodec<BooleanProperty> CODEC;
	public static void bootstrap() { throw new UnsupportedOperationException(); }
}
