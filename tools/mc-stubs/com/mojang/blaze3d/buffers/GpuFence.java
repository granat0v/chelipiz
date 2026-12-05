package com.mojang.blaze3d.buffers;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.util.annotation.DeobfuscateClass;

public interface GpuFence extends AutoCloseable {
	void close();
	boolean awaitCompletion(long timeoutNanos);
}
