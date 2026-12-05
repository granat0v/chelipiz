package net.minecraft.client.realms.exception;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.realms.RealmsError;

public class RetryCallException extends RealmsServiceException {
	public static int DEFAULT_DELAY_SECONDS;
	public int delaySeconds;
	public RetryCallException(int delaySeconds, int httpResultCode) { throw new UnsupportedOperationException(); }
	public RetryCallException() {}
}
