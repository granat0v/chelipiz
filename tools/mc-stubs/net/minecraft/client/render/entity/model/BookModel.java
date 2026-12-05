package net.minecraft.client.render.entity.model;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.*;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.util.math.MathHelper;

public class BookModel extends Model<BookModel.BookModelState> {
	private static String LEFT_LID;
	private static String RIGHT_LID;
	private static String LEFT_PAGES;
	private static String RIGHT_PAGES;
	private static String FLIP_PAGE1;
	private static String FLIP_PAGE2;
	private ModelPart leftCover;
	private ModelPart rightCover;
	private ModelPart leftPages;
	private ModelPart rightPages;
	private ModelPart leftFlippingPage;
	private ModelPart rightFlippingPage;
	public BookModel(ModelPart root) { throw new UnsupportedOperationException(); }
	public static TexturedModelData getTexturedModelData() { throw new UnsupportedOperationException(); }
	public void setAngles(BookModel.BookModelState state) { throw new UnsupportedOperationException(); }
	public record BookModelState(float pageTurnAmount, float leftFlipAmount, float rightFlipAmount, float pageTurnSpeed) {
	}
	public BookModel() {}
}
