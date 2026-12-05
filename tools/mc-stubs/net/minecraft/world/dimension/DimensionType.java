package net.minecraft.world.dimension;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.block.Block;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.registry.RegistryCodecs;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryElementCodec;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.entry.RegistryEntryList;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.StringIdentifiable;
import net.minecraft.util.dynamic.Codecs;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.intprovider.IntProvider;
import net.minecraft.world.World;
import net.minecraft.world.attribute.EnvironmentAttributeMap;
import net.minecraft.world.attribute.timeline.Timeline;
import java.nio.file.Path;

public record DimensionType(boolean hasFixedTime, boolean hasSkyLight, boolean hasCeiling, double coordinateScale, int minY, int height, int logicalHeight, TagKey<Block> infiniburn, float ambientLight, MonsterSettings monsterSettings, Skybox skybox, CardinalLightType cardinalLightType, EnvironmentAttributeMap attributes, RegistryEntryList<Timeline> timelines) {
	public static int SIZE_BITS_Y;
	public static int MIN_SECTION_HEIGHT;
	public static int MAX_HEIGHT;
	public static int MAX_COLUMN_HEIGHT;
	public static int MIN_HEIGHT;
	public static int MAX_COLUMN_HEIGHT_IN_BLOCKS;
	public static int MIN_HEIGHT_IN_BLOCKS;
	public static Codec<DimensionType> CODEC;
	public static Codec<DimensionType> NETWORK_CODEC;
	public static PacketCodec<RegistryByteBuf, RegistryEntry<DimensionType>> PACKET_CODEC;
	public static float[] MOON_SIZES;
	public static Codec<RegistryEntry<DimensionType>> REGISTRY_CODEC;
	private static Codec<DimensionType> createDimensionCodec(Codec<EnvironmentAttributeMap> attributesCodec) { throw new UnsupportedOperationException(); }
	public static double getCoordinateScaleFactor(DimensionType fromDimension, DimensionType toDimension) { throw new UnsupportedOperationException(); }
	public static Path getSaveDirectory(RegistryKey<World> worldRef, Path worldDirectory) { throw new UnsupportedOperationException(); }
	public IntProvider monsterSpawnLightTest() { throw new UnsupportedOperationException(); }
	public int monsterSpawnBlockLightLimit() { throw new UnsupportedOperationException(); }
	public boolean getSkybox() { throw new UnsupportedOperationException(); }
	public enum CardinalLightType implements StringIdentifiable {
		DEFAULT, NETHER;
		CardinalLightType() {}
		public static Codec<CardinalLightType> CODEC;
		private String name;
		CardinalLightType(String name) { throw new UnsupportedOperationException(); }
		public String asString() { throw new UnsupportedOperationException(); }
	}
	public record MonsterSettings(IntProvider monsterSpawnLightTest, int monsterSpawnBlockLightLimit) {
		public static MapCodec<MonsterSettings> CODEC;
	}
	public enum Skybox implements StringIdentifiable {
		NONE, OVERWORLD, END;
		Skybox() {}
		public static Codec<Skybox> CODEC;
		private String name;
		Skybox(String name) { throw new UnsupportedOperationException(); }
		public String asString() { throw new UnsupportedOperationException(); }
	}
}
