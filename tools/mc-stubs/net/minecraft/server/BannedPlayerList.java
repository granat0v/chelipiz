package net.minecraft.server;

import com.google.gson.JsonObject;
import net.minecraft.server.dedicated.management.listener.ManagementListener;
import java.io.File;
import java.util.Objects;

public class BannedPlayerList extends ServerConfigList<PlayerConfigEntry, BannedPlayerEntry> {
	public BannedPlayerList(File file, ManagementListener managementListener) { throw new UnsupportedOperationException(); }
	protected ServerConfigEntry<PlayerConfigEntry> fromJson(JsonObject json) { throw new UnsupportedOperationException(); }
	public boolean contains(PlayerConfigEntry player) { throw new UnsupportedOperationException(); }
	public String[] getNames() { throw new UnsupportedOperationException(); }
	public boolean add(BannedPlayerEntry entry) { throw new UnsupportedOperationException(); }
	public boolean remove(PlayerConfigEntry player) { throw new UnsupportedOperationException(); }
	public void clear() { throw new UnsupportedOperationException(); }
	protected String toString(PlayerConfigEntry player) { throw new UnsupportedOperationException(); }
	public BannedPlayerList() {}
}
