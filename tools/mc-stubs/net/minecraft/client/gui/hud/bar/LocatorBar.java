package net.minecraft.client.gui.hud.bar;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.client.resource.waypoint.WaypointStyleAsset;
import net.minecraft.entity.Entity;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.ColorHelper;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;
import net.minecraft.world.tick.TickManager;
import net.minecraft.world.waypoint.EntityTickProgress;
import net.minecraft.world.waypoint.TrackedWaypoint;
import net.minecraft.world.waypoint.Waypoint;

public class LocatorBar implements Bar {
	private static Identifier BACKGROUND;
	private static Identifier ARROW_UP;
	private static Identifier ARROW_DOWN;
	private static int WAYPOINT_ICON_SIZE;
	private static int ARROW_WIDTH;
	private static int ARROW_HEIGHT;
	private static int ICON_Y_OFFSET;
	private static int ARROW_DOWN_Y_OFFSET;
	private static int ARROW_UP_Y_OFFSET;
	private static int ARROW_X_OFFSET;
	private static double MAX_YAW_DEGREES;
	private static double YAW_TO_PIXEL_FACTOR;
	private static float GENERATED_COLOR_BRIGHTNESS;
	private MinecraftClient client;
	public LocatorBar(MinecraftClient client) { throw new UnsupportedOperationException(); }
	public void renderBar(DrawContext context, RenderTickCounter tickCounter) { throw new UnsupportedOperationException(); }
	public void renderAddons(DrawContext context, RenderTickCounter tickCounter) { throw new UnsupportedOperationException(); }
	private void renderWaypoint(DrawContext context, TrackedWaypoint waypoint, Entity cameraEntity, World world, EntityTickProgress tickProgress, int barY) { throw new UnsupportedOperationException(); }
	private int generateColorFromSource(TrackedWaypoint waypoint) { throw new UnsupportedOperationException(); }
	public LocatorBar() {}
}
