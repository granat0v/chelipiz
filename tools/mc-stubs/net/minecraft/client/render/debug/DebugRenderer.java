package net.minecraft.client.render.debug;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.SharedConstants;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.hud.debug.DebugHudEntries;
import net.minecraft.client.render.Frustum;
import net.minecraft.entity.Entity;
import net.minecraft.entity.projectile.ProjectileUtil;
import net.minecraft.predicate.entity.EntityPredicates;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.LightType;
import net.minecraft.world.debug.DebugDataStore;
import org.jspecify.annotations.Nullable;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class DebugRenderer {
	private List<DebugRenderer.Renderer> renderers;
	private long currentVersion;
	public DebugRenderer() { throw new UnsupportedOperationException(); }
	public void initRenderers() { throw new UnsupportedOperationException(); }
	public void render(Frustum frustum, double cameraX, double cameraY, double cameraZ, float tickProgress) { throw new UnsupportedOperationException(); }
	public static Optional<Entity> getTargetedEntity(Entity entity, int maxDistance) { throw new UnsupportedOperationException(); }
	private static Vec3d hueToRgb(float hue) { throw new UnsupportedOperationException(); }
	private static Vec3d shiftHue(float r, float g, float b, float dHue) { throw new UnsupportedOperationException(); }
	public interface Renderer {
		void render(double cameraX, double cameraY, double cameraZ, DebugDataStore store, Frustum frustum, float tickProgress);
	}
}
