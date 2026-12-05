package net.minecraft.client.realms;

import com.mojang.logging.LogUtils;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.SharedConstants;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.realms.exception.RealmsServiceException;
import net.minecraft.client.realms.gui.screen.RealmsClientIncompatibleScreen;
import net.minecraft.client.realms.gui.screen.RealmsGenericErrorScreen;
import net.minecraft.client.realms.gui.screen.RealmsParentalConsentScreen;
import net.minecraft.text.Text;
import net.minecraft.util.Util;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.util.Objects;
import java.util.concurrent.CompletableFuture;

public class RealmsAvailability {
	private static Logger LOGGER;
	private static int HTTP_UNAUTHORIZED;
	private static CompletableFuture<RealmsAvailability.Info> currentFuture;
	public static CompletableFuture<RealmsAvailability.Info> check() { throw new UnsupportedOperationException(); }
	private static boolean wasUnsuccessful(CompletableFuture<RealmsAvailability.Info> future) { throw new UnsupportedOperationException(); }
	private static CompletableFuture<RealmsAvailability.Info> checkInternal() { throw new UnsupportedOperationException(); }
	public record Info(RealmsAvailability.Type type, RealmsServiceException exception) {
		public Screen createScreen(Screen parent) { throw new UnsupportedOperationException(); }
	}
	public enum Type {
		SUCCESS, INCOMPATIBLE_CLIENT, NEEDS_PARENTAL_CONSENT, AUTHENTICATION_ERROR, UNEXPECTED_ERROR;
	}
}
