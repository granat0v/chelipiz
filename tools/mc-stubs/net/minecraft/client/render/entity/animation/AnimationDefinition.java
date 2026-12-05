package net.minecraft.client.render.entity.animation;

import com.google.common.collect.Maps;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.ModelPart;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public record AnimationDefinition(float lengthInSeconds, boolean looping, Map<String, List<Transformation>> boneAnimations) {
	public Animation createAnimation(ModelPart root) { throw new UnsupportedOperationException(); }
	public static class Builder {
		private float lengthInSeconds;
		private Map<String, List<Transformation>> transformations;
		private boolean looping;
		public static AnimationDefinition.Builder create(float lengthInSeconds) { throw new UnsupportedOperationException(); }
		public Builder(float lengthInSeconds) { throw new UnsupportedOperationException(); }
		public AnimationDefinition.Builder looping() { throw new UnsupportedOperationException(); }
		public AnimationDefinition.Builder addBoneAnimation(String name, Transformation transformation) { throw new UnsupportedOperationException(); }
		public AnimationDefinition build() { throw new UnsupportedOperationException(); }
		public Builder() {}
	}
}
