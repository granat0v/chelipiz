package net.minecraft.component.type;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.util.dynamic.Codecs;

public record WeaponComponent(int itemDamagePerAttack, float disableBlockingForSeconds) {
	public static float AXE_DISABLE_BLOCKING_FOR_SECONDS;
	public static Codec<WeaponComponent> CODEC;
	public static PacketCodec<RegistryByteBuf, WeaponComponent> PACKET_CODEC;
}
