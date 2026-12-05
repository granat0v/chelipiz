package net.minecraft.client.session.report;

import com.mojang.authlib.yggdrasil.request.AbuseReportRequest.ClientInfo;
import com.mojang.authlib.yggdrasil.request.AbuseReportRequest.RealmInfo;
import com.mojang.authlib.yggdrasil.request.AbuseReportRequest.ThirdPartyServerInfo;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.SharedConstants;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.realms.dto.RealmsServer;
import org.jspecify.annotations.Nullable;
import java.util.Locale;

public record ReporterEnvironment(String clientVersion, ReporterEnvironment.Server server) {
	public static ReporterEnvironment ofIntegratedServer() { throw new UnsupportedOperationException(); }
	public static ReporterEnvironment ofThirdPartyServer(String ip) { throw new UnsupportedOperationException(); }
	public static ReporterEnvironment ofRealm(RealmsServer server) { throw new UnsupportedOperationException(); }
	public static ReporterEnvironment ofServer(ReporterEnvironment.Server server) { throw new UnsupportedOperationException(); }
	public ClientInfo toClientInfo() { throw new UnsupportedOperationException(); }
	public ThirdPartyServerInfo toThirdPartyServerInfo() { throw new UnsupportedOperationException(); }
	public RealmInfo toRealmInfo() { throw new UnsupportedOperationException(); }
	private static String getVersion() { throw new UnsupportedOperationException(); }
	public interface Server {
		record Realm(long realmId, int slotId) implements ReporterEnvironment.Server {
		}
		record ThirdParty(String ip) implements ReporterEnvironment.Server {
		}
	}
}
