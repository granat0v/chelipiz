package net.minecraft;

import net.minecraft.resource.PackVersion;
import net.minecraft.resource.ResourceType;
import java.util.Date;

public interface GameVersion {
	SaveVersion dataVersion();
	String id();
	String name();
	int protocolVersion();
	PackVersion packVersion(ResourceType type);
	Date buildTime();
	boolean stable();
	record Impl(String id, String name, SaveVersion dataVersion, int protocolVersion, PackVersion resourcePackVersion, PackVersion datapackVersion, Date buildTime, boolean stable) implements GameVersion {
		public PackVersion packVersion(ResourceType type) { throw new UnsupportedOperationException(); }
	}
}
