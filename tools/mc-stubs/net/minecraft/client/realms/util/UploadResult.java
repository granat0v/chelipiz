package net.minecraft.client.realms.util;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import org.jspecify.annotations.Nullable;

public record UploadResult(int statusCode, String errorMessage) {
	public String getErrorMessage() { throw new UnsupportedOperationException(); }
	public static class Builder {
		private int statusCode;
		private String errorMessage;
		public UploadResult.Builder withStatusCode(int statusCode) { throw new UnsupportedOperationException(); }
		public UploadResult.Builder withErrorMessage(String errorMessage) { throw new UnsupportedOperationException(); }
		public UploadResult build() { throw new UnsupportedOperationException(); }
	}
}
