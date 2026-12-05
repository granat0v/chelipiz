package net.minecraft.client.session;

import com.mojang.util.UndashedUuid;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import java.util.Optional;
import java.util.UUID;

public class Session {
	private String username;
	private UUID uuid;
	private String accessToken;
	private Optional<String> xuid;
	private Optional<String> clientId;
	public Session(String username, UUID uuid, String accessToken, Optional<String> xuid, Optional<String> clientId) { throw new UnsupportedOperationException(); }
	public String getSessionId() { throw new UnsupportedOperationException(); }
	public UUID getUuidOrNull() { throw new UnsupportedOperationException(); }
	public String getUsername() { throw new UnsupportedOperationException(); }
	public String getAccessToken() { throw new UnsupportedOperationException(); }
	public Optional<String> getClientId() { throw new UnsupportedOperationException(); }
	public Optional<String> getXuid() { throw new UnsupportedOperationException(); }
	public Session() {}
}
