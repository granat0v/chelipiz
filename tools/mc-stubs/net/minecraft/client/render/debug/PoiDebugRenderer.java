package net.minecraft.client.render.debug;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.SharedConstants;
import net.minecraft.client.render.DrawStyle;
import net.minecraft.client.render.Frustum;
import net.minecraft.util.NameGenerator;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ColorHelper;
import net.minecraft.world.debug.DebugDataStore;
import net.minecraft.world.debug.DebugSubscriptionTypes;
import net.minecraft.world.debug.data.PoiDebugData;
import net.minecraft.world.debug.gizmo.GizmoDrawing;
import java.util.ArrayList;
import java.util.List;

public class PoiDebugRenderer implements DebugRenderer.Renderer {
	private static int RENDER_DISTANCE;
	private static float TEXT_SCALE;
	private static int ORANGE_COLOR;
	private BrainDebugRenderer brainDebugRenderer;
	public PoiDebugRenderer(BrainDebugRenderer brainDebugRenderer) { throw new UnsupportedOperationException(); }
	public void render(double cameraX, double cameraY, double cameraZ, DebugDataStore store, Frustum frustum, float tickProgress) { throw new UnsupportedOperationException(); }
	private static void accentuatePoi(BlockPos blockPos) { throw new UnsupportedOperationException(); }
	private void drawGhostPoi(BlockPos blockPos, List<String> list) { throw new UnsupportedOperationException(); }
	private void drawPoiInfo(PoiDebugData poiDebugData, DebugDataStore debugDataStore) { throw new UnsupportedOperationException(); }
	private static void drawTextOverPoi(String string, PoiDebugData poiDebugData, int i, int j) { throw new UnsupportedOperationException(); }
	private List<String> getTicketHolders(PoiDebugData poiData, boolean potential, DebugDataStore store) { throw new UnsupportedOperationException(); }
	public PoiDebugRenderer() {}
}
