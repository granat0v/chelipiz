package net.minecraft.network.handler;

import com.mojang.logging.LogUtils;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.MessageToByteEncoder;
import net.minecraft.network.ClientConnection;
import net.minecraft.network.listener.PacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import net.minecraft.network.state.NetworkState;
import net.minecraft.util.profiling.jfr.FlightProfiler;
import org.slf4j.Logger;

public class EncoderHandler<T> extends MessageToByteEncoder<Packet<T>> {
	private static Logger LOGGER;
	private NetworkState<T> state;
	public EncoderHandler(NetworkState<T> state) { throw new UnsupportedOperationException(); }
	protected void encode(ChannelHandlerContext context, Packet<T> packet, ByteBuf out) throws Exception { throw new UnsupportedOperationException(); }
	public EncoderHandler() {}
}
