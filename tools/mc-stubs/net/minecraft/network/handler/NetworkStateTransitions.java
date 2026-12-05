package net.minecraft.network.handler;

import io.netty.buffer.ByteBuf;
import io.netty.channel.*;
import io.netty.handler.codec.DecoderException;
import io.netty.handler.codec.EncoderException;
import io.netty.util.ReferenceCountUtil;
import net.minecraft.network.listener.PacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.state.NetworkState;

public class NetworkStateTransitions {
	public static <T extends PacketListener>NetworkStateTransitions.DecoderTransitioner decoderTransitioner(NetworkState<T> newState) { throw new UnsupportedOperationException(); }
	private static NetworkStateTransitions.DecoderTransitioner decoderSwapper(ChannelInboundHandler newDecoder) { throw new UnsupportedOperationException(); }
	public static <T extends PacketListener>NetworkStateTransitions.EncoderTransitioner encoderTransitioner(NetworkState<T> newState) { throw new UnsupportedOperationException(); }
	private static NetworkStateTransitions.EncoderTransitioner encoderSwapper(ChannelOutboundHandler newEncoder) { throw new UnsupportedOperationException(); }
	public interface DecoderTransitioner {
		void run(ChannelHandlerContext context);
		default NetworkStateTransitions.DecoderTransitioner andThen(NetworkStateTransitions.DecoderTransitioner next) { throw new UnsupportedOperationException(); }
	}
	public interface EncoderTransitioner {
		void run(ChannelHandlerContext context);
		default NetworkStateTransitions.EncoderTransitioner andThen(NetworkStateTransitions.EncoderTransitioner next) { throw new UnsupportedOperationException(); }
	}
	public static class InboundConfigurer extends ChannelDuplexHandler {
		public void channelRead(ChannelHandlerContext context, Object received) { throw new UnsupportedOperationException(); }
		public void write(ChannelHandlerContext context, Object received, ChannelPromise promise) throws Exception { throw new UnsupportedOperationException(); }
	}
	public static class OutboundConfigurer extends ChannelOutboundHandlerAdapter {
		public void write(ChannelHandlerContext context, Object received, ChannelPromise promise) throws Exception { throw new UnsupportedOperationException(); }
	}
}
