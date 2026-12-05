package net.minecraft.client.gui.screen.advancement;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Identifier;

enum AdvancementTabType {
	ABOVE, BELOW, LEFT, RIGHT;
	AdvancementTabType() {}
	private static int RIGHT_SIDE_X;
	private Textures selectedTextures;
	private Textures unselectedTextures;
	private int width;
	private int height;
	private int tabCount;
	AdvancementTabType(Textures selectedTextures, Textures unselectedTextures, int width, int height, int tabCount) { throw new UnsupportedOperationException(); }
	public int getWidth() { throw new UnsupportedOperationException(); }
	public int getHeight() { throw new UnsupportedOperationException(); }
	public int getTabCount() { throw new UnsupportedOperationException(); }
	public void drawBackground(DrawContext context, int x, int y, boolean selected, int index) { throw new UnsupportedOperationException(); }
	public void drawIcon(DrawContext context, int x, int y, int index, ItemStack stack) { throw new UnsupportedOperationException(); }
	public int getTabX(int index) { throw new UnsupportedOperationException(); }
	public int getTabY(int index) { throw new UnsupportedOperationException(); }
	public boolean isClickOnTab(int screenX, int screenY, int index, double mouseX, double mouseY) { throw new UnsupportedOperationException(); }
	record Textures(Identifier first, Identifier middle, Identifier last) {
	}
}
