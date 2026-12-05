package net.minecraft.network;

import com.mojang.logging.LogUtils;
import net.minecraft.network.packet.s2c.common.DisconnectS2CPacket;
import net.minecraft.text.Text;
import org.slf4j.Logger;

public class RateLimitedConnection extends ClientConnection {
	private static Logger LOGGER;
	private static Text RATE_LIMIT_EXCEEDED_MESSAGE;
	private int rateLimit;
	public RateLimitedConnection(int rateLimit) { throw new UnsupportedOperationException(); }
	protected void updateStats() { throw new UnsupportedOperationException(); }
	public RateLimitedConnection() {}
}
