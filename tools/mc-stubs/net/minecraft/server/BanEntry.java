package net.minecraft.server;

import com.google.gson.JsonObject;
import net.minecraft.text.Text;
import org.jspecify.annotations.Nullable;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Objects;

public abstract class BanEntry<T> extends ServerConfigEntry<T> {
	public static SimpleDateFormat DATE_FORMAT;
	public static String FOREVER;
	protected Date creationDate;
	protected String source;
	protected Date expiryDate;
	protected String reason;
	public BanEntry(T key, Date creationDate, String source, Date expiryDate, String reason) { throw new UnsupportedOperationException(); }
	public BanEntry(T key, JsonObject json) { throw new UnsupportedOperationException(); }
	public Date getCreationDate() { throw new UnsupportedOperationException(); }
	public String getSource() { throw new UnsupportedOperationException(); }
	public Date getExpiryDate() { throw new UnsupportedOperationException(); }
	public String getReason() { throw new UnsupportedOperationException(); }
	public Text getReasonText() { throw new UnsupportedOperationException(); }
	public abstract Text toText();
	boolean isInvalid() { throw new UnsupportedOperationException(); }
	protected void write(JsonObject json) { throw new UnsupportedOperationException(); }
	public boolean equals(Object o) { throw new UnsupportedOperationException(); }
	public BanEntry() {}
}
