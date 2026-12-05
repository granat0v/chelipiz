package net.minecraft.client.realms;

import com.google.common.base.Strings;
import com.google.gson.JsonObject;
import com.mojang.logging.LogUtils;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.realms.exception.RealmsHttpException;
import net.minecraft.client.resource.language.I18n;
import net.minecraft.text.Text;
import net.minecraft.util.JsonHelper;
import net.minecraft.util.LenientJsonParser;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.util.Locale;

public interface RealmsError {
	public static final Text NO_DETAILS_TEXT = null;
	public static final Logger LOGGER = null;
	int getErrorCode();
	Text getText();
	String getErrorMessage();
	static RealmsError ofHttp(int statusCode, String response) { throw new UnsupportedOperationException(); }
	public record AuthenticationError(String message) implements RealmsError {
		public static int ERROR_CODE;
		public int getErrorCode() { throw new UnsupportedOperationException(); }
		public Text getText() { throw new UnsupportedOperationException(); }
		public String getErrorMessage() { throw new UnsupportedOperationException(); }
	}
	public record DetailedHttpError(int httpCode, int code, String reason, String message) implements RealmsError {
		public int getErrorCode() { throw new UnsupportedOperationException(); }
		public Text getText() { throw new UnsupportedOperationException(); }
		public String getErrorMessage() { throw new UnsupportedOperationException(); }
	}
	public record RawHttpPayloadError(int httpCode, String payload) implements RealmsError {
		public int getErrorCode() { throw new UnsupportedOperationException(); }
		public Text getText() { throw new UnsupportedOperationException(); }
		public String getErrorMessage() { throw new UnsupportedOperationException(); }
	}
	public record SimpleHttpError(int httpCode, Text payload) implements RealmsError {
		public static RealmsError.SimpleHttpError SERVICE_BUSY;
		public static Text RETRY_TEXT;
		public static String BODY_HTML_OPENING_TAG;
		public static String BODY_HTML_CLOSING_TAG;
		public static RealmsError.SimpleHttpError unknownCompatibility(String response) { throw new UnsupportedOperationException(); }
		public static RealmsError.SimpleHttpError configurationError() { throw new UnsupportedOperationException(); }
		public static RealmsError.SimpleHttpError connectivity(RealmsHttpException exception) { throw new UnsupportedOperationException(); }
		public static RealmsError.SimpleHttpError retryable(int statusCode) { throw new UnsupportedOperationException(); }
		public static RealmsError.SimpleHttpError statusCodeOnly(int statusCode) { throw new UnsupportedOperationException(); }
		public static RealmsError.SimpleHttpError unreadableHtmlBody(int statusCode, String html) { throw new UnsupportedOperationException(); }
		public int getErrorCode() { throw new UnsupportedOperationException(); }
		public Text getText() { throw new UnsupportedOperationException(); }
		public String getErrorMessage() { throw new UnsupportedOperationException(); }
	}
}
