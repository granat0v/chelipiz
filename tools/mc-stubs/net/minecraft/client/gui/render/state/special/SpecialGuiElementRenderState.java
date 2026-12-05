package net.minecraft.client.gui.render.state.special;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.ScreenRect;
import net.minecraft.client.gui.render.state.GuiElementRenderState;
import org.joml.Matrix3x2f;
import org.jspecify.annotations.Nullable;

public interface SpecialGuiElementRenderState extends GuiElementRenderState {
	public static final Matrix3x2f pose = null;
	int x1();
	int x2();
	int y1();
	int y2();
	float scale();
	default Matrix3x2f pose() { throw new UnsupportedOperationException(); }
	ScreenRect scissorArea();
	static ScreenRect createBounds(int x1, int y1, int x2, int y2, ScreenRect scissorArea) { throw new UnsupportedOperationException(); }
}
