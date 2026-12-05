package net.minecraft.component.type;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.util.SwingAnimationType;
import net.minecraft.util.dynamic.Codecs;

public record SwingAnimationComponent(SwingAnimationType type, int duration) {
	public static SwingAnimationComponent DEFAULT;
	public static Codec<SwingAnimationComponent> CODEC;
	public static PacketCodec<ByteBuf, SwingAnimationComponent> PACKET_CODEC;
}
