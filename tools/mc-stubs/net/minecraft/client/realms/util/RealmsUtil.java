package net.minecraft.client.realms.util;

import com.mojang.logging.LogUtils;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.PlayerSkinDrawer;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.realms.RealmsClient;
import net.minecraft.client.realms.exception.RealmsServiceException;
import net.minecraft.client.texture.PlayerSkinCache;
import net.minecraft.component.type.ProfileComponent;
import net.minecraft.text.Text;
import net.minecraft.util.Util;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.time.Instant;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;
import java.util.function.Function;

public class RealmsUtil {
	private static Logger LOGGER;
	private static Text NOW_TEXT;
	private static int SECONDS_PER_MINUTE;
	private static int SECONDS_PER_HOUR;
	private static int SECONDS_PER_DAY;
	public static Text convertToAgePresentation(long milliseconds) { throw new UnsupportedOperationException(); }
	public static Text convertToAgePresentation(Instant instant) { throw new UnsupportedOperationException(); }
	public static void drawPlayerHead(DrawContext context, int x, int y, int size, UUID playerUuid) { throw new UnsupportedOperationException(); }
	public static <T>CompletableFuture<T> runAsync(RealmsUtil.RealmsSupplier<T> supplier, Consumer<RealmsServiceException> errorCallback) { throw new UnsupportedOperationException(); }
	public static CompletableFuture<Void> runAsync(RealmsUtil.RealmsRunnable runnable, Consumer<RealmsServiceException> errorCallback) { throw new UnsupportedOperationException(); }
	public static Consumer<RealmsServiceException> openingScreen(Function<RealmsServiceException, Screen> screenCreator) { throw new UnsupportedOperationException(); }
	public static Consumer<RealmsServiceException> openingScreenAndLogging(Function<RealmsServiceException, Screen> screenCreator, String errorPrefix) { throw new UnsupportedOperationException(); }
	public interface RealmsRunnable extends RealmsUtil.RealmsSupplier<Void> {
		void accept(RealmsClient client) throws RealmsServiceException;
		default Void apply(RealmsClient client) throws RealmsServiceException { throw new UnsupportedOperationException(); }
	}
	public interface RealmsSupplier<T> {
		T apply(RealmsClient client) throws RealmsServiceException;
	}
}
