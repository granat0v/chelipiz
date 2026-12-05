package net.minecraft.client.render.model.json;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.model.*;
import net.minecraft.client.texture.SpriteContents;
import net.minecraft.client.util.SpriteIdentifier;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.AxisRotation;
import net.minecraft.util.math.Direction;
import org.joml.Vector3f;
import org.jspecify.annotations.Nullable;
import java.util.*;

public class GeneratedItemModel implements UnbakedModel {
	public static Identifier GENERATED;
	public static List<String> LAYERS;
	private static float LAYER_OFFSET_MIN;
	private static float LAYER_OFFSET_MAX;
	private static ModelTextures.Textures TEXTURES;
	private static ModelElementFace.UV FACING_SOUTH_UV;
	private static ModelElementFace.UV FACING_NORTH_UV;
	private static float LAYER_DEPTH;
	public ModelTextures.Textures textures() { throw new UnsupportedOperationException(); }
	public Geometry geometry() { throw new UnsupportedOperationException(); }
	public UnbakedModel.GuiLight guiLight() { throw new UnsupportedOperationException(); }
	private static BakedGeometry bakeGeometry(ModelTextures textures, Baker baker, ModelBakeSettings settings, SimpleModel model) { throw new UnsupportedOperationException(); }
	private static List<ModelElement> addLayerElements(int tintIndex, String name, SpriteContents spriteContents) { throw new UnsupportedOperationException(); }
	private static List<ModelElement> addSubComponents(SpriteContents spriteContents, String layerName, int tintIndex) { throw new UnsupportedOperationException(); }
	private static Collection<GeneratedItemModel.PixelFaceCoord> getFrames(SpriteContents spriteContents) { throw new UnsupportedOperationException(); }
	private static void buildCube(GeneratedItemModel.Side side, Set<GeneratedItemModel.PixelFaceCoord> faces, SpriteContents spriteContents, int frame, int col, int row, int width, int height) { throw new UnsupportedOperationException(); }
	private static boolean isPixelTransparent(SpriteContents spriteContents, int frame, int col, int row, int width, int height) { throw new UnsupportedOperationException(); }
	enum Side {
		UP, DOWN, LEFT, RIGHT;
		Side() {}
		public Direction direction;
		Side(Direction direction) { throw new UnsupportedOperationException(); }
		public Direction getDirection() { throw new UnsupportedOperationException(); }
		boolean isVertical() { throw new UnsupportedOperationException(); }
	}
	record PixelFaceCoord(GeneratedItemModel.Side facing, int x, int y) {
	}
}
