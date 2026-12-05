package net.minecraft.entity.player;

import com.mojang.datafixers.DataFixUtils;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.util.AssetInfo;
import org.jspecify.annotations.Nullable;
import java.util.Optional;

public record SkinTextures(AssetInfo.TextureAsset body, AssetInfo.TextureAsset cape, AssetInfo.TextureAsset elytra, PlayerSkinType model, boolean secure) {
	public static SkinTextures create(AssetInfo.TextureAsset body, AssetInfo.TextureAsset cape, AssetInfo.TextureAsset elytra, PlayerSkinType model) { throw new UnsupportedOperationException(); }
	public SkinTextures withOverride(SkinOverride override) { throw new UnsupportedOperationException(); }
	public record SkinOverride(Optional<AssetInfo.TextureAssetInfo> body, Optional<AssetInfo.TextureAssetInfo> cape, Optional<AssetInfo.TextureAssetInfo> elytra, Optional<PlayerSkinType> model) {
		public static SkinOverride EMPTY;
		public static MapCodec<SkinOverride> CODEC;
		public static PacketCodec<ByteBuf, SkinOverride> PACKET_CODEC;
		public static SkinOverride create(Optional<AssetInfo.TextureAssetInfo> texture, Optional<AssetInfo.TextureAssetInfo> cape, Optional<AssetInfo.TextureAssetInfo> elytra, Optional<PlayerSkinType> model) { throw new UnsupportedOperationException(); }
	}
}
