package net.minecraft.server.dedicated.management.schema;

import com.google.gson.JsonElement;
import com.mojang.serialization.JsonOps;
import net.minecraft.data.DataOutput;
import net.minecraft.data.DataProvider;
import net.minecraft.data.DataWriter;
import net.minecraft.server.dedicated.management.RpcDiscover;
import java.nio.file.Path;
import java.util.concurrent.CompletableFuture;

public class RpcSchemaReferenceJsonProvider implements DataProvider {
	private Path path;
	public RpcSchemaReferenceJsonProvider(DataOutput output) { throw new UnsupportedOperationException(); }
	public CompletableFuture<?> run(DataWriter writer) { throw new UnsupportedOperationException(); }
	public String getName() { throw new UnsupportedOperationException(); }
	public RpcSchemaReferenceJsonProvider() {}
}
