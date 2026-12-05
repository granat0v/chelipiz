package net.minecraft.client.sound;

import com.google.common.collect.Lists;
import com.google.gson.*;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.util.Identifier;
import net.minecraft.util.JsonHelper;
import net.minecraft.util.math.floatprovider.ConstantFloatProvider;
import net.minecraft.util.math.floatprovider.FloatProvider;
import org.apache.commons.lang3.Validate;
import java.lang.reflect.Type;
import java.util.List;
import java.util.Objects;

public class SoundEntryDeserializer implements JsonDeserializer<SoundEntry> {
	private static FloatProvider ONE;
	public SoundEntry deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException { throw new UnsupportedOperationException(); }
	private List<Sound> deserializeSounds(JsonObject json) { throw new UnsupportedOperationException(); }
	private Sound deserializeSound(JsonObject json) { throw new UnsupportedOperationException(); }
	private Sound.RegistrationType deserializeType(JsonObject json, Sound.RegistrationType fallback) { throw new UnsupportedOperationException(); }
}
