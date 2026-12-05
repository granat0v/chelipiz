package net.minecraft.network.packet.s2c.login;

import com.google.gson.JsonElement;
import com.mojang.serialization.JsonOps;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.network.listener.ClientLoginPacketListener;
import net.minecraft.network.packet.LoginPackets;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import net.minecraft.registry.DynamicRegistryManager;
import net.minecraft.registry.RegistryOps;
import net.minecraft.text.Text;
import net.minecraft.text.TextCodecs;

public record LoginDisconnectS2CPacket(Text reason) implements Packet<ClientLoginPacketListener> {
	private static RegistryOps<JsonElement> OPS;
	public static PacketCodec<ByteBuf, LoginDisconnectS2CPacket> CODEC;
	public PacketType<LoginDisconnectS2CPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ClientLoginPacketListener clientLoginPacketListener) { throw new UnsupportedOperationException(); }
}
