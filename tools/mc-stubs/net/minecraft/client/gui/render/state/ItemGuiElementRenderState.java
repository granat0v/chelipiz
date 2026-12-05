package net.minecraft.client.gui.render.state;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.ScreenRect;
import net.minecraft.client.render.item.KeyedItemRenderState;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import org.joml.Matrix3x2f;
import org.jspecify.annotations.Nullable;

public final class ItemGuiElementRenderState implements GuiElementRenderState {
	private static int SLOT_SIZE;
	private static float SLOT_CENTER_OFFSET;
	private String name;
	private Matrix3x2f pose;
	private KeyedItemRenderState state;
	private int x;
	private int y;
	private ScreenRect scissorArea;
	private ScreenRect oversizedBounds;
	private ScreenRect bounds;
	public ItemGuiElementRenderState(String name, Matrix3x2f pose, KeyedItemRenderState state, int x, int y, ScreenRect scissor) { throw new UnsupportedOperationException(); }
	private ScreenRect createOversizedBounds() { throw new UnsupportedOperationException(); }
	private ScreenRect createBounds(ScreenRect rect) { throw new UnsupportedOperationException(); }
	public String name() { throw new UnsupportedOperationException(); }
	public Matrix3x2f pose() { throw new UnsupportedOperationException(); }
	public KeyedItemRenderState state() { throw new UnsupportedOperationException(); }
	public int x() { throw new UnsupportedOperationException(); }
	public int y() { throw new UnsupportedOperationException(); }
	public ScreenRect scissorArea() { throw new UnsupportedOperationException(); }
	public ScreenRect oversizedBounds() { throw new UnsupportedOperationException(); }
	public ScreenRect bounds() { throw new UnsupportedOperationException(); }
	public ItemGuiElementRenderState() {}
}
