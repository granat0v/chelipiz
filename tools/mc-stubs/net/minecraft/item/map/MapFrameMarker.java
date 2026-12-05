package net.minecraft.item.map;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.math.BlockPos;

public record MapFrameMarker(BlockPos pos, int rotation, int entityId) {
	public static Codec<MapFrameMarker> CODEC;
	public String getKey() { throw new UnsupportedOperationException(); }
	public static String getKey(BlockPos pos) { throw new UnsupportedOperationException(); }
}
