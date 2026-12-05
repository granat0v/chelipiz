package net.minecraft.server.dedicated.management;

import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import org.jspecify.annotations.Nullable;

public enum ManagementError {
	PARSE_ERROR, INVALID_REQUEST, METHOD_NOT_FOUND, INVALID_PARAMS, INTERNAL_ERROR;
	ManagementError() {}
	private int code;
	private String message;
	ManagementError(int code, String message) { throw new UnsupportedOperationException(); }
	public JsonObject encode(String data) { throw new UnsupportedOperationException(); }
	public JsonObject encode(JsonElement json) { throw new UnsupportedOperationException(); }
	public JsonObject encode(JsonElement json, String data) { throw new UnsupportedOperationException(); }
}
