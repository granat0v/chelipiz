package net.minecraft.network.packet.c2s.play;

import io.netty.buffer.ByteBuf;
import net.minecraft.block.entity.TestInstanceBlockEntity;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.network.listener.ServerPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import net.minecraft.network.packet.PlayPackets;
import net.minecraft.registry.RegistryKey;
import net.minecraft.test.TestInstance;
import net.minecraft.util.BlockRotation;
import net.minecraft.util.function.ValueLists;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3i;
import java.util.Optional;
import java.util.function.IntFunction;

public record TestInstanceBlockActionC2SPacket(BlockPos pos, TestInstanceBlockActionC2SPacket.Action action, TestInstanceBlockEntity.Data data) implements Packet<ServerPlayPacketListener> {
	public static PacketCodec<RegistryByteBuf, TestInstanceBlockActionC2SPacket> CODEC;
	public PacketType<TestInstanceBlockActionC2SPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ServerPlayPacketListener serverPlayPacketListener) { throw new UnsupportedOperationException(); }
	public static enum Action {
		INIT, QUERY, SET, RESET, SAVE, EXPORT, RUN;
		Action() {}
		private static IntFunction<TestInstanceBlockActionC2SPacket.Action> INDEX_MAPPER;
		public static PacketCodec<ByteBuf, TestInstanceBlockActionC2SPacket.Action> CODEC;
		private int index;
		Action(int index) { throw new UnsupportedOperationException(); }
	}
}
