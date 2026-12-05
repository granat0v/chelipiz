package net.minecraft.client.render.model.json;

import com.google.gson.*;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.item.ItemDisplayContext;
import java.lang.reflect.Type;

public record ModelTransformation(Transformation thirdPersonLeftHand, Transformation thirdPersonRightHand, Transformation firstPersonLeftHand, Transformation firstPersonRightHand, Transformation head, Transformation gui, Transformation ground, Transformation fixed, Transformation fixedFromBottom) {
	public static ModelTransformation NONE;
	public Transformation getTransformation(ItemDisplayContext renderMode) { throw new UnsupportedOperationException(); }
	protected static class Deserializer implements JsonDeserializer<ModelTransformation> {
		public ModelTransformation deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException { throw new UnsupportedOperationException(); }
		private Transformation parseModelTransformation(JsonDeserializationContext ctx, JsonObject json, ItemDisplayContext displayContext) { throw new UnsupportedOperationException(); }
	}
}
