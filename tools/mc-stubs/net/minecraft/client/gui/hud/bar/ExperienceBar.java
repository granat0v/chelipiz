package net.minecraft.client.gui.hud.bar;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.util.Identifier;

public class ExperienceBar implements Bar {
	private static Identifier BACKGROUND;
	private static Identifier PROGRESS;
	private static int PROGRESS_MAX_WIDTH;
	private MinecraftClient client;
	public ExperienceBar(MinecraftClient client) { throw new UnsupportedOperationException(); }
	public void renderBar(DrawContext context, RenderTickCounter tickCounter) { throw new UnsupportedOperationException(); }
	public void renderAddons(DrawContext context, RenderTickCounter tickCounter) { throw new UnsupportedOperationException(); }
	public ExperienceBar() {}
}
