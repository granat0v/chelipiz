package net.minecraft.server.dedicated.management;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

public class RpcRemoteErrorException extends RuntimeException {
	private JsonElement id;
	private JsonObject error;
	public RpcRemoteErrorException(JsonElement id, JsonObject error) { throw new UnsupportedOperationException(); }
	private JsonObject getError() { throw new UnsupportedOperationException(); }
	private JsonElement getId() { throw new UnsupportedOperationException(); }
	public RpcRemoteErrorException() {}
}
