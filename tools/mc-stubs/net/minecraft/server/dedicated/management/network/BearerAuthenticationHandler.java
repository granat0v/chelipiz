package net.minecraft.server.dedicated.management.network;

import com.google.common.collect.Sets;
import com.mojang.logging.LogUtils;
import io.netty.buffer.Unpooled;
import io.netty.channel.ChannelDuplexHandler;
import io.netty.channel.ChannelHandler.Sharable;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPromise;
import io.netty.handler.codec.http.*;
import io.netty.util.AttributeKey;
import net.minecraft.network.encryption.BearerToken;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Set;

public class BearerAuthenticationHandler extends ChannelDuplexHandler {
	private Logger LOGGER;
	private static AttributeKey<Boolean> AUTHENTICATED_KEY;
	private static AttributeKey<Boolean> WEBSOCKET_AUTH_ALLOWED_KEY;
	private static String PROTOCOL;
	private static String PROTOCOL_PREFIX;
	public static String BEARER_PREFIX;
	private BearerToken token;
	private Set<String> allowedOrigins;
	public BearerAuthenticationHandler(BearerToken token, String allowedOrigins) { throw new UnsupportedOperationException(); }
	public void channelRead(ChannelHandlerContext context, Object object) throws Exception { throw new UnsupportedOperationException(); }
	public void write(ChannelHandlerContext context, Object value, ChannelPromise promise) throws Exception { throw new UnsupportedOperationException(); }
	private BearerAuthenticationHandler.Result authenticate(HttpRequest request) { throw new UnsupportedOperationException(); }
	private boolean isOriginAllowed(HttpRequest request) { throw new UnsupportedOperationException(); }
	private String getBearerToken(HttpRequest request) { throw new UnsupportedOperationException(); }
	private String getProtocolToken(HttpRequest request) { throw new UnsupportedOperationException(); }
	public boolean tokenMatches(String requestToken) { throw new UnsupportedOperationException(); }
	private String getHostAddress(ChannelHandlerContext context) { throw new UnsupportedOperationException(); }
	private void sendUnauthorizedError(ChannelHandlerContext context, String message) { throw new UnsupportedOperationException(); }
	static class Result {
		private boolean successful;
		private String message;
		private boolean mustReturnProtocol;
		public Result(boolean successful, String message, boolean mustReturnProtocol) { throw new UnsupportedOperationException(); }
		public static BearerAuthenticationHandler.Result success() { throw new UnsupportedOperationException(); }
		public static BearerAuthenticationHandler.Result success(boolean mustReturnProtocol) { throw new UnsupportedOperationException(); }
		public static BearerAuthenticationHandler.Result failure(String message) { throw new UnsupportedOperationException(); }
		public boolean isSuccessful() { throw new UnsupportedOperationException(); }
		public String getMessage() { throw new UnsupportedOperationException(); }
		public boolean mustReturnProtocol() { throw new UnsupportedOperationException(); }
		public Result() {}
	}
	public BearerAuthenticationHandler() {}
}
