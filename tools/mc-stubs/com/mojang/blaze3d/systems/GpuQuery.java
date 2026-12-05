package com.mojang.blaze3d.systems;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.util.annotation.DeobfuscateClass;
import java.util.OptionalLong;

public interface GpuQuery extends AutoCloseable {
	OptionalLong getValue();
	void close();
}
