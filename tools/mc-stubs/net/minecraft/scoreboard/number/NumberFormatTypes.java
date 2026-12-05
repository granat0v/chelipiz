package net.minecraft.scoreboard.number;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKeys;
import java.util.Optional;

public class NumberFormatTypes {
	public static MapCodec<NumberFormat> REGISTRY_CODEC;
	public static Codec<NumberFormat> CODEC;
	public static PacketCodec<RegistryByteBuf, NumberFormat> PACKET_CODEC;
	public static PacketCodec<RegistryByteBuf, Optional<NumberFormat>> OPTIONAL_PACKET_CODEC;
	public static NumberFormatType<?> registerAndGetDefault(Registry<NumberFormatType<?>> registry) { throw new UnsupportedOperationException(); }
}
