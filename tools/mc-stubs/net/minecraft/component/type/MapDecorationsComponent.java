package net.minecraft.component.type;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.item.map.MapDecorationType;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Util;
import java.util.Map;

public record MapDecorationsComponent(Map<String, MapDecorationsComponent.Decoration> decorations) {
	public static MapDecorationsComponent DEFAULT;
	public static Codec<MapDecorationsComponent> CODEC;
	public MapDecorationsComponent with(String id, MapDecorationsComponent.Decoration decoration) { throw new UnsupportedOperationException(); }
	public record Decoration(RegistryEntry<MapDecorationType> type, double x, double z, float rotation) {
		public static Codec<MapDecorationsComponent.Decoration> CODEC;
	}
}
