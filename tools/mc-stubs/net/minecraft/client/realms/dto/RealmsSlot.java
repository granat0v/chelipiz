package net.minecraft.client.realms.dto;

import com.google.gson.TypeAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.realms.CheckedGson;
import net.minecraft.client.realms.RealmsSerializable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public final class RealmsSlot implements RealmsSerializable {
	public int slotId;
	public RealmsWorldOptions options;
	public List<RealmsSettingDto> settings;
	public RealmsSlot(int slotId, RealmsWorldOptions options, List<RealmsSettingDto> settings) { throw new UnsupportedOperationException(); }
	public static RealmsSlot create(int slotId) { throw new UnsupportedOperationException(); }
	public RealmsSlot copy() { throw new UnsupportedOperationException(); }
	public boolean isHardcore() { throw new UnsupportedOperationException(); }
	static class OptionsTypeAdapter extends TypeAdapter<RealmsWorldOptions> {
		public OptionsTypeAdapter() { throw new UnsupportedOperationException(); }
		public void write(JsonWriter writer, RealmsWorldOptions options) throws IOException { throw new UnsupportedOperationException(); }
		public RealmsWorldOptions read(JsonReader reader) throws IOException { throw new UnsupportedOperationException(); }
	}
	public RealmsSlot() {}
}
