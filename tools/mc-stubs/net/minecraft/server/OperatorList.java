package net.minecraft.server;

import com.google.gson.JsonObject;
import net.minecraft.server.dedicated.management.listener.ManagementListener;
import java.io.File;
import java.util.Objects;

public class OperatorList extends ServerConfigList<PlayerConfigEntry, OperatorEntry> {
	public OperatorList(File file, ManagementListener managementListener) { throw new UnsupportedOperationException(); }
	protected ServerConfigEntry<PlayerConfigEntry> fromJson(JsonObject json) { throw new UnsupportedOperationException(); }
	public String[] getNames() { throw new UnsupportedOperationException(); }
	public boolean add(OperatorEntry entry) { throw new UnsupportedOperationException(); }
	public boolean remove(PlayerConfigEntry player) { throw new UnsupportedOperationException(); }
	public void clear() { throw new UnsupportedOperationException(); }
	public boolean canBypassPlayerLimit(PlayerConfigEntry player) { throw new UnsupportedOperationException(); }
	protected String toString(PlayerConfigEntry player) { throw new UnsupportedOperationException(); }
	public OperatorList() {}
}
