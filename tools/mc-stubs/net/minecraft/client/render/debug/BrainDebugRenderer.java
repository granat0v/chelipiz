package net.minecraft.client.render.debug;

import com.google.common.collect.Iterables;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.Frustum;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.debug.DebugDataStore;
import net.minecraft.world.debug.DebugSubscriptionTypes;
import net.minecraft.world.debug.data.BrainDebugData;
import net.minecraft.world.debug.gizmo.GizmoDrawing;
import org.jspecify.annotations.Nullable;
import java.util.*;

public class BrainDebugRenderer implements DebugRenderer.Renderer {
	private static boolean SHOW_NAME;
	private static boolean SHOW_PROFESSION;
	private static boolean SHOW_BEHAVIORS;
	private static boolean SHOW_ACTIVITIES;
	private static boolean SHOW_INVENTORY;
	private static boolean SHOW_GOSSIPS;
	private static boolean SHOW_PATH;
	private static boolean SHOW_HEALTH;
	private static boolean SHOW_WANTEDGOLEM;
	private static boolean SHOW_ANGER_LEVEL;
	private static boolean SHOW_BREEDING_COOLDOWN;
	private static boolean SHOW_LOOK_TARGET;
	private static boolean SHOW_WALK_TARGET;
	private static boolean SHOW_POI_JOB;
	private static boolean SHOW_POI_HOME;
	private static boolean SHOW_POI_MEETING;
	private static boolean SHOW_MOBS_NEARBY;
	private static boolean SHOW_MEMORY_MAP;
	private static boolean SHOW_POTENTIAL_JOB_SITES;
	private static int POI_RANGE;
	private static int TARGET_ENTITY_RANGE;
	private static float DEFAULT_DRAWN_STRING_SIZE;
	private static int AQUA;
	private static int GRAY;
	private static int PINK;
	private static int ORANGE;
	private MinecraftClient client;
	private UUID targetedEntity;
	public BrainDebugRenderer(MinecraftClient client) { throw new UnsupportedOperationException(); }
	public void render(double cameraX, double cameraY, double cameraZ, DebugDataStore store, Frustum frustum, float tickProgress) { throw new UnsupportedOperationException(); }
	private void draw(DebugDataStore debugDataStore) { throw new UnsupportedOperationException(); }
	private void drawBrain(Entity entity, BrainDebugData brainDebugData) { throw new UnsupportedOperationException(); }
	private boolean isTargeted(Entity entity) { throw new UnsupportedOperationException(); }
	public Map<BlockPos, List<String>> getGhostPointsOfInterest(DebugDataStore store) { throw new UnsupportedOperationException(); }
	private void updateTargetedEntity() { throw new UnsupportedOperationException(); }
	public BrainDebugRenderer() {}
}
