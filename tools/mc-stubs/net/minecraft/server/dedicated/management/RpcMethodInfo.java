package net.minecraft.server.dedicated.management;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.Identifier;
import org.jspecify.annotations.Nullable;
import java.util.List;
import java.util.Optional;

public record RpcMethodInfo<Params, Result>(String description, Optional<RpcRequestParameter<Params>> params, Optional<RpcResponseResult<Result>> result) {
	private static <Params>Optional<RpcRequestParameter<Params>> getParameter(List<RpcRequestParameter<Params>> params) { throw new UnsupportedOperationException(); }
	private static <Params>List<RpcRequestParameter<Params>> toParameterList(Optional<RpcRequestParameter<Params>> param) { throw new UnsupportedOperationException(); }
	private static <Params>Codec<Optional<RpcRequestParameter<Params>>> createParamsCodec() { throw new UnsupportedOperationException(); }
	static <Params, Result>MapCodec<RpcMethodInfo<Params, Result>> createCodec() { throw new UnsupportedOperationException(); }
	public RpcMethodInfo.Entry<Params, Result> toEntry(Identifier name) { throw new UnsupportedOperationException(); }
	public record Entry<Params, Result>(Identifier name, RpcMethodInfo<Params, Result> contents) {
		public static Codec<RpcMethodInfo.Entry<?, ?>> CODEC;
		public static <Params, Result>Codec<RpcMethodInfo.Entry<Params, Result>> createCodec() { throw new UnsupportedOperationException(); }
	}
}
