package net.minecraft.client.render;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.AddressMode;
import com.mojang.blaze3d.textures.FilterMode;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gl.GpuSampler;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.render.block.entity.AbstractEndPortalBlockEntityRenderer;
import net.minecraft.client.render.item.ItemRenderer;
import net.minecraft.client.texture.SpriteAtlasTexture;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.Supplier;

public class RenderLayers {
	static BiFunction<Identifier, Boolean, RenderLayer> OUTLINE;
	public static Supplier<GpuSampler> BLOCK_SAMPLER;
	private static RenderLayer SOLID;
	private static RenderLayer CUTOUT;
	private static RenderLayer TRANSLUCENT_MOVING_BLOCK;
	private static Function<Identifier, RenderLayer> ARMOR_CUTOUT_NO_CULL;
	private static Function<Identifier, RenderLayer> ARMOR_TRANSLUCENT;
	private static Function<Identifier, RenderLayer> ENTITY_SOLID;
	private static Function<Identifier, RenderLayer> ENTITY_SOLID_Z_OFFSET_FORWARD;
	private static Function<Identifier, RenderLayer> ENTITY_CUTOUT;
	private static BiFunction<Identifier, Boolean, RenderLayer> ENTITY_CUTOUT_NO_CULL;
	private static BiFunction<Identifier, Boolean, RenderLayer> ENTITY_CUTOUT_NO_CULL_Z_OFFSET;
	private static Function<Identifier, RenderLayer> ITEM_ENTITY_TRANSLUCENT_CULL;
	private static BiFunction<Identifier, Boolean, RenderLayer> ENTITY_TRANSLUCENT;
	private static BiFunction<Identifier, Boolean, RenderLayer> ENTITY_TRANSLUCENT_EMISSIVE;
	private static Function<Identifier, RenderLayer> ENTITY_SMOOTH_CUTOUT;
	private static BiFunction<Identifier, Boolean, RenderLayer> BEACON_BEAM;
	private static Function<Identifier, RenderLayer> ENTITY_DECAL;
	private static Function<Identifier, RenderLayer> ENTITY_NO_OUTLINE;
	private static Function<Identifier, RenderLayer> ENTITY_SHADOW;
	private static Function<Identifier, RenderLayer> ENTITY_ALPHA;
	private static Function<Identifier, RenderLayer> EYES;
	private static RenderLayer LEASH;
	private static RenderLayer WATER_MASK;
	private static RenderLayer ARMOR_ENTITY_GLINT;
	private static RenderLayer GLINT_TRANSLUCENT;
	private static RenderLayer GLINT;
	private static RenderLayer ENTITY_GLINT;
	private static Function<Identifier, RenderLayer> CRUMBLING;
	private static Function<Identifier, RenderLayer> TEXT;
	private static RenderLayer TEXT_BACKGROUND;
	private static Function<Identifier, RenderLayer> TEXT_INTENSITY;
	private static Function<Identifier, RenderLayer> TEXT_POLYGON_OFFSET;
	private static Function<Identifier, RenderLayer> TEXT_INTENSITY_POLYGON_OFFSET;
	private static Function<Identifier, RenderLayer> TEXT_SEE_THROUGH;
	private static RenderLayer TEXT_BACKGROUND_SEE_THROUGH;
	private static Function<Identifier, RenderLayer> TEXT_INTENSITY_SEE_THROUGH;
	private static RenderLayer LIGHTNING;
	private static RenderLayer DRAGON_RAYS;
	private static RenderLayer DRAGON_RAYS_DEPTH;
	private static RenderLayer TRIPWIRE;
	private static RenderLayer END_PORTAL;
	private static RenderLayer END_GATEWAY;
	public static RenderLayer LINES;
	public static RenderLayer LINES_TRANSLUCENT;
	public static RenderLayer SECONDARY_BLOCK_OUTLINE;
	private static RenderLayer DEBUG_FILLED_BOX;
	private static RenderLayer DEBUG_POINT;
	private static RenderLayer DEBUG_QUADS;
	private static RenderLayer DEBUG_TRIANGLE_FAN;
	private static Function<Identifier, RenderLayer> WEATHER_DEPTH;
	private static Function<Identifier, RenderLayer> WEATHER_NO_DEPTH;
	private static Function<Identifier, RenderLayer> BLOCK_SCREEN_EFFECT;
	private static Function<Identifier, RenderLayer> FIRE_SCREEN_EFFECT;
	public static RenderLayer solid() { throw new UnsupportedOperationException(); }
	public static RenderLayer cutout() { throw new UnsupportedOperationException(); }
	public static RenderLayer translucentMovingBlock() { throw new UnsupportedOperationException(); }
	public static RenderLayer armorCutoutNoCull(Identifier texture) { throw new UnsupportedOperationException(); }
	public static RenderLayer armorDecalCutoutNoCull(Identifier texture) { throw new UnsupportedOperationException(); }
	public static RenderLayer armorTranslucent(Identifier texture) { throw new UnsupportedOperationException(); }
	public static RenderLayer entitySolid(Identifier texture) { throw new UnsupportedOperationException(); }
	public static RenderLayer entitySolidZOffsetForward(Identifier texture) { throw new UnsupportedOperationException(); }
	public static RenderLayer entityCutout(Identifier texture) { throw new UnsupportedOperationException(); }
	public static RenderLayer entityCutoutNoCull(Identifier texture, boolean affectsOutline) { throw new UnsupportedOperationException(); }
	public static RenderLayer entityCutoutNoCull(Identifier texture) { throw new UnsupportedOperationException(); }
	public static RenderLayer entityCutoutNoCullZOffset(Identifier texture, boolean affectsOutline) { throw new UnsupportedOperationException(); }
	public static RenderLayer entityCutoutNoCullZOffset(Identifier texture) { throw new UnsupportedOperationException(); }
	public static RenderLayer itemEntityTranslucentCull(Identifier texture) { throw new UnsupportedOperationException(); }
	public static RenderLayer entityTranslucent(Identifier texture, boolean affectsOutline) { throw new UnsupportedOperationException(); }
	public static RenderLayer entityTranslucent(Identifier texture) { throw new UnsupportedOperationException(); }
	public static RenderLayer entityTranslucentEmissive(Identifier texture, boolean affectsOutline) { throw new UnsupportedOperationException(); }
	public static RenderLayer entityTranslucentEmissive(Identifier texture) { throw new UnsupportedOperationException(); }
	public static RenderLayer entitySmoothCutout(Identifier texture) { throw new UnsupportedOperationException(); }
	public static RenderLayer beaconBeam(Identifier texture, boolean translucent) { throw new UnsupportedOperationException(); }
	public static RenderLayer entityDecal(Identifier texture) { throw new UnsupportedOperationException(); }
	public static RenderLayer entityNoOutline(Identifier texture) { throw new UnsupportedOperationException(); }
	public static RenderLayer entityShadow(Identifier texture) { throw new UnsupportedOperationException(); }
	public static RenderLayer entityAlpha(Identifier texture) { throw new UnsupportedOperationException(); }
	public static RenderLayer eyes(Identifier texture) { throw new UnsupportedOperationException(); }
	public static RenderLayer entityTranslucentEmissiveNoOutline(Identifier texture) { throw new UnsupportedOperationException(); }
	public static RenderLayer breezeWind(Identifier texture, float du, float dv) { throw new UnsupportedOperationException(); }
	public static RenderLayer energySwirl(Identifier texture, float du, float dv) { throw new UnsupportedOperationException(); }
	public static RenderLayer leash() { throw new UnsupportedOperationException(); }
	public static RenderLayer waterMask() { throw new UnsupportedOperationException(); }
	public static RenderLayer outlineNoCull(Identifier texture) { throw new UnsupportedOperationException(); }
	public static RenderLayer armorEntityGlint() { throw new UnsupportedOperationException(); }
	public static RenderLayer glintTranslucent() { throw new UnsupportedOperationException(); }
	public static RenderLayer glint() { throw new UnsupportedOperationException(); }
	public static RenderLayer entityGlint() { throw new UnsupportedOperationException(); }
	public static RenderLayer crumbling(Identifier texture) { throw new UnsupportedOperationException(); }
	public static RenderLayer text(Identifier texture) { throw new UnsupportedOperationException(); }
	public static RenderLayer textBackground() { throw new UnsupportedOperationException(); }
	public static RenderLayer textIntensity(Identifier texture) { throw new UnsupportedOperationException(); }
	public static RenderLayer textPolygonOffset(Identifier texture) { throw new UnsupportedOperationException(); }
	public static RenderLayer textIntensityPolygonOffset(Identifier texture) { throw new UnsupportedOperationException(); }
	public static RenderLayer textSeeThrough(Identifier texture) { throw new UnsupportedOperationException(); }
	public static RenderLayer textBackgroundSeeThrough() { throw new UnsupportedOperationException(); }
	public static RenderLayer textIntensitySeeThrough(Identifier texture) { throw new UnsupportedOperationException(); }
	public static RenderLayer lightning() { throw new UnsupportedOperationException(); }
	public static RenderLayer dragonRays() { throw new UnsupportedOperationException(); }
	public static RenderLayer dragonRaysDepth() { throw new UnsupportedOperationException(); }
	public static RenderLayer tripwire() { throw new UnsupportedOperationException(); }
	public static RenderLayer endPortal() { throw new UnsupportedOperationException(); }
	public static RenderLayer endGateway() { throw new UnsupportedOperationException(); }
	public static RenderLayer lines() { throw new UnsupportedOperationException(); }
	public static RenderLayer linesTranslucent() { throw new UnsupportedOperationException(); }
	public static RenderLayer secondaryBlockOutline() { throw new UnsupportedOperationException(); }
	public static RenderLayer debugFilledBox() { throw new UnsupportedOperationException(); }
	public static RenderLayer debugPoint() { throw new UnsupportedOperationException(); }
	public static RenderLayer debugQuads() { throw new UnsupportedOperationException(); }
	public static RenderLayer debugTriangleFan() { throw new UnsupportedOperationException(); }
	private static Function<Identifier, RenderLayer> createWeatherFactory(RenderPipeline pipeline) { throw new UnsupportedOperationException(); }
	public static RenderLayer weather(Identifier texture, boolean depth) { throw new UnsupportedOperationException(); }
	public static RenderLayer blockScreenEffect(Identifier texture) { throw new UnsupportedOperationException(); }
	public static RenderLayer fireScreenEffect(Identifier texture) { throw new UnsupportedOperationException(); }
}
