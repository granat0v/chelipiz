package net.minecraft.client.option;

import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.serialization.Codec;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.GpuDeviceInfo;
import net.minecraft.client.gui.screen.option.GameOptionsScreen;
import net.minecraft.client.render.ChunkBuilderMode;
import net.minecraft.particle.ParticlesMode;
import net.minecraft.util.StringIdentifiable;
import net.minecraft.util.Util;
import org.jspecify.annotations.Nullable;

public enum GraphicsMode implements StringIdentifiable {
	FAST, FANCY, FABULOUS, CUSTOM;
	GraphicsMode() {}
	private String name;
	private String translationKey;
	public static Codec<GraphicsMode> CODEC;
	GraphicsMode(String name, String translationKey) { throw new UnsupportedOperationException(); }
	public String asString() { throw new UnsupportedOperationException(); }
	public String getTranslationKey() { throw new UnsupportedOperationException(); }
	public void apply(MinecraftClient client) { throw new UnsupportedOperationException(); }
	<T>void applyOption(GameOptionsScreen screen, SimpleOption<T> option, T value) { throw new UnsupportedOperationException(); }
}
