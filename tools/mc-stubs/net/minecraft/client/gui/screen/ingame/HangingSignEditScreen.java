package net.minecraft.client.gui.screen.ingame;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.entity.SignBlockEntity;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import org.joml.Vector3f;

public class HangingSignEditScreen extends AbstractSignEditScreen {
	public static float BACKGROUND_SCALE;
	private static Vector3f TEXT_SCALE;
	private static int MAX_LINE_LENGTH;
	private static int LINE_HEIGHT;
	private Identifier texture;
	public HangingSignEditScreen(SignBlockEntity signBlockEntity, boolean frontSide, boolean filtered) { throw new UnsupportedOperationException(); }
	protected float getYOffset() { throw new UnsupportedOperationException(); }
	protected void renderSignBackground(DrawContext context) { throw new UnsupportedOperationException(); }
	protected Vector3f getTextScale() { throw new UnsupportedOperationException(); }
	public HangingSignEditScreen() {}
}
