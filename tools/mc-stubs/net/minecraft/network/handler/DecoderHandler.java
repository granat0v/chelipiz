package net.minecraft.network.handler;

import com.mojang.logging.LogUtils;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.ByteToMessageDecoder;
import net.minecraft.network.ClientConnection;
import net.minecraft.network.listener.PacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import net.minecraft.network.state.NetworkState;
import net.minecraft.util.profiling.jfr.FlightProfiler;
import org.slf4j.Logger;
import java.io.IOException;
import java.util.List;

public class DecoderHandler<T> extends ByteToMessageDecoder implements NetworkStateTransitionHandler {
	private static Logger LOGGER;
	private NetworkState<T> state;
	public DecoderHandler(NetworkState<T> state) { throw new UnsupportedOperationException(); }
	protected void decode(ChannelHandlerContext context, ByteBuf buf, List<Object> out) throws Exception { throw new UnsupportedOperationException(); }
	public DecoderHandler() {}
}
