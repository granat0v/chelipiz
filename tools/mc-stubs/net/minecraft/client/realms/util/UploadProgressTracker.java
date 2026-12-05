package net.minecraft.client.realms.util;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

public interface UploadProgressTracker {
	UploadProgress getUploadProgress();
	void updateProgressDisplay();
	static UploadProgressTracker create() { throw new UnsupportedOperationException(); }
}
