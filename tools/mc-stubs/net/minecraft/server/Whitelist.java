package net.minecraft.server;

import com.google.gson.JsonObject;
import net.minecraft.server.dedicated.management.listener.ManagementListener;
import java.io.File;
import java.util.Objects;

public class Whitelist extends ServerConfigList<PlayerConfigEntry, WhitelistEntry> {
	public Whitelist(File file, ManagementListener managementListener) { throw new UnsupportedOperationException(); }
	protected ServerConfigEntry<PlayerConfigEntry> fromJson(JsonObject json) { throw new UnsupportedOperationException(); }
	public boolean isAllowed(PlayerConfigEntry playerConfigEntry) { throw new UnsupportedOperationException(); }
	public boolean add(WhitelistEntry whitelistEntry) { throw new UnsupportedOperationException(); }
	public boolean remove(PlayerConfigEntry playerConfigEntry) { throw new UnsupportedOperationException(); }
	public void clear() { throw new UnsupportedOperationException(); }
	public String[] getNames() { throw new UnsupportedOperationException(); }
	protected String toString(PlayerConfigEntry playerConfigEntry) { throw new UnsupportedOperationException(); }
	public Whitelist() {}
}
