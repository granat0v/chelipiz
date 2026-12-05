package net.minecraft.client.render.entity.animation;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.ModelPart;
import net.minecraft.entity.AnimationState;
import net.minecraft.util.math.MathHelper;
import org.joml.Vector3f;
import java.util.ArrayList;
import java.util.List;
import java.util.Map.Entry;
import java.util.function.Function;

public class Animation {
	private AnimationDefinition definition;
	private List<Animation.TransformationEntry> entries;
	public Animation(AnimationDefinition definition, List<Animation.TransformationEntry> entries) { throw new UnsupportedOperationException(); }
	static Animation of(ModelPart root, AnimationDefinition definition) { throw new UnsupportedOperationException(); }
	public void applyStatic() { throw new UnsupportedOperationException(); }
	public void applyWalking(float limbSwingProgress, float limbSwingAmplitude, float speedFactor, float amplitudeScale) { throw new UnsupportedOperationException(); }
	public void apply(AnimationState animationState, float age) { throw new UnsupportedOperationException(); }
	public void apply(AnimationState animationState, float age, float speedMultiplier) { throw new UnsupportedOperationException(); }
	public void apply(long timeInMilliseconds, float scale) { throw new UnsupportedOperationException(); }
	private float getRunningSeconds(long timeInMilliseconds) { throw new UnsupportedOperationException(); }
	record TransformationEntry(ModelPart part, Transformation.Target target, Keyframe keyframes) {
		public void apply(float runningSeconds, float scale, Vector3f scratch) { throw new UnsupportedOperationException(); }
	}
	public Animation() {}
}
