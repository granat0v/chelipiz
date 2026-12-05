package net.minecraft.component.type;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;

public record UseEffectsComponent(boolean canSprint, boolean interactVibrations, float speedMultiplier) {
	public static UseEffectsComponent DEFAULT;
	public static Codec<UseEffectsComponent> CODEC;
	public static PacketCodec<ByteBuf, UseEffectsComponent> PACKET_CODEC;
}
