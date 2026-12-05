package net.minecraft.network.state;

import io.netty.buffer.ByteBuf;
import net.minecraft.network.NetworkPhase;
import net.minecraft.network.NetworkSide;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.handler.PacketBundleHandler;
import net.minecraft.network.listener.PacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import net.minecraft.util.annotation.Debug;
import org.jspecify.annotations.Nullable;

public interface NetworkState<T> {
	NetworkPhase id();
	NetworkSide side();
	PacketCodec<ByteBuf, Packet<? super T>> codec();
	PacketBundleHandler bundleHandler();
	interface Factory {
		NetworkState.Unbound buildUnbound();
	}
	interface Unbound {
		NetworkPhase phase();
		NetworkSide side();
		void forEachPacketType(NetworkState.Unbound.PacketTypeConsumer callback);
		interface PacketTypeConsumer {
			void accept(PacketType<?> type, int protocolId);
		}
	}
}
