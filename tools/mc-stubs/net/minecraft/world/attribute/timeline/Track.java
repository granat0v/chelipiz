package net.minecraft.world.attribute.timeline;

import com.google.common.collect.Comparators;
import com.google.common.collect.ImmutableList;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.math.Interpolator;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public record Track<T>(List<Keyframe<T>> keyframes, EasingType easingType) {
	public static <T>MapCodec<Track<T>> createCodec(Codec<T> valueCodec) { throw new UnsupportedOperationException(); }
	static <T>DataResult<List<Keyframe<T>>> validateKeyframes(List<Keyframe<T>> keyframes) { throw new UnsupportedOperationException(); }
	public static DataResult<Track<?>> validateKeyframesInPeriod(Track<?> track, int period) { throw new UnsupportedOperationException(); }
	public TrackEvaluator<T> createEvaluator(Optional<Integer> period, Interpolator<T> interpolator) { throw new UnsupportedOperationException(); }
	public static class Builder<T> {
		private ImmutableList.Builder<Keyframe<T>> keyframes;
		private EasingType easingType;
		public Track.Builder<T> keyframe(int ticks, T value) { throw new UnsupportedOperationException(); }
		public Track.Builder<T> easingType(EasingType easingType) { throw new UnsupportedOperationException(); }
		public Track<T> build() { throw new UnsupportedOperationException(); }
	}
}
