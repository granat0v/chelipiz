package net.minecraft.client.particle;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.Frustum;
import net.minecraft.client.render.Submittable;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.EntityRenderManager;
import net.minecraft.client.render.entity.state.EntityRenderState;
import net.minecraft.client.render.state.CameraRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import java.util.List;

public class ItemPickupParticleRenderer extends ParticleRenderer<ItemPickupParticle> {
	public ItemPickupParticleRenderer(ParticleManager particleManager) { throw new UnsupportedOperationException(); }
	public Submittable render(Frustum frustum, Camera camera, float tickProgress) { throw new UnsupportedOperationException(); }
	record Instance(EntityRenderState itemRenderState, double xOffset, double yOffset, double zOffset) {
		public static Instance create(ItemPickupParticle particle, Camera camera, float tickProgress) { throw new UnsupportedOperationException(); }
	}
	record Result(List<Instance> instances) implements Submittable {
		public void submit(OrderedRenderCommandQueue renderQueue, CameraRenderState cameraRenderState) { throw new UnsupportedOperationException(); }
	}
	public ItemPickupParticleRenderer() {}
}
