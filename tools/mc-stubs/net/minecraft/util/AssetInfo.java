package net.minecraft.util;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.PacketCodec;

public interface AssetInfo {
	Identifier id();
	public record SkinAssetInfo(Identifier texturePath, String url) implements AssetInfo.TextureAsset {
		public Identifier id() { throw new UnsupportedOperationException(); }
	}
	public interface TextureAsset extends AssetInfo {
		Identifier texturePath();
	}
	public record TextureAssetInfo(Identifier id, Identifier texturePath) implements AssetInfo.TextureAsset {
		public static Codec<AssetInfo.TextureAssetInfo> CODEC;
		public static MapCodec<AssetInfo.TextureAssetInfo> MAP_CODEC;
		public static PacketCodec<ByteBuf, AssetInfo.TextureAssetInfo> PACKET_CODEC;
	}
}
