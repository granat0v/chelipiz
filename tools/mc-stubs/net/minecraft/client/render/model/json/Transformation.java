package net.minecraft.client.render.model.json;

import com.google.gson.*;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.JsonHelper;
import net.minecraft.util.math.MathHelper;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import org.joml.Vector3fc;
import java.lang.reflect.Type;

public record Transformation(Vector3fc rotation, Vector3fc translation, Vector3fc scale) {
	public static Transformation IDENTITY;
	public void apply(boolean leftHanded, MatrixStack.Entry entry) { throw new UnsupportedOperationException(); }
	protected static class Deserializer implements JsonDeserializer<Transformation> {
		private static Vector3f DEFAULT_ROTATION;
		private static Vector3f DEFAULT_TRANSLATION;
		private static Vector3f DEFAULT_SCALE;
		public static float MAX_TRANSLATION;
		public static float MAX_SCALE;
		public Transformation deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException { throw new UnsupportedOperationException(); }
		private Vector3f parseVector3f(JsonObject json, String key, Vector3f fallback) { throw new UnsupportedOperationException(); }
	}
}
