package net.minecraft.client.render.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.Frustum;
import net.minecraft.client.render.TexturedRenderLayers;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.client.render.entity.model.ShulkerEntityModel;
import net.minecraft.client.render.entity.state.ShulkerEntityRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.mob.ShulkerEntity;
import net.minecraft.util.DyeColor;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import org.jspecify.annotations.Nullable;
import java.util.Objects;

public class ShulkerEntityRenderer extends MobEntityRenderer<ShulkerEntity, ShulkerEntityRenderState, ShulkerEntityModel> {
	private static Identifier TEXTURE;
	private static Identifier[] COLORED_TEXTURES;
	public ShulkerEntityRenderer(EntityRendererFactory.Context context) { throw new UnsupportedOperationException(); }
	public Vec3d getPositionOffset(ShulkerEntityRenderState shulkerEntityRenderState) { throw new UnsupportedOperationException(); }
	public boolean shouldRender(ShulkerEntity shulkerEntity, Frustum frustum, double d, double e, double f) { throw new UnsupportedOperationException(); }
	public Identifier getTexture(ShulkerEntityRenderState shulkerEntityRenderState) { throw new UnsupportedOperationException(); }
	public ShulkerEntityRenderState createRenderState() { throw new UnsupportedOperationException(); }
	public void updateRenderState(ShulkerEntity shulkerEntity, ShulkerEntityRenderState shulkerEntityRenderState, float f) { throw new UnsupportedOperationException(); }
	public static Identifier getTexture(DyeColor shulkerColor) { throw new UnsupportedOperationException(); }
	protected void setupTransforms(ShulkerEntityRenderState shulkerEntityRenderState, MatrixStack matrixStack, float f, float g) { throw new UnsupportedOperationException(); }
	public ShulkerEntityRenderer() {}
}
