package net.minecraft.client.gui.screen.ingame;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.ScreenPos;
import net.minecraft.client.gui.screen.recipebook.CraftingRecipeBookWidget;
import net.minecraft.client.render.entity.EntityRenderManager;
import net.minecraft.client.render.entity.EntityRenderer;
import net.minecraft.client.render.entity.state.EntityRenderState;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import net.minecraft.entity.EntityPose;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.screen.PlayerScreenHandler;
import net.minecraft.text.Text;
import org.joml.Quaternionf;
import org.joml.Vector3f;

public class InventoryScreen extends RecipeBookScreen<PlayerScreenHandler> {
	private static int TITLE_X;
	private static int RECIPE_BOOK_BUTTON_X_OFFSET;
	private static int RECIPE_BOOK_BUTTON_Y_OFFSET;
	private static int ENTITY_DISPLAY_SIZE;
	private static float ENTITY_DISPLAY_SCALE;
	private static float MOUSE_ROTATION_DIVISOR;
	private static float PITCH_SCALE;
	private static float FULL_ROTATION;
	private static float PITCH_TO_RADIANS;
	private static int FULL_BRIGHT;
	private float mouseX;
	private float mouseY;
	private boolean mouseDown;
	private StatusEffectsDisplay statusEffectsDisplay;
	public InventoryScreen(PlayerEntity player) { throw new UnsupportedOperationException(); }
	public void handledScreenTick() { throw new UnsupportedOperationException(); }
	protected void init() { throw new UnsupportedOperationException(); }
	protected ScreenPos getRecipeBookButtonPos() { throw new UnsupportedOperationException(); }
	protected void onRecipeBookToggled() { throw new UnsupportedOperationException(); }
	protected void drawForeground(DrawContext context, int mouseX, int mouseY) { throw new UnsupportedOperationException(); }
	public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) { throw new UnsupportedOperationException(); }
	public boolean showsStatusEffects() { throw new UnsupportedOperationException(); }
	protected boolean shouldAddPaddingToGhostResult() { throw new UnsupportedOperationException(); }
	protected void drawBackground(DrawContext context, float deltaTicks, int mouseX, int mouseY) { throw new UnsupportedOperationException(); }
	public static void drawEntity(DrawContext context, int x1, int y1, int x2, int y2, int size, float scale, float mouseX, float mouseY, LivingEntity entity) { throw new UnsupportedOperationException(); }
	private static EntityRenderState prepareEntityRenderState(LivingEntity entity) { throw new UnsupportedOperationException(); }
	public boolean mouseReleased(Click click) { throw new UnsupportedOperationException(); }
	public InventoryScreen() {}
}
