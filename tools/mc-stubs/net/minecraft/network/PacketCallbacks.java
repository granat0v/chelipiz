package net.minecraft.network;

import com.mojang.logging.LogUtils;
import io.netty.channel.ChannelFutureListener;
import net.minecraft.network.packet.Packet;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.util.function.Supplier;

public class PacketCallbacks {
	private static Logger LOGGER;
	public static ChannelFutureListener always(Runnable action) { throw new UnsupportedOperationException(); }
	public static ChannelFutureListener of(Supplier< Packet<?>> fallbackPacket) { throw new UnsupportedOperationException(); }
}
