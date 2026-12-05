package net.minecraft.util.math;

import com.mojang.serialization.Codec;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.util.Util;
import java.util.List;

public record EulerAngle(float pitch, float yaw, float roll) {
	public static Codec<EulerAngle> CODEC;
	public static PacketCodec<ByteBuf, EulerAngle> PACKET_CODEC;
	private static boolean isFinite(float value) { throw new UnsupportedOperationException(); }
}
