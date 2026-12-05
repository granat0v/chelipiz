package net.minecraft.item.map;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.block.entity.BannerBlockEntity;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.text.Text;
import net.minecraft.text.TextCodecs;
import net.minecraft.util.DyeColor;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.BlockView;
import org.jspecify.annotations.Nullable;
import java.util.Optional;

public record MapBannerMarker(BlockPos pos, DyeColor color, Optional<Text> name) {
	public static Codec<MapBannerMarker> CODEC;
	public static MapBannerMarker fromWorldBlock(BlockView blockView, BlockPos blockPos) { throw new UnsupportedOperationException(); }
	public RegistryEntry<MapDecorationType> getDecorationType() { throw new UnsupportedOperationException(); }
	public String getKey() { throw new UnsupportedOperationException(); }
}
