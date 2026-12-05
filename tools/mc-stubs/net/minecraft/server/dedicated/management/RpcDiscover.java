package net.minecraft.server.dedicated.management;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.registry.Registries;
import net.minecraft.server.dedicated.management.schema.RpcSchema;
import net.minecraft.server.dedicated.management.schema.RpcSchemaEntry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class RpcDiscover {
	public static RpcDiscover.Document handleRpcDiscover(List<RpcSchemaEntry<?>> entries) { throw new UnsupportedOperationException(); }
	public record Components(Map<String, RpcSchema<?>> schemas) {
		public static MapCodec<RpcDiscover.Components> CODEC;
		private static MapCodec<RpcDiscover.Components> createCodec() { throw new UnsupportedOperationException(); }
	}
	public record Document(String jsonRpcProtocolVersion, RpcDiscover.Info discoverInfo, List<RpcMethodInfo.Entry<?, ?>> methods, RpcDiscover.Components components) {
		public static MapCodec<RpcDiscover.Document> CODEC;
	}
	public record Info(String title, String version) {
		public static MapCodec<RpcDiscover.Info> CODEC;
	}
}
