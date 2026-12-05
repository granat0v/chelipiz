package com.mojang.blaze3d.buffers;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.util.annotation.DeobfuscateClass;

public record GpuBufferSlice(GpuBuffer buffer, long offset, long length) {
	public GpuBufferSlice slice(long offset, long length) { throw new UnsupportedOperationException(); }
}
