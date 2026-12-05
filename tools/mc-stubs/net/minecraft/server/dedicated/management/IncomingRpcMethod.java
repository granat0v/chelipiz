package net.minecraft.server.dedicated.management;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.mojang.serialization.JsonOps;
import net.minecraft.registry.Registry;
import net.minecraft.server.dedicated.management.dispatch.ManagementHandlerDispatcher;
import net.minecraft.server.dedicated.management.network.ManagementConnectionId;
import net.minecraft.server.dedicated.management.schema.RpcSchema;
import net.minecraft.util.Identifier;
import org.jspecify.annotations.Nullable;
import java.util.Locale;
import java.util.function.Function;

public interface IncomingRpcMethod<Params, Result> {
	RpcMethodInfo<Params, Result> info();
	IncomingRpcMethod.Attributes attributes();
	JsonElement handle(ManagementHandlerDispatcher dispatcher, JsonElement parameters, ManagementConnectionId remote);
	static <Result>IncomingRpcMethod.Builder<Void, Result> createParameterlessBuilder(IncomingRpcMethod.ParameterlessHandler<Result> handler) { throw new UnsupportedOperationException(); }
	static <Params, Result>IncomingRpcMethod.Builder<Params, Result> createParameterizedBuilder(IncomingRpcMethod.ParameterizedHandler<Params, Result> handler) { throw new UnsupportedOperationException(); }
	static <Result>IncomingRpcMethod.Builder<Void, Result> createParameterlessBuilder(Function<ManagementHandlerDispatcher, Result> handler) { throw new UnsupportedOperationException(); }
	public record Attributes(boolean runOnMainThread, boolean discoverable) {
	}
	public static class Builder<Params, Result> {
		private String description;
		private RpcRequestParameter<Params> params;
		private RpcResponseResult<Result> result;
		private boolean runOnMainThread;
		private boolean discoverable;
		private IncomingRpcMethod.ParameterlessHandler<Result> parameterlessHandler;
		private IncomingRpcMethod.ParameterizedHandler<Params, Result> parameterizedHandler;
		public Builder(IncomingRpcMethod.ParameterlessHandler<Result> parameterlessHandler) { throw new UnsupportedOperationException(); }
		public Builder(IncomingRpcMethod.ParameterizedHandler<Params, Result> parameterizedHandler) { throw new UnsupportedOperationException(); }
		public Builder(Function<ManagementHandlerDispatcher, Result> parameterlessHandler) { throw new UnsupportedOperationException(); }
		public IncomingRpcMethod.Builder<Params, Result> description(String description) { throw new UnsupportedOperationException(); }
		public IncomingRpcMethod.Builder<Params, Result> result(String name, RpcSchema<Result> schema) { throw new UnsupportedOperationException(); }
		public IncomingRpcMethod.Builder<Params, Result> parameter(String name, RpcSchema<Params> schema) { throw new UnsupportedOperationException(); }
		public IncomingRpcMethod.Builder<Params, Result> noRequireMainThread() { throw new UnsupportedOperationException(); }
		public IncomingRpcMethod.Builder<Params, Result> notDiscoverable() { throw new UnsupportedOperationException(); }
		public IncomingRpcMethod<Params, Result> build() { throw new UnsupportedOperationException(); }
		public IncomingRpcMethod<?, ?> buildAndRegisterVanilla(Registry<IncomingRpcMethod<?, ?>> registry, String path) { throw new UnsupportedOperationException(); }
		private IncomingRpcMethod<?, ?> buildAndRegister(Registry<IncomingRpcMethod<?, ?>> registry, Identifier id) { throw new UnsupportedOperationException(); }
		public Builder() {}
	}
	public record Parameterized<Params, Result>(RpcMethodInfo<Params, Result> info, IncomingRpcMethod.Attributes attributes, IncomingRpcMethod.ParameterizedHandler<Params, Result> handler) implements IncomingRpcMethod<Params, Result> {
		public JsonElement handle(ManagementHandlerDispatcher dispatcher, JsonElement parameters, ManagementConnectionId remote) { throw new UnsupportedOperationException(); }
	}
	public interface ParameterizedHandler<Params, Result> {
		Result apply(ManagementHandlerDispatcher dispatcher, Params params, ManagementConnectionId remote);
	}
	public record Parameterless<Params, Result>(RpcMethodInfo<Params, Result> info, IncomingRpcMethod.Attributes attributes, IncomingRpcMethod.ParameterlessHandler<Result> handler) implements IncomingRpcMethod<Params, Result> {
		public JsonElement handle(ManagementHandlerDispatcher dispatcher, JsonElement parameters, ManagementConnectionId remote) { throw new UnsupportedOperationException(); }
	}
	public interface ParameterlessHandler<Result> {
		Result apply(ManagementHandlerDispatcher dispatcher, ManagementConnectionId remote);
	}
}
