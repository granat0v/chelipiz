package net.minecraft.client.realms;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import com.mojang.logging.LogUtils;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.util.Identifier;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.io.IOException;

public enum ServiceQuality {
	GREAT, GOOD, OKAY, POOR, UNKNOWN;
	ServiceQuality() {}
	public int index;
	private Identifier icon;
	ServiceQuality(int index, String icon) { throw new UnsupportedOperationException(); }
	public static ServiceQuality byIndex(int index) { throw new UnsupportedOperationException(); }
	public int getIndex() { throw new UnsupportedOperationException(); }
	public Identifier getIcon() { throw new UnsupportedOperationException(); }
	public static class ServiceQualityTypeAdapter extends TypeAdapter<ServiceQuality> {
		private static Logger LOGGER;
		public void write(JsonWriter jsonWriter, ServiceQuality serviceQuality) throws IOException { throw new UnsupportedOperationException(); }
		public ServiceQuality read(JsonReader jsonReader) throws IOException { throw new UnsupportedOperationException(); }
	}
}
