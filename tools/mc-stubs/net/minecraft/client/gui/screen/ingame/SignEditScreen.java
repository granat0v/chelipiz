package net.minecraft.client.gui.screen.ingame;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.SignBlock;
import net.minecraft.block.entity.SignBlockEntity;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.model.Model;
import net.minecraft.client.render.block.entity.SignBlockEntityRenderer;
import org.joml.Vector3f;
import org.jspecify.annotations.Nullable;

public class SignEditScreen extends AbstractSignEditScreen {
	public static float BACKGROUND_SCALE;
	public static float TEXT_SCALE_MULTIPLIER;
	private static Vector3f TEXT_SCALE;
	private static float Y_OFFSET;
	private static int SIGN_LEFT_OFFSET;
	private static int SIGN_TOP;
	private static int SIGN_BOTTOM;
	private Model.SinglePartModel model;
	public SignEditScreen(SignBlockEntity sign, boolean filtered, boolean front) { throw new UnsupportedOperationException(); }
	protected void init() { throw new UnsupportedOperationException(); }
	protected float getYOffset() { throw new UnsupportedOperationException(); }
	protected void renderSignBackground(DrawContext context) { throw new UnsupportedOperationException(); }
	protected Vector3f getTextScale() { throw new UnsupportedOperationException(); }
	public SignEditScreen() {}
}
