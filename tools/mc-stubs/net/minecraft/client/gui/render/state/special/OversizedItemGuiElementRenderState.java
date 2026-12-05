package net.minecraft.client.gui.render.state.special;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.ScreenRect;
import net.minecraft.client.gui.render.state.ItemGuiElementRenderState;
import org.joml.Matrix3x2f;
import org.jspecify.annotations.Nullable;

public record OversizedItemGuiElementRenderState(ItemGuiElementRenderState guiItemRenderState, int x1, int y1, int x2, int y2) implements SpecialGuiElementRenderState {
	public float scale() { throw new UnsupportedOperationException(); }
	public Matrix3x2f pose() { throw new UnsupportedOperationException(); }
	public ScreenRect scissorArea() { throw new UnsupportedOperationException(); }
	public ScreenRect bounds() { throw new UnsupportedOperationException(); }
}
