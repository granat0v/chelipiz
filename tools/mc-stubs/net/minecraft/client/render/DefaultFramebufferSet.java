package net.minecraft.client.render;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.PostEffectProcessor;
import net.minecraft.client.util.Handle;
import net.minecraft.util.Identifier;
import org.jspecify.annotations.Nullable;
import java.util.Set;

public class DefaultFramebufferSet implements PostEffectProcessor.FramebufferSet {
	public static Identifier MAIN;
	public static Identifier TRANSLUCENT;
	public static Identifier ITEM_ENTITY;
	public static Identifier PARTICLES;
	public static Identifier WEATHER;
	public static Identifier CLOUDS;
	public static Identifier ENTITY_OUTLINE;
	public static Set<Identifier> MAIN_ONLY;
	public static Set<Identifier> MAIN_AND_ENTITY_OUTLINE;
	public static Set<Identifier> STAGES;
	public Handle<Framebuffer> mainFramebuffer;
	public Handle<Framebuffer> translucentFramebuffer;
	public Handle<Framebuffer> itemEntityFramebuffer;
	public Handle<Framebuffer> particlesFramebuffer;
	public Handle<Framebuffer> weatherFramebuffer;
	public Handle<Framebuffer> cloudsFramebuffer;
	public Handle<Framebuffer> entityOutlineFramebuffer;
	public void set(Identifier id, Handle<Framebuffer> framebuffer) { throw new UnsupportedOperationException(); }
	public Handle<Framebuffer> get(Identifier id) { throw new UnsupportedOperationException(); }
	public void clear() { throw new UnsupportedOperationException(); }
}
