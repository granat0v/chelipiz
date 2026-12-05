package net.minecraft.network.encryption;

import java.security.SecureRandom;

public record BearerToken(String secretKey) {
	private static String ALLOWED_CHARS;
	private static int TOKEN_LENGTH;
	public static boolean isValid(String token) { throw new UnsupportedOperationException(); }
	public static String generate() { throw new UnsupportedOperationException(); }
}
