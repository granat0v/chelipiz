package net.minecraft.client.realms.task;

import com.mojang.logging.LogUtils;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.MessageScreen;
import net.minecraft.client.gui.screen.PopupScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.realms.RealmsClient;
import net.minecraft.client.realms.dto.RealmsServer;
import net.minecraft.client.realms.dto.RealmsServerAddress;
import net.minecraft.client.realms.exception.RealmsServiceException;
import net.minecraft.client.realms.exception.RetryCallException;
import net.minecraft.client.realms.gui.RealmsPopups;
import net.minecraft.client.realms.gui.screen.*;
import net.minecraft.client.resource.server.ServerResourcePackLoader;
import net.minecraft.text.Text;
import org.slf4j.Logger;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeoutException;
import java.util.function.Function;

public class RealmsPrepareConnectionTask extends LongRunningTask {
	private static Text APPLYING_PACK_TEXT;
	private static Logger LOGGER;
	private static Text TITLE;
	private RealmsServer server;
	private Screen lastScreen;
	public RealmsPrepareConnectionTask(Screen lastScreen, RealmsServer server) { throw new UnsupportedOperationException(); }
	public void run() { throw new UnsupportedOperationException(); }
	private static UUID getResourcePackId(RealmsServer server) { throw new UnsupportedOperationException(); }
	public Text getTitle() { throw new UnsupportedOperationException(); }
	private RealmsServerAddress join() throws RealmsServiceException, TimeoutException, CancellationException { throw new UnsupportedOperationException(); }
	public RealmsLongRunningMcoTaskScreen createConnectingScreen(RealmsServerAddress address) { throw new UnsupportedOperationException(); }
	private PopupScreen createResourcePackConfirmationScreen(RealmsServerAddress address, UUID id, Function<RealmsServerAddress, Screen> connectingScreenCreator) { throw new UnsupportedOperationException(); }
	private CompletableFuture<?> downloadResourcePack(RealmsServerAddress address, UUID id) { throw new UnsupportedOperationException(); }
	public RealmsPrepareConnectionTask() {}
}
