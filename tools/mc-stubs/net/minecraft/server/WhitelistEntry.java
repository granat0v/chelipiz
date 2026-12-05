package net.minecraft.server;

import com.google.gson.JsonObject;

public class WhitelistEntry extends ServerConfigEntry<PlayerConfigEntry> {
	public WhitelistEntry(PlayerConfigEntry player) { throw new UnsupportedOperationException(); }
	public WhitelistEntry(JsonObject json) { throw new UnsupportedOperationException(); }
	protected void write(JsonObject json) { throw new UnsupportedOperationException(); }
	public WhitelistEntry() {}
}
