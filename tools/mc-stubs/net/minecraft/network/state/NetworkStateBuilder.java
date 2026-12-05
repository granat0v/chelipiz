package net.minecraft.network.state;

import io.netty.buffer.ByteBuf;
import net.minecraft.network.NetworkPhase;
import net.minecraft.network.NetworkSide;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.handler.PacketBundleHandler;
import net.minecraft.network.handler.SideValidatingDispatchingCodecBuilder;
import net.minecraft.network.listener.ClientPacketListener;
import net.minecraft.network.listener.PacketListener;
import net.minecraft.network.listener.ServerPacketListener;
import net.minecraft.network.packet.BundlePacket;
import net.minecraft.network.packet.BundleSplitterPacket;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketCodecModifier;
import net.minecraft.util.Unit;
import org.jspecify.annotations.Nullable;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;

public class NetworkStateBuilder<T, B, C> {
	public NetworkPhase phase;
	public NetworkSide side;
	private List<NetworkStateBuilder.PacketType<T, ?, B, C>> packetTypes;
	private PacketBundleHandler bundleHandler;
	public NetworkStateBuilder(NetworkPhase phase, NetworkSide side) { throw new UnsupportedOperationException(); }
	public <P extends Packet<? super T>>NetworkStateBuilder<T, B, C> add(net.minecraft.network.packet.PacketType<P> type, PacketCodec<? super B, P> codec) { throw new UnsupportedOperationException(); }
	public <P extends Packet<? super T>>NetworkStateBuilder<T, B, C> add(net.minecraft.network.packet.PacketType<P> type, PacketCodec<? super B, P> codec, PacketCodecModifier<B, P, C> modifier) { throw new UnsupportedOperationException(); }
	public <P extends BundlePacket<? super T>, D extends BundleSplitterPacket<? super T>>NetworkStateBuilder<T, B, C> addBundle(net.minecraft.network.packet.PacketType<P> id, Function<Iterable<Packet<? super T>>, P> bundler, D splitter) { throw new UnsupportedOperationException(); }
	PacketCodec<ByteBuf, Packet<? super T>> createCodec(Function<ByteBuf, B> bufUpgrader, List<NetworkStateBuilder.PacketType<T, ?, B, C>> types, C context) { throw new UnsupportedOperationException(); }
	private static NetworkState.Unbound createUnbound(NetworkPhase phase, NetworkSide side, List<? extends NetworkStateBuilder.PacketType<?, ?, ?, ?>> types) { throw new UnsupportedOperationException(); }
	public NetworkStateFactory<T, B> buildFactory(C context) { throw new UnsupportedOperationException(); }
	public ContextAwareNetworkStateFactory<T, B, C> buildContextAwareFactory() { throw new UnsupportedOperationException(); }
	private static <L extends PacketListener, B extends ByteBuf>NetworkStateFactory<L, B> build(NetworkPhase phase, NetworkSide side, Consumer<NetworkStateBuilder<L, B, Unit>> registrar) { throw new UnsupportedOperationException(); }
	public static <T extends ServerPacketListener, B extends ByteBuf>NetworkStateFactory<T, B> c2s(NetworkPhase phase, Consumer<NetworkStateBuilder<T, B, Unit>> registrar) { throw new UnsupportedOperationException(); }
	public static <T extends ClientPacketListener, B extends ByteBuf>NetworkStateFactory<T, B> s2c(NetworkPhase phase, Consumer<NetworkStateBuilder<T, B, Unit>> registrar) { throw new UnsupportedOperationException(); }
	private static <L extends PacketListener, B extends ByteBuf, C>ContextAwareNetworkStateFactory<L, B, C> buildContextAware(NetworkPhase phase, NetworkSide side, Consumer<NetworkStateBuilder<L, B, C>> registrar) { throw new UnsupportedOperationException(); }
	public static <T extends ServerPacketListener, B extends ByteBuf, C>ContextAwareNetworkStateFactory<T, B, C> contextAwareC2S(NetworkPhase phase, Consumer<NetworkStateBuilder<T, B, C>> registrar) { throw new UnsupportedOperationException(); }
	public static <T extends ClientPacketListener, B extends ByteBuf, C>ContextAwareNetworkStateFactory<T, B, C> contextAwareS2C(NetworkPhase phase, Consumer<NetworkStateBuilder<T, B, C>> registrar) { throw new UnsupportedOperationException(); }
	record NetworkStateImpl<L>(NetworkPhase id, NetworkSide side, PacketCodec<ByteBuf, Packet<? super L>> codec, PacketBundleHandler bundleHandler) implements NetworkState<L> {
	}
	record PacketType<T, P, B, C>(net.minecraft.network.packet.PacketType<P> type, PacketCodec<? super B, P> codec, PacketCodecModifier<B, P, C> modifier) {
		public void add(SideValidatingDispatchingCodecBuilder<ByteBuf, T> builder, Function<ByteBuf, B> bufUpgrader, C context) { throw new UnsupportedOperationException(); }
	}
	public NetworkStateBuilder() {}
}
