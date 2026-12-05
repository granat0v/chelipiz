package net.minecraft.client.render.model.json;

import com.google.gson.*;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.util.JsonHelper;
import net.minecraft.util.math.AxisRotation;
import net.minecraft.util.math.Direction;
import org.jspecify.annotations.Nullable;
import java.lang.reflect.Type;

public record ModelElementFace(Direction cullFace, int tintIndex, String textureId, ModelElementFace.UV uvs, AxisRotation rotation) {
	public static int NO_TINT;
	public static float getUValue(ModelElementFace.UV uv, AxisRotation axisRotation, int vertexIndex) { throw new UnsupportedOperationException(); }
	public static float getVValue(ModelElementFace.UV uv, AxisRotation axisRotation, int vertexIndex) { throw new UnsupportedOperationException(); }
	protected static class Deserializer implements JsonDeserializer<ModelElementFace> {
		private static int DEFAULT_ROTATION;
		public ModelElementFace deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException { throw new UnsupportedOperationException(); }
		private static int deserializeTintIndex(JsonObject jsonObject) { throw new UnsupportedOperationException(); }
		private static String deserializeTexture(JsonObject jsonObject) { throw new UnsupportedOperationException(); }
		private static Direction deserializeCullFace(JsonObject jsonObject) { throw new UnsupportedOperationException(); }
		private static AxisRotation getRotation(JsonObject jsonObject) { throw new UnsupportedOperationException(); }
		private static ModelElementFace.UV getUV(JsonObject jsonObject) { throw new UnsupportedOperationException(); }
	}
	public record UV(float minU, float minV, float maxU, float maxV) {
		public float getUVertices(int vertexIndex) { throw new UnsupportedOperationException(); }
		public float getVVertices(int vertexIndex) { throw new UnsupportedOperationException(); }
	}
}
