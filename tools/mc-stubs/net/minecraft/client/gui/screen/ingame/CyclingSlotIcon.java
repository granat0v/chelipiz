package net.minecraft.client.gui.screen.ingame;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.ColorHelper;
import java.util.List;

public class CyclingSlotIcon {
	private static int CYCLE_INTERVAL_TICKS;
	private static int ICON_SIZE;
	private static int FADE_TICKS;
	private int slotId;
	private List<Identifier> textures;
	private int timer;
	private int currentIndex;
	public CyclingSlotIcon(int slotId) { throw new UnsupportedOperationException(); }
	public void updateTexture(List<Identifier> textures) { throw new UnsupportedOperationException(); }
	public void render(ScreenHandler screenHandler, DrawContext context, float deltaTicks, int x, int y) { throw new UnsupportedOperationException(); }
	private void drawIcon(Slot slot, Identifier texture, float alpha, DrawContext context, int x, int y) { throw new UnsupportedOperationException(); }
	private float computeAlpha(float deltaTicks) { throw new UnsupportedOperationException(); }
	public CyclingSlotIcon() {}
}
