package net.minecraft.client.render.model;

import com.google.common.collect.Lists;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.mojang.logging.LogUtils;
import it.unimi.dsi.fastutil.objects.Object2ObjectArrayMap;
import it.unimi.dsi.fastutil.objects.Object2ObjectMap;
import it.unimi.dsi.fastutil.objects.Object2ObjectMaps;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.util.SpriteIdentifier;
import net.minecraft.util.Identifier;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ModelTextures {
	public static ModelTextures EMPTY;
	private static char TEXTURE_REFERENCE_PREFIX;
	private Map<String, SpriteIdentifier> textures;
	public ModelTextures(Map<String, SpriteIdentifier> textures) { throw new UnsupportedOperationException(); }
	public SpriteIdentifier get(String textureId) { throw new UnsupportedOperationException(); }
	private static boolean isTextureReference(String textureId) { throw new UnsupportedOperationException(); }
	public static ModelTextures.Textures fromJson(JsonObject json) { throw new UnsupportedOperationException(); }
	private static void add(String textureId, String value, ModelTextures.Textures.Builder builder) { throw new UnsupportedOperationException(); }
	public static class Builder {
		private static Logger LOGGER;
		private List<ModelTextures.Textures> layers;
		public ModelTextures.Builder addLast(ModelTextures.Textures textures) { throw new UnsupportedOperationException(); }
		public ModelTextures.Builder addFirst(ModelTextures.Textures textures) { throw new UnsupportedOperationException(); }
		public ModelTextures build(SimpleModel model) { throw new UnsupportedOperationException(); }
	}
	public interface Entry {
	}
	record SpriteEntry(SpriteIdentifier material) implements ModelTextures.Entry {
	}
	record TextureReferenceEntry(String target) implements ModelTextures.Entry {
	}
	public record Textures(Map<String, ModelTextures.Entry> values) {
		public static ModelTextures.Textures EMPTY;
		public static class Builder {
			private Map<String, ModelTextures.Entry> entries;
			public ModelTextures.Textures.Builder addTextureReference(String textureId, String target) { throw new UnsupportedOperationException(); }
			public ModelTextures.Textures.Builder addSprite(String textureId, SpriteIdentifier spriteId) { throw new UnsupportedOperationException(); }
			public ModelTextures.Textures build() { throw new UnsupportedOperationException(); }
		}
	}
	public ModelTextures() {}
}
