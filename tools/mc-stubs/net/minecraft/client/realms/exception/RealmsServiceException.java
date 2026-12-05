package net.minecraft.client.realms.exception;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.realms.RealmsError;

public class RealmsServiceException extends Exception {
	public RealmsError error;
	public RealmsServiceException(RealmsError error) { throw new UnsupportedOperationException(); }
	public String getMessage() { throw new UnsupportedOperationException(); }
	public RealmsServiceException() {}
}
