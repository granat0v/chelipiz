package net.minecraft.client.render.block.entity;

import com.google.common.collect.Maps;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.AbstractSkullBlock;
import net.minecraft.block.BlockState;
import net.minecraft.block.SkullBlock;
import net.minecraft.block.WallSkullBlock;
import net.minecraft.block.entity.SkullBlockEntity;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.render.block.entity.state.SkullBlockEntityRenderState;
import net.minecraft.client.render.command.ModelCommandRenderer;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.model.*;
import net.minecraft.client.render.state.CameraRenderState;
import net.minecraft.client.texture.PlayerSkinCache;
import net.minecraft.client.util.DefaultSkinHelper;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.component.type.ProfileComponent;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.RotationPropertyHelper;
import net.minecraft.util.math.Vec3d;
import org.jspecify.annotations.Nullable;
import java.util.Map;
import java.util.function.Function;

public class SkullBlockEntityRenderer implements BlockEntityRenderer<SkullBlockEntity, SkullBlockEntityRenderState> {
	private Function<SkullBlock.SkullType, SkullBlockEntityModel> models;
	private static Map<SkullBlock.SkullType, Identifier> TEXTURES;
	private PlayerSkinCache skinCache;
	public static SkullBlockEntityModel getModels(LoadedEntityModels models, SkullBlock.SkullType type) { throw new UnsupportedOperationException(); }
	public SkullBlockEntityRenderer(BlockEntityRendererFactory.Context context) { throw new UnsupportedOperationException(); }
	public SkullBlockEntityRenderState createRenderState() { throw new UnsupportedOperationException(); }
	public void updateRenderState(SkullBlockEntity skullBlockEntity, SkullBlockEntityRenderState skullBlockEntityRenderState, float f, Vec3d vec3d, ModelCommandRenderer.CrumblingOverlayCommand crumblingOverlayCommand) { throw new UnsupportedOperationException(); }
	public void render(SkullBlockEntityRenderState skullBlockEntityRenderState, MatrixStack matrixStack, OrderedRenderCommandQueue orderedRenderCommandQueue, CameraRenderState cameraRenderState) { throw new UnsupportedOperationException(); }
	public static void render(Direction facing, float yaw, float poweredTicks, MatrixStack matrices, OrderedRenderCommandQueue queue, int light, SkullBlockEntityModel model, RenderLayer renderLayer, int outlineColor, ModelCommandRenderer.CrumblingOverlayCommand crumblingOverlay) { throw new UnsupportedOperationException(); }
	private RenderLayer renderSkull(SkullBlock.SkullType skullType, SkullBlockEntity blockEntity) { throw new UnsupportedOperationException(); }
	public static RenderLayer getCutoutRenderLayer(SkullBlock.SkullType type, Identifier texture) { throw new UnsupportedOperationException(); }
	public static RenderLayer getTranslucentRenderLayer(Identifier texture) { throw new UnsupportedOperationException(); }
	public SkullBlockEntityRenderer() {}
}
