package net.minecraft.util;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;

public record ModelAndTexture<T>(T model, AssetInfo.TextureAssetInfo asset) {
	public static <T>MapCodec<ModelAndTexture<T>> createMapCodec(Codec<T> modelCodec, T defaultModel) { throw new UnsupportedOperationException(); }
	public static <T>PacketCodec<RegistryByteBuf, ModelAndTexture<T>> createPacketCodec(PacketCodec<? super RegistryByteBuf, T> modelPacketCodec) { throw new UnsupportedOperationException(); }
}
