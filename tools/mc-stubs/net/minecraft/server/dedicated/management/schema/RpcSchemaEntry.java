package net.minecraft.server.dedicated.management.schema;

import java.net.URI;
import java.util.List;

public record RpcSchemaEntry<T>(String name, URI reference, RpcSchema<T> schema) {
	public RpcSchema<T> ref() { throw new UnsupportedOperationException(); }
	public RpcSchema<List<T>> array() { throw new UnsupportedOperationException(); }
}
