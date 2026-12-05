package net.minecraft.client.realms.dto;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import com.mojang.logging.LogUtils;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import org.slf4j.Logger;
import java.io.IOException;

public enum RegionSelectionMethod {
	AUTOMATIC_PLAYER, AUTOMATIC_OWNER, MANUAL, DEFAULT;
	RegionSelectionMethod() {}
	public int index;
	public String translationKey;
	RegionSelectionMethod(int index, String translationKey) { throw new UnsupportedOperationException(); }
	public static class SelectionMethodTypeAdapter extends TypeAdapter<RegionSelectionMethod> {
		private static Logger LOGGER;
		public void write(JsonWriter jsonWriter, RegionSelectionMethod regionSelectionMethod) throws IOException { throw new UnsupportedOperationException(); }
		public RegionSelectionMethod read(JsonReader jsonReader) throws IOException { throw new UnsupportedOperationException(); }
	}
}
