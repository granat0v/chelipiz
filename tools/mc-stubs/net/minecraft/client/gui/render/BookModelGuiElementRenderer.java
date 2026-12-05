package net.minecraft.client.gui.render;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.render.state.special.BookModelGuiElementRenderState;
import net.minecraft.client.render.DiffuseLighting;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.model.BookModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RotationAxis;

public class BookModelGuiElementRenderer extends SpecialGuiElementRenderer<BookModelGuiElementRenderState> {
	private static float BOOK_X_ROTATION_DEGREES;
	private static float BOOK_Y_ROTATION_DEGREES;
	private static float BOOK_FLIP_PHASE_OFFSET_A;
	private static float BOOK_FLIP_PHASE_OFFSET_B;
	private static float BOOK_FLIP_SCALE;
	private static float BOOK_FLIP_CLAMP_SHIFT;
	private static float BOOK_Y_OFFSET_SCALE;
	public BookModelGuiElementRenderer(VertexConsumerProvider.Immediate immediate) { throw new UnsupportedOperationException(); }
	public Class<BookModelGuiElementRenderState> getElementClass() { throw new UnsupportedOperationException(); }
	protected void render(BookModelGuiElementRenderState state, MatrixStack matrices) { throw new UnsupportedOperationException(); }
	protected float getYOffset(int height, int windowScaleFactor) { throw new UnsupportedOperationException(); }
	protected String getName() { throw new UnsupportedOperationException(); }
	public BookModelGuiElementRenderer() {}
}
