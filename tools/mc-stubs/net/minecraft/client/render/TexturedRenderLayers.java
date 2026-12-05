package net.minecraft.client.render;

import com.google.common.collect.ImmutableList;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.DecoratedPotPattern;
import net.minecraft.block.WoodType;
import net.minecraft.block.entity.BannerPattern;
import net.minecraft.block.enums.ChestType;
import net.minecraft.client.render.block.entity.state.ChestBlockEntityRenderState;
import net.minecraft.client.texture.SpriteAtlasTexture;
import net.minecraft.client.util.SpriteIdentifier;
import net.minecraft.client.util.SpriteMapper;
import net.minecraft.registry.Registries;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.DyeColor;
import net.minecraft.util.Identifier;
import org.jspecify.annotations.Nullable;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class TexturedRenderLayers {
	public static Identifier SHULKER_BOXES_ATLAS_TEXTURE;
	public static Identifier BEDS_ATLAS_TEXTURE;
	public static Identifier BANNER_PATTERNS_ATLAS_TEXTURE;
	public static Identifier SHIELD_PATTERNS_ATLAS_TEXTURE;
	public static Identifier SIGNS_ATLAS_TEXTURE;
	public static Identifier CHEST_ATLAS_TEXTURE;
	public static Identifier ARMOR_TRIMS_ATLAS_TEXTURE;
	public static Identifier DECORATED_POT_ATLAS_TEXTURE;
	public static Identifier GUI_ATLAS_TEXTURE;
	public static Identifier MAP_DECORATIONS_ATLAS_TEXTURE;
	public static Identifier PAINTINGS_ATLAS_TEXTURE;
	public static Identifier CELESTIALS_ATLAS_TEXTURE;
	private static RenderLayer SHULKER_BOXES_RENDER_LAYER;
	private static RenderLayer BEDS_RENDER_LAYER;
	private static RenderLayer BANNER_PATTERNS_RENDER_LAYER;
	private static RenderLayer SHIELD_PATTERNS_RENDER_LAYER;
	private static RenderLayer SIGN_RENDER_LAYER;
	private static RenderLayer CHEST_RENDER_LAYER;
	private static RenderLayer ARMOR_TRIMS_RENDER_LAYER;
	private static RenderLayer ARMOR_TRIMS_DECAL_RENDER_LAYER;
	private static RenderLayer ENTITY_SOLID;
	private static RenderLayer ENTITY_CUTOUT;
	private static RenderLayer BLOCK_TRANSLUCENT_CULL;
	private static RenderLayer ITEM_TRANSLUCENT_CULL;
	public static SpriteMapper ITEM_SPRITE_MAPPER;
	public static SpriteMapper BLOCK_SPRITE_MAPPER;
	public static SpriteMapper ENTITY_SPRITE_MAPPER;
	public static SpriteMapper BANNER_PATTERN_SPRITE_MAPPER;
	public static SpriteMapper SHIELD_PATTERN_SPRITE_MAPPER;
	public static SpriteMapper CHEST_SPRITE_MAPPER;
	public static SpriteMapper DECORATED_POT_SPRITE_MAPPER;
	public static SpriteMapper BED_SPRITE_MAPPER;
	public static SpriteMapper SHULKER_SPRITE_MAPPER;
	public static SpriteMapper SIGN_SPRITE_MAPPER;
	public static SpriteMapper HANGING_SIGN_SPRITE_MAPPER;
	public static SpriteIdentifier SHULKER_TEXTURE_ID;
	public static List<SpriteIdentifier> COLORED_SHULKER_BOXES_TEXTURES;
	public static Map<WoodType, SpriteIdentifier> SIGN_TYPE_TEXTURES;
	public static Map<WoodType, SpriteIdentifier> HANGING_SIGN_TYPE_TEXTURES;
	public static SpriteIdentifier BANNER_BASE;
	public static SpriteIdentifier SHIELD_BASE;
	private static Map<Identifier, SpriteIdentifier> BANNER_PATTERN_TEXTURES;
	private static Map<Identifier, SpriteIdentifier> SHIELD_PATTERN_TEXTURES;
	public static Map<RegistryKey<DecoratedPotPattern>, SpriteIdentifier> DECORATED_POT_PATTERN_TEXTURES;
	public static SpriteIdentifier DECORATED_POT_BASE;
	public static SpriteIdentifier DECORATED_POT_SIDE;
	private static SpriteIdentifier[] BED_TEXTURES;
	public static SpriteIdentifier TRAPPED_CHEST;
	public static SpriteIdentifier TRAPPED_CHEST_LEFT;
	public static SpriteIdentifier TRAPPED_CHEST_RIGHT;
	public static SpriteIdentifier CHRISTMAS_CHEST;
	public static SpriteIdentifier CHRISTMAS_CHEST_LEFT;
	public static SpriteIdentifier CHRISTMAS_CHEST_RIGHT;
	public static SpriteIdentifier CHEST;
	public static SpriteIdentifier CHEST_LEFT;
	public static SpriteIdentifier CHEST_RIGHT;
	public static SpriteIdentifier ENDER_CHEST;
	public static SpriteIdentifier COPPER_CHEST;
	public static SpriteIdentifier COPPER_CHEST_LEFT;
	public static SpriteIdentifier COPPER_CHEST_RIGHT;
	public static SpriteIdentifier EXPOSED_COPPER_CHEST;
	public static SpriteIdentifier EXPOSED_COPPER_CHEST_LEFT;
	public static SpriteIdentifier EXPOSED_COPPER_CHEST_RIGHT;
	public static SpriteIdentifier WEATHERED_COPPER_CHEST;
	public static SpriteIdentifier WEATHERED_COPPER_CHEST_LEFT;
	public static SpriteIdentifier WEATHERED_COPPER_CHEST_RIGHT;
	public static SpriteIdentifier OXIDIZED_COPPER_CHEST;
	public static SpriteIdentifier OXIDIZED_COPPER_CHEST_LEFT;
	public static SpriteIdentifier OXIDIZED_COPPER_CHEST_RIGHT;
	public static RenderLayer getBannerPatterns() { throw new UnsupportedOperationException(); }
	public static RenderLayer getShieldPatterns() { throw new UnsupportedOperationException(); }
	public static RenderLayer getBeds() { throw new UnsupportedOperationException(); }
	public static RenderLayer getShulkerBoxes() { throw new UnsupportedOperationException(); }
	public static RenderLayer getSign() { throw new UnsupportedOperationException(); }
	public static RenderLayer getHangingSign() { throw new UnsupportedOperationException(); }
	public static RenderLayer getChest() { throw new UnsupportedOperationException(); }
	public static RenderLayer getArmorTrims(boolean decal) { throw new UnsupportedOperationException(); }
	public static RenderLayer getEntitySolid() { throw new UnsupportedOperationException(); }
	public static RenderLayer getEntityCutout() { throw new UnsupportedOperationException(); }
	public static RenderLayer getItemTranslucentCull() { throw new UnsupportedOperationException(); }
	public static RenderLayer getBlockTranslucentCull() { throw new UnsupportedOperationException(); }
	public static SpriteIdentifier getBedTextureId(DyeColor color) { throw new UnsupportedOperationException(); }
	public static Identifier createColorId(DyeColor color) { throw new UnsupportedOperationException(); }
	public static SpriteIdentifier createBedTextureId(DyeColor color) { throw new UnsupportedOperationException(); }
	public static SpriteIdentifier getShulkerBoxTextureId(DyeColor color) { throw new UnsupportedOperationException(); }
	public static Identifier createShulkerId(DyeColor color) { throw new UnsupportedOperationException(); }
	public static SpriteIdentifier createShulkerBoxTextureId(DyeColor color) { throw new UnsupportedOperationException(); }
	private static SpriteIdentifier createSignTextureId(WoodType type) { throw new UnsupportedOperationException(); }
	private static SpriteIdentifier createHangingSignTextureId(WoodType type) { throw new UnsupportedOperationException(); }
	public static SpriteIdentifier getSignTextureId(WoodType signType) { throw new UnsupportedOperationException(); }
	public static SpriteIdentifier getHangingSignTextureId(WoodType signType) { throw new UnsupportedOperationException(); }
	public static SpriteIdentifier getBannerPatternTextureId(RegistryEntry<BannerPattern> pattern) { throw new UnsupportedOperationException(); }
	public static SpriteIdentifier getShieldPatternTextureId(RegistryEntry<BannerPattern> pattern) { throw new UnsupportedOperationException(); }
	public static SpriteIdentifier getDecoratedPotPatternTextureId(RegistryKey<DecoratedPotPattern> potPatternKey) { throw new UnsupportedOperationException(); }
	public static SpriteIdentifier getChestTextureId(ChestBlockEntityRenderState.Variant variant, ChestType type) { throw new UnsupportedOperationException(); }
	private static SpriteIdentifier getChestTextureId(ChestType type, SpriteIdentifier single, SpriteIdentifier left, SpriteIdentifier right) { throw new UnsupportedOperationException(); }
}
