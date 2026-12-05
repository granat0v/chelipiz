package net.minecraft.entity.player;

import com.mojang.serialization.Codec;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.util.StringIdentifiable;
import org.jspecify.annotations.Nullable;
import java.util.Objects;
import java.util.function.Function;

public enum PlayerSkinType implements StringIdentifiable {
	SLIM, WIDE;
	PlayerSkinType() {}
	public static Codec<PlayerSkinType> CODEC;
	public static PacketCodec<ByteBuf, PlayerSkinType> PACKET_CODEC;
	private static Function<String, PlayerSkinType> BY_MODEL_METADATA;
	private String name;
	private String modelMetadata;
	PlayerSkinType(String name, String modelMetadata) { throw new UnsupportedOperationException(); }
	public static PlayerSkinType byModelMetadata(String modelMetadata) { throw new UnsupportedOperationException(); }
	public String asString() { throw new UnsupportedOperationException(); }
}
