package net.minecraft.client.gui.hud.bar;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.entity.JumpingMount;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import java.util.Objects;

public class JumpBar implements Bar {
	private static Identifier BACKGROUND;
	private static Identifier COOLDOWN;
	private static Identifier PROGRESS;
	private MinecraftClient client;
	private JumpingMount jumpingMount;
	public JumpBar(MinecraftClient client) { throw new UnsupportedOperationException(); }
	public void renderBar(DrawContext context, RenderTickCounter tickCounter) { throw new UnsupportedOperationException(); }
	public void renderAddons(DrawContext context, RenderTickCounter tickCounter) { throw new UnsupportedOperationException(); }
	public JumpBar() {}
}
