package net.minecraft.server.dedicated.management;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.minecraft.util.Identifier;
import net.minecraft.util.JsonHelper;
import org.jspecify.annotations.Nullable;
import java.util.List;

public class JsonRpc {
	public static String JSON_RPC_VERSION;
	public static JsonObject encodeResult(JsonElement id, JsonElement result) { throw new UnsupportedOperationException(); }
	public static JsonObject encodeRequest(Integer id, Identifier method, List<JsonElement> parameters) { throw new UnsupportedOperationException(); }
	public static JsonObject encodeError(JsonElement id, String message, int code, String data) { throw new UnsupportedOperationException(); }
	public static JsonElement getId(JsonObject request) { throw new UnsupportedOperationException(); }
	public static String getMethod(JsonObject request) { throw new UnsupportedOperationException(); }
	public static JsonElement getParameters(JsonObject request) { throw new UnsupportedOperationException(); }
	public static JsonElement getResult(JsonObject response) { throw new UnsupportedOperationException(); }
	public static JsonObject getError(JsonObject response) { throw new UnsupportedOperationException(); }
}
