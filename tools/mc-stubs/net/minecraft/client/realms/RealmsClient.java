package net.minecraft.client.realms;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.mojang.logging.LogUtils;
import com.mojang.util.UndashedUuid;
import net.fabricmc.api.EnvType;
import net.minecraft.SharedConstants;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.realms.dto.*;
import net.minecraft.client.realms.exception.RealmsHttpException;
import net.minecraft.client.realms.exception.RealmsServiceException;
import net.minecraft.client.realms.exception.RetryCallException;
import net.minecraft.client.realms.gui.screen.RealmsMainScreen;
import net.minecraft.client.realms.util.UploadTokenCache;
import net.minecraft.util.LenientJsonParser;
import net.minecraft.util.Util;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;

public class RealmsClient {
	public static RealmsClient.Environment ENVIRONMENT;
	private static Logger LOGGER;
	private static RealmsClient instance;
	private CompletableFuture<Set<String>> featureFlagsFuture;
	private String sessionId;
	private String username;
	private MinecraftClient client;
	private static String WORLDS_ENDPOINT;
	private static String INVITES_ENDPOINT;
	private static String MCO_ENDPOINT;
	private static String SUBSCRIPTIONS_ENDPOINT;
	private static String ACTIVITIES_ENDPOINT;
	private static String OPS_ENDPOINT;
	private static String PING_STAT_ENDPOINT;
	private static String PREFERRED_REGIONS_ENDPOINT;
	private static String TRIAL_ENDPOINT;
	private static String NOTIFICATIONS_ENDPOINT;
	private static String FEATURE_ENDPOINT;
	private static String LIST_USER_WORLDS_OF_TYPE_ANY_ENDPOINT;
	private static String CREATE_PRERELEASE_REALM_ENDPOINT;
	private static String LIST_PRERELEASE_ELIGIBLE_WORLDS_ENDPOINT;
	private static String WORLD_INITIALIZE_ENDPOINT;
	private static String LIVEPLAYERLIST_ENDPOINT;
	private static String WORLD_ENDPOINT_2;
	private static String WORLD_PROFILE_ENDPOINT;
	private static String MINIGAMES_ENDPOINT;
	private static String AVAILABLE_ENDPOINT;
	private static String TEMPLATES_ENDPOINT;
	private static String JOIN_PC_ENDPOINT;
	private static String ID_ENDPOINT;
	private static String WORLD_ENDPOINT_3;
	private static String INVITE_ENDPOINT;
	private static String PENDING_ENDPOINT;
	private static String ACCEPT_INVITATION_ENDPOINT;
	private static String REJECT_INVITATION_ENDPOINT;
	private static String WORLD_ENDPOINT_4;
	private static String WORLD_CONFIGURATION_ENDPOINT;
	private static String WORLD_SLOT_ENDPOINT;
	private static String WORLD_OPEN_ENDPOINT;
	private static String WORLD_CLOSE_ENDPOINT;
	private static String WORLD_RESET_ENDPOINT;
	private static String WORLD_ENDPOINT_6;
	private static String WORLD_BACKUPS_ENDPOINT;
	private static String WORLD_SLOT_DOWNLOAD_ENDPOINT;
	private static String WORLD_BACKUPS_UPLOAD_ENDPOINT;
	private static String CLIENT_COMPATIBLE_ENDPOINT;
	private static String TOS_AGREED_ENDPOINT;
	private static String NEWS_ENDPOINT;
	private static String SEEN_ENDPOINT;
	private static String DISMISS_ENDPOINT;
	private static CheckedGson JSON;
	public static RealmsClient create() { throw new UnsupportedOperationException(); }
	public static RealmsClient createRealmsClient(MinecraftClient client) { throw new UnsupportedOperationException(); }
	public RealmsClient(String sessionId, String username, MinecraftClient client) { throw new UnsupportedOperationException(); }
	public Set<String> getFeatureFlags() { throw new UnsupportedOperationException(); }
	private Set<String> fetchFeatureFlags() { throw new UnsupportedOperationException(); }
	public RealmsServerList listWorlds() throws RealmsServiceException { throw new UnsupportedOperationException(); }
	public List<RealmsServer> getPrereleaseEligibleServers() throws RealmsServiceException { throw new UnsupportedOperationException(); }
	public RealmsServer createPrereleaseServer(Long parentWorldId) throws RealmsServiceException { throw new UnsupportedOperationException(); }
	public List<RealmsNotification> listNotifications() throws RealmsServiceException { throw new UnsupportedOperationException(); }
	private static JsonArray toJsonArray(List<UUID> uuids) { throw new UnsupportedOperationException(); }
	public void markNotificationsAsSeen(List<UUID> notifications) throws RealmsServiceException { throw new UnsupportedOperationException(); }
	public void dismissNotifications(List<UUID> notifications) throws RealmsServiceException { throw new UnsupportedOperationException(); }
	public RealmsServer getOwnWorld(long worldId) throws RealmsServiceException { throw new UnsupportedOperationException(); }
	public RealmsRegionDataList getRegionDataList() throws RealmsServiceException { throw new UnsupportedOperationException(); }
	public RealmsServerPlayerList getLiveStats() throws RealmsServiceException { throw new UnsupportedOperationException(); }
	public RealmsServerAddress join(long worldId) throws RealmsServiceException { throw new UnsupportedOperationException(); }
	public void initializeWorld(long worldId, String name, String motd) throws RealmsServiceException { throw new UnsupportedOperationException(); }
	public boolean mcoEnabled() throws RealmsServiceException { throw new UnsupportedOperationException(); }
	public RealmsClient.CompatibleVersionResponse clientCompatible() throws RealmsServiceException { throw new UnsupportedOperationException(); }
	public void uninvite(long worldId, UUID profileUuid) throws RealmsServiceException { throw new UnsupportedOperationException(); }
	public void uninviteMyselfFrom(long worldId) throws RealmsServiceException { throw new UnsupportedOperationException(); }
	public List<PlayerInfo> invite(long worldId, String profileName) throws RealmsServiceException { throw new UnsupportedOperationException(); }
	public BackupList backupsFor(long worldId) throws RealmsServiceException { throw new UnsupportedOperationException(); }
	public void configure(long worldId, String name, String description, RealmsRegionSelectionPreference regionSelectionPreference, int slotId, RealmsWorldOptions options, List<RealmsSettingDto> settings) throws RealmsServiceException { throw new UnsupportedOperationException(); }
	public void updateSlot(long worldId, int slot, RealmsWorldOptions options, List<RealmsSettingDto> settings) throws RealmsServiceException { throw new UnsupportedOperationException(); }
	public boolean switchSlot(long worldId, int slot) throws RealmsServiceException { throw new UnsupportedOperationException(); }
	public void restoreWorld(long worldId, String backupId) throws RealmsServiceException { throw new UnsupportedOperationException(); }
	public WorldTemplatePaginatedList fetchWorldTemplates(int page, int pageSize, RealmsServer.WorldType type) throws RealmsServiceException { throw new UnsupportedOperationException(); }
	public Boolean putIntoMinigameMode(long worldId, String minigameId) throws RealmsServiceException { throw new UnsupportedOperationException(); }
	public Ops op(long worldId, UUID profileUuid) throws RealmsServiceException { throw new UnsupportedOperationException(); }
	public Ops deop(long worldId, UUID profileUuid) throws RealmsServiceException { throw new UnsupportedOperationException(); }
	public Boolean open(long worldId) throws RealmsServiceException { throw new UnsupportedOperationException(); }
	public Boolean close(long worldId) throws RealmsServiceException { throw new UnsupportedOperationException(); }
	public Boolean resetWorldWithTemplate(long worldId, String worldTemplateId) throws RealmsServiceException { throw new UnsupportedOperationException(); }
	public Subscription subscriptionFor(long worldId) throws RealmsServiceException { throw new UnsupportedOperationException(); }
	public int pendingInvitesCount() throws RealmsServiceException { throw new UnsupportedOperationException(); }
	public PendingInvitesList pendingInvites() throws RealmsServiceException { throw new UnsupportedOperationException(); }
	private boolean isOwnerBlocked(PendingInvite invite) { throw new UnsupportedOperationException(); }
	public void acceptInvitation(String invitationId) throws RealmsServiceException { throw new UnsupportedOperationException(); }
	public WorldDownload download(long worldId, int slotId) throws RealmsServiceException { throw new UnsupportedOperationException(); }
	public UploadInfo upload(long worldId) throws RealmsServiceException { throw new UnsupportedOperationException(); }
	public void rejectInvitation(String invitationId) throws RealmsServiceException { throw new UnsupportedOperationException(); }
	public void agreeToTos() throws RealmsServiceException { throw new UnsupportedOperationException(); }
	public RealmsNews getNews() throws RealmsServiceException { throw new UnsupportedOperationException(); }
	public void sendPingResults(PingResult pingResult) throws RealmsServiceException { throw new UnsupportedOperationException(); }
	public Boolean trialAvailable() throws RealmsServiceException { throw new UnsupportedOperationException(); }
	public void deleteWorld(long worldId) throws RealmsServiceException { throw new UnsupportedOperationException(); }
	private String url(String path) throws RealmsServiceException { throw new UnsupportedOperationException(); }
	private String url(String path, String queryString) { throw new UnsupportedOperationException(); }
	private static String url(String path, String queryString, boolean aks) { throw new UnsupportedOperationException(); }
	private String execute(Request<?> r) throws RealmsServiceException { throw new UnsupportedOperationException(); }
	public static enum CompatibleVersionResponse {
		COMPATIBLE, OUTDATED, OTHER;
	}
	public static enum Environment {
		PRODUCTION, STAGE, LOCAL;
		Environment() {}
		public String baseUrl;
		public String aksUrl;
		public String protocol;
		Environment(String baseUrl, String aksUrl, String protocol) { throw new UnsupportedOperationException(); }
		public static Optional<RealmsClient.Environment> fromName(String name) { throw new UnsupportedOperationException(); }
	}
	public RealmsClient() {}
}
