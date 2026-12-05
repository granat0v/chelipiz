package net.minecraft.server;

import com.google.gson.JsonObject;
import net.minecraft.text.Text;
import org.jspecify.annotations.Nullable;
import java.util.Date;

public class BannedIpEntry extends BanEntry<String> {
	public BannedIpEntry(String ip) { throw new UnsupportedOperationException(); }
	public BannedIpEntry(String ip, Date created, String source, Date expiry, String reason) { throw new UnsupportedOperationException(); }
	public BannedIpEntry(JsonObject json) { throw new UnsupportedOperationException(); }
	private static String readIp(JsonObject json) { throw new UnsupportedOperationException(); }
	public Text toText() { throw new UnsupportedOperationException(); }
	protected void write(JsonObject json) { throw new UnsupportedOperationException(); }
	public BannedIpEntry() {}
}
