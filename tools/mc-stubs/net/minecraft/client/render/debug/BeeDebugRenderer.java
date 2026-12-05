package net.minecraft.client.render.debug;

import com.google.common.collect.Lists;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.DrawStyle;
import net.minecraft.client.render.Frustum;
import net.minecraft.entity.Entity;
import net.minecraft.util.NameGenerator;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ColorHelper;
import net.minecraft.world.debug.DebugDataStore;
import net.minecraft.world.debug.DebugSubscriptionTypes;
import net.minecraft.world.debug.data.BeeDebugData;
import net.minecraft.world.debug.data.BeeHiveDebugData;
import net.minecraft.world.debug.data.GoalSelectorDebugData;
import net.minecraft.world.debug.gizmo.GizmoDrawing;
import org.jspecify.annotations.Nullable;
import java.util.*;
import java.util.stream.Collectors;

public class BeeDebugRenderer implements DebugRenderer.Renderer {
	private static boolean SHOW_BEE_INFO;
	private static boolean SHOW_HIVE_INFO;
	private static boolean SHOW_FLOWER_INFO;
	private static boolean SHOW_TRAVEL_TICKS;
	private static boolean SHOW_GOALS;
	private static boolean SHOW_HIVE_BEES;
	private static boolean SHOW_BLACKLISTED_HIVES;
	private static boolean SHOW_GHOST_HIVES;
	private static boolean SHOW_HIVE_OCCUPANTS;
	private static boolean SHOW_HONEY_LEVEL;
	private static boolean SHOW_HIVE_TYPE;
	private static boolean SHOW_FLOWERS_MAP;
	private static int HIVE_RANGE;
	private static int BEE_RANGE;
	private static int TARGET_ENTITY_RANGE;
	private static float DEFAULT_DRAWN_STRING_SIZE;
	private static int ORANGE;
	private static int GRAY;
	private static int PINK;
	private MinecraftClient client;
	private UUID targetedEntity;
	public BeeDebugRenderer(MinecraftClient client) { throw new UnsupportedOperationException(); }
	public void render(double cameraX, double cameraY, double cameraZ, DebugDataStore store, Frustum frustum, float tickProgress) { throw new UnsupportedOperationException(); }
	private void render(DebugDataStore store) { throw new UnsupportedOperationException(); }
	private Map<BlockPos, Set<UUID>> getBlacklistingBees(DebugDataStore dataStore) { throw new UnsupportedOperationException(); }
	private void drawFlowers(DebugDataStore store) { throw new UnsupportedOperationException(); }
	private static String toString(Collection<UUID> bees) { throw new UnsupportedOperationException(); }
	private static void drawHive(BlockPos hivePos) { throw new UnsupportedOperationException(); }
	private void drawHiveBees(BlockPos hivePos, List<String> names) { throw new UnsupportedOperationException(); }
	private void drawHiveInfo(BlockPos blockPos, BeeHiveDebugData debugData, Collection<UUID> blacklist, DebugDataStore store) { throw new UnsupportedOperationException(); }
	private void drawBee(Entity bee, BeeDebugData debugData, GoalSelectorDebugData goalSelectorDebugData) { throw new UnsupportedOperationException(); }
	private static void drawString(String string, BlockPos blockPos, int yOffset, int color) { throw new UnsupportedOperationException(); }
	private Camera getCameraPos() { throw new UnsupportedOperationException(); }
	private String getPositionString(Entity bee, BlockPos pos) { throw new UnsupportedOperationException(); }
	private boolean isTargeted(Entity bee) { throw new UnsupportedOperationException(); }
	private Collection<UUID> getBeesForHive(BlockPos pos, DebugDataStore dataStore) { throw new UnsupportedOperationException(); }
	private Map<BlockPos, List<String>> getBeesByHive(DebugDataStore dataStore) { throw new UnsupportedOperationException(); }
	private void updateTargetedEntity() { throw new UnsupportedOperationException(); }
	public BeeDebugRenderer() {}
}
