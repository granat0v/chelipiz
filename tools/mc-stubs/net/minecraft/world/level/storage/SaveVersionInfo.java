package net.minecraft.world.level.storage;

import com.mojang.serialization.Dynamic;
import com.mojang.serialization.OptionalDynamic;
import net.minecraft.SaveVersion;
import net.minecraft.SharedConstants;

public class SaveVersionInfo {
	private int levelFormatVersion;
	private long lastPlayed;
	private String versionName;
	private SaveVersion version;
	private boolean stable;
	public SaveVersionInfo(int levelFormatVersion, long lastPlayed, String versionName, int versionId, String series, boolean stable) { throw new UnsupportedOperationException(); }
	public static SaveVersionInfo fromDynamic(Dynamic<?> dynamic) { throw new UnsupportedOperationException(); }
	public int getLevelFormatVersion() { throw new UnsupportedOperationException(); }
	public long getLastPlayed() { throw new UnsupportedOperationException(); }
	public String getVersionName() { throw new UnsupportedOperationException(); }
	public SaveVersion getVersion() { throw new UnsupportedOperationException(); }
	public boolean isStable() { throw new UnsupportedOperationException(); }
	public SaveVersionInfo() {}
}
