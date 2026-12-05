package net.minecraft.client.render.entity.equipment;

import com.google.common.collect.ImmutableMap;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.util.Identifier;
import net.minecraft.util.StringIdentifiable;
import net.minecraft.util.dynamic.Codecs;
import java.util.*;
import java.util.Map.Entry;

public record EquipmentModel(Map<EquipmentModel.LayerType, List<EquipmentModel.Layer>> layers) {
	private static Codec<List<EquipmentModel.Layer>> LAYER_LIST_CODEC;
	public static Codec<EquipmentModel> CODEC;
	public static EquipmentModel.Builder builder() { throw new UnsupportedOperationException(); }
	public List<EquipmentModel.Layer> getLayers(EquipmentModel.LayerType layerType) { throw new UnsupportedOperationException(); }
	public static class Builder {
		private Map<EquipmentModel.LayerType, List<EquipmentModel.Layer>> layers;
		public Builder() { throw new UnsupportedOperationException(); }
		public EquipmentModel.Builder addHumanoidLayers(Identifier textureId) { throw new UnsupportedOperationException(); }
		public EquipmentModel.Builder addHumanoidLayers(Identifier textureId, boolean dyeable) { throw new UnsupportedOperationException(); }
		public EquipmentModel.Builder addMainHumanoidLayer(Identifier textureId, boolean dyeable) { throw new UnsupportedOperationException(); }
		public EquipmentModel.Builder addLayers(EquipmentModel.LayerType layerType, EquipmentModel.Layer... newLayers) { throw new UnsupportedOperationException(); }
		public EquipmentModel build() { throw new UnsupportedOperationException(); }
	}
	public record Dyeable(Optional<Integer> colorWhenUndyed) {
		public static Codec<EquipmentModel.Dyeable> CODEC;
	}
	public record Layer(Identifier textureId, Optional<EquipmentModel.Dyeable> dyeable, boolean usePlayerTexture) {
		private static int LEATHER_DEFAULT_COLOR;
		public static Codec<EquipmentModel.Layer> CODEC;
		public static EquipmentModel.Layer createWithLeatherColor(Identifier textureId, boolean dyeable) { throw new UnsupportedOperationException(); }
		public static EquipmentModel.Layer create(Identifier textureId, boolean dyeable) { throw new UnsupportedOperationException(); }
		public Identifier getFullTextureId(EquipmentModel.LayerType layerType) { throw new UnsupportedOperationException(); }
	}
	public enum LayerType implements StringIdentifiable {
		HUMANOID, HUMANOID_LEGGINGS, WINGS, WOLF_BODY, HORSE_BODY, LLAMA_BODY, PIG_SADDLE, STRIDER_SADDLE, CAMEL_SADDLE, CAMEL_HUSK_SADDLE, HORSE_SADDLE, DONKEY_SADDLE, MULE_SADDLE, ZOMBIE_HORSE_SADDLE, SKELETON_HORSE_SADDLE, HAPPY_GHAST_BODY, NAUTILUS_SADDLE, NAUTILUS_BODY;
		LayerType() {}
		public static Codec<EquipmentModel.LayerType> CODEC;
		private String name;
		LayerType(String name) { throw new UnsupportedOperationException(); }
		public String asString() { throw new UnsupportedOperationException(); }
		public String getTrimsDirectory() { throw new UnsupportedOperationException(); }
	}
}
