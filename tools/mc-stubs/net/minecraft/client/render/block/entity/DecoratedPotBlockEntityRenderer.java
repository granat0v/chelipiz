package net.minecraft.client.render.block.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.DecoratedPotPatterns;
import net.minecraft.block.entity.DecoratedPotBlockEntity;
import net.minecraft.block.entity.Sherds;
import net.minecraft.client.model.*;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.render.TexturedRenderLayers;
import net.minecraft.client.render.block.entity.state.DecoratedPotBlockEntityRenderState;
import net.minecraft.client.render.command.ModelCommandRenderer;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.client.render.entity.model.LoadedEntityModels;
import net.minecraft.client.render.item.model.special.SpecialModelRenderer;
import net.minecraft.client.render.state.CameraRenderState;
import net.minecraft.client.texture.Sprite;
import net.minecraft.client.texture.SpriteHolder;
import net.minecraft.client.util.SpriteIdentifier;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.Item;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.util.math.Vec3d;
import org.joml.Vector3fc;
import org.jspecify.annotations.Nullable;
import java.util.EnumSet;
import java.util.Optional;
import java.util.function.Consumer;

public class DecoratedPotBlockEntityRenderer implements BlockEntityRenderer<DecoratedPotBlockEntity, DecoratedPotBlockEntityRenderState> {
	private SpriteHolder materials;
	private static String NECK;
	private static String FRONT;
	private static String BACK;
	private static String LEFT;
	private static String RIGHT;
	private static String TOP;
	private static String BOTTOM;
	private ModelPart neck;
	private ModelPart front;
	private ModelPart back;
	private ModelPart left;
	private ModelPart right;
	private ModelPart top;
	private ModelPart bottom;
	private static float POT_SCALE;
	public DecoratedPotBlockEntityRenderer(BlockEntityRendererFactory.Context context) { throw new UnsupportedOperationException(); }
	public DecoratedPotBlockEntityRenderer(SpecialModelRenderer.BakeContext context) { throw new UnsupportedOperationException(); }
	public DecoratedPotBlockEntityRenderer(LoadedEntityModels entityModelSet, SpriteHolder materials) { throw new UnsupportedOperationException(); }
	public static TexturedModelData getTopBottomNeckTexturedModelData() { throw new UnsupportedOperationException(); }
	public static TexturedModelData getSidesTexturedModelData() { throw new UnsupportedOperationException(); }
	private static SpriteIdentifier getTextureIdFromSherd(Optional<Item> sherd) { throw new UnsupportedOperationException(); }
	public DecoratedPotBlockEntityRenderState createRenderState() { throw new UnsupportedOperationException(); }
	public void updateRenderState(DecoratedPotBlockEntity decoratedPotBlockEntity, DecoratedPotBlockEntityRenderState decoratedPotBlockEntityRenderState, float f, Vec3d vec3d, ModelCommandRenderer.CrumblingOverlayCommand crumblingOverlayCommand) { throw new UnsupportedOperationException(); }
	public void render(DecoratedPotBlockEntityRenderState decoratedPotBlockEntityRenderState, MatrixStack matrixStack, OrderedRenderCommandQueue orderedRenderCommandQueue, CameraRenderState cameraRenderState) { throw new UnsupportedOperationException(); }
	public void render(MatrixStack matrices, OrderedRenderCommandQueue queue, int light, int overlay, Sherds sherds, int i) { throw new UnsupportedOperationException(); }
	public void collectVertices(Consumer<Vector3fc> consumer) { throw new UnsupportedOperationException(); }
	public DecoratedPotBlockEntityRenderer() {}
}
