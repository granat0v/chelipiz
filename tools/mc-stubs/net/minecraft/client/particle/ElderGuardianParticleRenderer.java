package net.minecraft.client.particle;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.Model;
import net.minecraft.client.render.*;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.state.CameraRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Unit;
import net.minecraft.util.math.ColorHelper;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RotationAxis;
import java.util.List;

public class ElderGuardianParticleRenderer extends ParticleRenderer<ElderGuardianParticle> {
	public ElderGuardianParticleRenderer(ParticleManager particleManager) { throw new UnsupportedOperationException(); }
	public Submittable render(Frustum frustum, Camera camera, float tickProgress) { throw new UnsupportedOperationException(); }
	record Result(List<State> states) implements Submittable {
		public void submit(OrderedRenderCommandQueue queue, CameraRenderState cameraRenderState) { throw new UnsupportedOperationException(); }
	}
	record State(Model<Unit> model, MatrixStack matrices, RenderLayer renderLayer, int color) {
		static int FULL_BRIGHTNESS;
		private static float MODEL_SCALE;
		private static float ROTATION_START_DEGREES;
		private static float ROTATION_END_DEGREES;
		private static float TRANSLATE_Y;
		private static float TRANSLATE_Z;
		public static State create(ElderGuardianParticle particle, Camera camera, float tickProgress) { throw new UnsupportedOperationException(); }
	}
	public ElderGuardianParticleRenderer() {}
}
