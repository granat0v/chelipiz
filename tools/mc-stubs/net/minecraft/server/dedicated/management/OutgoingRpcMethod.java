package net.minecraft.server.dedicated.management;

import com.google.gson.JsonElement;
import com.mojang.serialization.JsonOps;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.server.dedicated.management.schema.RpcSchema;
import net.minecraft.util.Identifier;
import org.jspecify.annotations.Nullable;

public interface OutgoingRpcMethod<Params, Result> {
	public static final String NOTIFICATION_PREFIX = null;
	RpcMethodInfo<Params, Result> info();
	OutgoingRpcMethod.Attributes attributes();
	default JsonElement encodeParams(Params params) { throw new UnsupportedOperationException(); }
	default Result decodeResult(JsonElement result) { throw new UnsupportedOperationException(); }
	static OutgoingRpcMethod.Builder<Void, Void> createSimpleBuilder() { throw new UnsupportedOperationException(); }
	static <Params>OutgoingRpcMethod.Builder<Params, Void> createNotificationBuilder() { throw new UnsupportedOperationException(); }
	static <Result>OutgoingRpcMethod.Builder<Void, Result> createParameterlessBuilder() { throw new UnsupportedOperationException(); }
	static <Params, Result>OutgoingRpcMethod.Builder<Params, Result> createParameterizedBuilder() { throw new UnsupportedOperationException(); }
	public record Attributes(boolean discoverable) {
	}
	public static class Builder<Params, Result> {
		public static OutgoingRpcMethod.Attributes DEFAULT_ATTRIBUTES;
		private OutgoingRpcMethod.Factory<Params, Result> factory;
		private String description;
		private RpcRequestParameter<Params> requestParameter;
		private RpcResponseResult<Result> responseResult;
		public Builder(OutgoingRpcMethod.Factory<Params, Result> factory) { throw new UnsupportedOperationException(); }
		public OutgoingRpcMethod.Builder<Params, Result> description(String description) { throw new UnsupportedOperationException(); }
		public OutgoingRpcMethod.Builder<Params, Result> responseResult(String name, RpcSchema<Result> schema) { throw new UnsupportedOperationException(); }
		public OutgoingRpcMethod.Builder<Params, Result> requestParameter(String name, RpcSchema<Params> schema) { throw new UnsupportedOperationException(); }
		private OutgoingRpcMethod<Params, Result> build() { throw new UnsupportedOperationException(); }
		public RegistryEntry.Reference<OutgoingRpcMethod<Params, Result>> buildAndRegisterVanilla(String path) { throw new UnsupportedOperationException(); }
		private RegistryEntry.Reference<OutgoingRpcMethod<Params, Result>> buildAndRegister(Identifier id) { throw new UnsupportedOperationException(); }
		public Builder() {}
	}
	public interface Factory<Params, Result> {
		OutgoingRpcMethod<Params, Result> create(RpcMethodInfo<Params, Result> methodInfo, OutgoingRpcMethod.Attributes attributes);
	}
	public record Notification<Params>(RpcMethodInfo<Params, Void> info, OutgoingRpcMethod.Attributes attributes) implements OutgoingRpcMethod<Params, Void> {
		public JsonElement encodeParams(Params params) { throw new UnsupportedOperationException(); }
	}
	public record Parameterized<Params, Result>(RpcMethodInfo<Params, Result> info, OutgoingRpcMethod.Attributes attributes) implements OutgoingRpcMethod<Params, Result> {
		public JsonElement encodeParams(Params params) { throw new UnsupportedOperationException(); }
		public Result decodeResult(JsonElement result) { throw new UnsupportedOperationException(); }
	}
	public record Parameterless<Result>(RpcMethodInfo<Void, Result> info, OutgoingRpcMethod.Attributes attributes) implements OutgoingRpcMethod<Void, Result> {
		public Result decodeResult(JsonElement result) { throw new UnsupportedOperationException(); }
	}
	public record Simple(RpcMethodInfo<Void, Void> info, OutgoingRpcMethod.Attributes attributes) implements OutgoingRpcMethod<Void, Void> {
	}
}
