package net.minecraft.server.dedicated.management;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.server.dedicated.management.schema.RpcSchema;

public record RpcRequestParameter<Param>(String name, RpcSchema<Param> schema, boolean required) {
	public static <Param>MapCodec<RpcRequestParameter<Param>> createCodec() { throw new UnsupportedOperationException(); }
}
