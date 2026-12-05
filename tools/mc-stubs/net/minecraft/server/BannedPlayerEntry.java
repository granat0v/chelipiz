package net.minecraft.server;

import com.google.gson.JsonObject;
import net.minecraft.text.Text;
import org.jspecify.annotations.Nullable;
import java.util.Date;

public class BannedPlayerEntry extends BanEntry<PlayerConfigEntry> {
	private static Text UNKNOWN_PLAYER_TEXT;
	public BannedPlayerEntry(PlayerConfigEntry player) { throw new UnsupportedOperationException(); }
	public BannedPlayerEntry(PlayerConfigEntry player, Date created, String source, Date expiry, String reason) { throw new UnsupportedOperationException(); }
	public BannedPlayerEntry(JsonObject json) { throw new UnsupportedOperationException(); }
	protected void write(JsonObject json) { throw new UnsupportedOperationException(); }
	public Text toText() { throw new UnsupportedOperationException(); }
	public BannedPlayerEntry() {}
}
