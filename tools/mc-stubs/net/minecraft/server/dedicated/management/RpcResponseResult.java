package net.minecraft.server.dedicated.management;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.server.dedicated.management.schema.RpcSchema;

public record RpcResponseResult<Result>(String name, RpcSchema<Result> schema) {
	public static <Result>Codec<RpcResponseResult<Result>> getCodec() { throw new UnsupportedOperationException(); }
}
