package net.minecraft.client;

import com.mojang.logging.LogUtils;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.screen.DisconnectedScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.client.gui.screen.multiplayer.ConnectScreen;
import net.minecraft.client.gui.screen.multiplayer.MultiplayerScreen;
import net.minecraft.client.gui.screen.world.SelectWorldScreen;
import net.minecraft.client.network.ServerAddress;
import net.minecraft.client.network.ServerInfo;
import net.minecraft.client.option.ServerList;
import net.minecraft.client.realms.RealmsClient;
import net.minecraft.client.realms.dto.RealmsServer;
import net.minecraft.client.realms.dto.RealmsServerList;
import net.minecraft.client.realms.exception.RealmsServiceException;
import net.minecraft.client.realms.gui.screen.RealmsLongRunningMcoTaskScreen;
import net.minecraft.client.realms.gui.screen.RealmsMainScreen;
import net.minecraft.client.realms.task.RealmsPrepareConnectionTask;
import net.minecraft.client.resource.language.I18n;
import net.minecraft.text.Text;
import net.minecraft.util.StringHelper;
import net.minecraft.world.level.storage.LevelStorage;
import net.minecraft.world.level.storage.LevelSummary;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.util.List;
import java.util.concurrent.ExecutionException;

public class QuickPlay {
	private static Logger LOGGER;
	public static Text ERROR_TITLE;
	private static Text ERROR_INVALID_IDENTIFIER;
	private static Text ERROR_REALM_CONNECT;
	private static Text ERROR_REALM_PERMISSION;
	private static Text TO_TITLE;
	private static Text TO_WORLD;
	private static Text TO_REALMS;
	public static void startQuickPlay(MinecraftClient client, RunArgs.QuickPlayVariant variant, RealmsClient realmsClient) { throw new UnsupportedOperationException(); }
	private static String getLatestLevelName(LevelStorage storage) { throw new UnsupportedOperationException(); }
	private static void startSingleplayer(MinecraftClient client, String levelName) { throw new UnsupportedOperationException(); }
	private static void startMultiplayer(MinecraftClient client, String serverAddress) { throw new UnsupportedOperationException(); }
	private static void startRealms(MinecraftClient client, RealmsClient realmsClient, String realmId) { throw new UnsupportedOperationException(); }
}
