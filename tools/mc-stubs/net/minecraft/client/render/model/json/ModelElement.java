package net.minecraft.client.render.model.json;

import com.google.common.collect.Maps;
import com.google.gson.*;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.util.JsonHelper;
import net.minecraft.util.math.Direction;
import org.joml.Vector3f;
import org.joml.Vector3fc;
import org.jspecify.annotations.Nullable;
import java.lang.reflect.Type;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;

public record ModelElement(Vector3fc from, Vector3fc to, Map<Direction, ModelElementFace> faces, ModelRotation rotation, boolean shade, int lightEmission) {
	private static boolean DEFAULT_SHADE_VALUE;
	private static float MIN_COORD;
	private static float MAX_COORD;
	protected static class Deserializer implements JsonDeserializer<ModelElement> {
		private static boolean DEFAULT_SHADE;
		private static int DEFAULT_LIGHT_EMISSION;
		private static String KEY_SHADE;
		private static String KEY_LIGHT_EMISSION;
		private static String KEY_ROTATION;
		private static String KEY_ORIGIN;
		private static String KEY_ANGLE;
		private static String KEY_X;
		private static String KEY_Y;
		private static String KEY_Z;
		private static String KEY_AXIS;
		private static String KEY_RESCALE;
		private static String KEY_FACES;
		private static String KEY_TO;
		private static String KEY_FROM;
		public ModelElement deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException { throw new UnsupportedOperationException(); }
		private ModelRotation deserializeRotation(JsonObject object) { throw new UnsupportedOperationException(); }
		private Direction.Axis deserializeAxis(JsonObject object) { throw new UnsupportedOperationException(); }
		private Map<Direction, ModelElementFace> deserializeFacesValidating(JsonDeserializationContext context, JsonObject object) { throw new UnsupportedOperationException(); }
		private Map<Direction, ModelElementFace> deserializeFaces(JsonDeserializationContext context, JsonObject object) { throw new UnsupportedOperationException(); }
		private Direction getDirection(String name) { throw new UnsupportedOperationException(); }
		private static Vector3f deserializeAndValidateVec3f(JsonObject jsonObject, String string) { throw new UnsupportedOperationException(); }
		private static Vector3f deserializeVec3f(JsonObject jsonObject, String string) { throw new UnsupportedOperationException(); }
	}
}
