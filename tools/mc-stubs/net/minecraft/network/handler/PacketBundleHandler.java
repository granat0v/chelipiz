package net.minecraft.network.handler;

import net.minecraft.network.listener.PacketListener;
import net.minecraft.network.packet.BundlePacket;
import net.minecraft.network.packet.BundleSplitterPacket;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import org.jspecify.annotations.Nullable;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;

public interface PacketBundleHandler {
	public static final int MAX_PACKETS = 0;
	static <T extends PacketListener, P extends BundlePacket<? super T>>PacketBundleHandler create(PacketType<P> id, Function<Iterable<Packet<? super T>>, P> bundleFunction, BundleSplitterPacket<? super T> splitter) { throw new UnsupportedOperationException(); }
	void forEachPacket(Packet<?> packet, Consumer<Packet<?>> consumer);
	PacketBundleHandler.Bundler createBundler(Packet<?> splitter);
	interface Bundler {
		Packet<?> add(Packet<?> packet);
	}
}
