package net.minecraft.world.attribute.timeline;

import net.minecraft.util.math.Interpolator;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class TrackEvaluator<T> {
	private Optional<Integer> period;
	private Interpolator<T> interpolator;
	private List<Segment<T>> segments;
	public TrackEvaluator(Track<T> track, Optional<Integer> period, Interpolator<T> interpolator) { throw new UnsupportedOperationException(); }
	private static <T>List<Segment<T>> convertToSegments(Track<T> track, Optional<Integer> period) { throw new UnsupportedOperationException(); }
	private static <T>void addSegmentsOfKeyframes(Track<T> track, List<Keyframe<T>> keyframes, List<Segment<T>> segmentsOut) { throw new UnsupportedOperationException(); }
	public T get(long time) { throw new UnsupportedOperationException(); }
	private Segment<T> getSegmentForTime(long time) { throw new UnsupportedOperationException(); }
	private long periodize(long time) { throw new UnsupportedOperationException(); }
	record Segment<T>(EasingType easing, T fromValue, int fromTicks, T toValue, int toTicks) {
	}
	public TrackEvaluator() {}
}
