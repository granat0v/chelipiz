package net.minecraft.client.render;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.texture.AtlasManager;
import net.minecraft.client.texture.MapTextureManager;
import net.minecraft.client.texture.Sprite;
import net.minecraft.client.texture.SpriteAtlasTexture;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.component.type.MapIdComponent;
import net.minecraft.item.map.MapDecoration;
import net.minecraft.item.map.MapState;
import net.minecraft.util.Atlases;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RotationAxis;

public class MapRenderer {
	private static float MAP_Z_OFFSET;
	private static float CURSOR_Z_OFFSET;
	public static int DEFAULT_IMAGE_WIDTH;
	public static int DEFAULT_IMAGE_HEIGHT;
	private SpriteAtlasTexture decorationsAtlasManager;
	private MapTextureManager textureManager;
	public MapRenderer(AtlasManager decorationsAtlasManager, MapTextureManager textureManager) { throw new UnsupportedOperationException(); }
	public void draw(MapRenderState state, MatrixStack matrices, OrderedRenderCommandQueue queue, boolean renderDecorations, int light) { throw new UnsupportedOperationException(); }
	public void update(MapIdComponent mapId, MapState mapState, MapRenderState renderState) { throw new UnsupportedOperationException(); }
	private MapRenderState.Decoration createDecoration(MapDecoration decoration) { throw new UnsupportedOperationException(); }
	public MapRenderer() {}
}
