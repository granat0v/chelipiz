package net.minecraft.client.render.entity.animation;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.ModelPart;
import net.minecraft.util.math.MathHelper;
import org.joml.Vector3f;
import org.joml.Vector3fc;

public record Transformation(Transformation.Target target, Keyframe... keyframes) {
	public interface Interpolation {
		Vector3f apply(Vector3f dest, float delta, Keyframe[] keyframes, int start, int end, float scale);
	}
	public static class Interpolations {
		public static Transformation.Interpolation LINEAR;
		public static Transformation.Interpolation CUBIC;
	}
	public interface Target {
		void apply(ModelPart modelPart, Vector3f vec);
	}
	public static class Targets {
		public static Transformation.Target MOVE_ORIGIN;
		public static Transformation.Target ROTATE;
		public static Transformation.Target SCALE;
	}
}
