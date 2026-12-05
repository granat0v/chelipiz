package net.minecraft.client.realms;

import com.google.gson.*;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.realms.util.DontSerialize;
import org.jspecify.annotations.Nullable;

public class CheckedGson {
	public ExclusionStrategy EXCLUSION_STRATEGY;
	private Gson GSON;
	public String toJson(RealmsSerializable serializable) { throw new UnsupportedOperationException(); }
	public String toJson(JsonElement json) { throw new UnsupportedOperationException(); }
	public <T extends RealmsSerializable>T fromJson(String json, Class<T> type) { throw new UnsupportedOperationException(); }
}
