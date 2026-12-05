package net.minecraft.network.listener;

import com.mojang.logging.LogUtils;
import net.minecraft.network.packet.Packet;
import net.minecraft.util.crash.CrashException;
import org.slf4j.Logger;

public interface ServerCrashSafePacketListener extends ServerPacketListener {
	public static final Logger LOGGER = null;
	default void onPacketException(Packet packet, Exception exception) throws CrashException { throw new UnsupportedOperationException(); }
}
