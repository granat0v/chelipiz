package net.minecraft.client.util;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

public interface MonitorFactory {
	Monitor createMonitor(long pointer);
}
