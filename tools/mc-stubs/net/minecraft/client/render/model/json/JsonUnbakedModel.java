package net.minecraft.client.render.model.json;

import com.google.common.annotations.VisibleForTesting;
import com.google.gson.*;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.model.Geometry;
import net.minecraft.client.render.model.ModelTextures;
import net.minecraft.client.render.model.UnbakedGeometry;
import net.minecraft.client.render.model.UnbakedModel;
import net.minecraft.util.Identifier;
import net.minecraft.util.JsonHelper;
import org.jspecify.annotations.Nullable;
import java.io.Reader;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public record JsonUnbakedModel(Geometry geometry, UnbakedModel.GuiLight guiLight, Boolean ambientOcclusion, ModelTransformation transformations, ModelTextures.Textures textures, Identifier parent) implements UnbakedModel {
	static Gson GSON;
	public static JsonUnbakedModel deserialize(Reader input) { throw new UnsupportedOperationException(); }
	public static class Deserializer implements JsonDeserializer<JsonUnbakedModel> {
		public JsonUnbakedModel deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException { throw new UnsupportedOperationException(); }
		private ModelTextures.Textures texturesFromJson(JsonObject object) { throw new UnsupportedOperationException(); }
		private String parentFromJson(JsonObject json) { throw new UnsupportedOperationException(); }
		protected Boolean ambientOcclusionFromJson(JsonObject json) { throw new UnsupportedOperationException(); }
		protected Geometry elementsFromJson(JsonDeserializationContext context, JsonObject json) { throw new UnsupportedOperationException(); }
	}
}
