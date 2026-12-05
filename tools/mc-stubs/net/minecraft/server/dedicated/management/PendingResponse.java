package net.minecraft.server.dedicated.management;

import com.google.gson.JsonElement;
import net.minecraft.registry.entry.RegistryEntry;
import java.util.Objects;
import java.util.concurrent.CompletableFuture;

public record PendingResponse<Result>(RegistryEntry.Reference<? extends OutgoingRpcMethod<?, ? extends Result>> method, CompletableFuture<Result> resultFuture, long timeoutTime) {
	public void handleResponse(JsonElement result) { throw new UnsupportedOperationException(); }
	public boolean shouldTimeout(long time) { throw new UnsupportedOperationException(); }
}
