package net.minecraft.client.render.entity.feature;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.resource.metadata.ResourceMetadataSerializer;
import net.minecraft.util.StringIdentifiable;

public record VillagerResourceMetadata(VillagerResourceMetadata.HatType hatType) {
	public static Codec<VillagerResourceMetadata> CODEC;
	public static ResourceMetadataSerializer<VillagerResourceMetadata> SERIALIZER;
	public enum HatType implements StringIdentifiable {
		NONE, PARTIAL, FULL;
		HatType() {}
		public static Codec<VillagerResourceMetadata.HatType> CODEC;
		private String name;
		HatType(String name) { throw new UnsupportedOperationException(); }
		public String asString() { throw new UnsupportedOperationException(); }
	}
}
