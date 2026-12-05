package com.mojang.blaze3d.pipeline;

import com.mojang.blaze3d.platform.DestFactor;
import com.mojang.blaze3d.platform.SourceFactor;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.util.annotation.DeobfuscateClass;

public record BlendFunction(SourceFactor sourceColor, DestFactor destColor, SourceFactor sourceAlpha, DestFactor destAlpha) {
	public static BlendFunction LIGHTNING;
	public static BlendFunction GLINT;
	public static BlendFunction OVERLAY;
	public static BlendFunction TRANSLUCENT;
	public static BlendFunction TRANSLUCENT_PREMULTIPLIED_ALPHA;
	public static BlendFunction ADDITIVE;
	public static BlendFunction ENTITY_OUTLINE_BLIT;
	public static BlendFunction INVERT;
}
