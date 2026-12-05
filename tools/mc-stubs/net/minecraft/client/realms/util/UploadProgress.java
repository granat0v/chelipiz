package net.minecraft.client.realms.util;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.util.Util;

public class UploadProgress {
	private long bytesWritten;
	private long totalBytes;
	private long startTimeMs;
	private long lastBytesWritten;
	private long bytesPerSecond;
	public void setTotalBytes(long totalBytes) { throw new UnsupportedOperationException(); }
	public void clear() { throw new UnsupportedOperationException(); }
	public long getTotalBytes() { throw new UnsupportedOperationException(); }
	public long getBytesWritten() { throw new UnsupportedOperationException(); }
	public void addBytesWritten(long bytesWritten) { throw new UnsupportedOperationException(); }
	public boolean hasWrittenBytes() { throw new UnsupportedOperationException(); }
	public boolean hasWrittenAllBytes() { throw new UnsupportedOperationException(); }
	public double getFractionBytesWritten() { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public long getBytesPerSecond() { throw new UnsupportedOperationException(); }
}
