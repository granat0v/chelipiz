package net.minecraft.sound;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryElementCodec;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Identifier;
import java.util.Optional;

public record SoundEvent(Identifier id, Optional<Float> fixedRange) {
	private static float BASE_DISTANCE;
	public static Codec<SoundEvent> CODEC;
	public static Codec<RegistryEntry<SoundEvent>> ENTRY_CODEC;
	public static PacketCodec<ByteBuf, SoundEvent> PACKET_CODEC;
	public static PacketCodec<RegistryByteBuf, RegistryEntry<SoundEvent>> ENTRY_PACKET_CODEC;
	public static SoundEvent of(Identifier id) { throw new UnsupportedOperationException(); }
	public static SoundEvent of(Identifier id, float fixedRange) { throw new UnsupportedOperationException(); }
	public float getDistanceToTravel(float volume) { throw new UnsupportedOperationException(); }
	private static SoundEvent of(Identifier id, Optional<Float> fixedRange) { throw new UnsupportedOperationException(); }
}
