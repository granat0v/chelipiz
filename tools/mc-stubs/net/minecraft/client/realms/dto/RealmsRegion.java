package net.minecraft.client.realms.dto;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import com.mojang.logging.LogUtils;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.io.IOException;

public enum RealmsRegion {
	AUSTRALIA_EAST, AUSTRALIA_SOUTHEAST, BRAZIL_SOUTH, CENTRAL_INDIA, CENTRAL_US, EAST_ASIA, EAST_US, EAST_US_2, FRANCE_CENTRAL, JAPAN_EAST, JAPAN_WEST, KOREA_CENTRAL, NORTH_CENTRAL_US, NORTH_EUROPE, SOUTH_CENTRAL_US, SOUTHEAST_ASIA, SWEDEN_CENTRAL, UAE_NORTH, UK_SOUTH, WEST_CENTRAL_US, WEST_EUROPE, WEST_US, WEST_US_2, INVALID_REGION;
	RealmsRegion() {}
	public String name;
	public String translationKey;
	RealmsRegion(String name, String translationKey) { throw new UnsupportedOperationException(); }
	public static RealmsRegion fromName(String name) { throw new UnsupportedOperationException(); }
	public static class RegionTypeAdapter extends TypeAdapter<RealmsRegion> {
		private static Logger LOGGER;
		public void write(JsonWriter jsonWriter, RealmsRegion realmsRegion) throws IOException { throw new UnsupportedOperationException(); }
		public RealmsRegion read(JsonReader jsonReader) throws IOException { throw new UnsupportedOperationException(); }
	}
}
