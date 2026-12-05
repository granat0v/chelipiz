package net.minecraft.util.profiler;

public final class ProfilerTiming implements Comparable<ProfilerTiming> {
	private static int BASE_COLOR;
	private static int COLOR_MASK;
	public double parentSectionUsagePercentage;
	public double totalUsagePercentage;
	public long visitCount;
	public String name;
	public ProfilerTiming(String name, double parentUsagePercentage, double totalUsagePercentage, long visitCount) { throw new UnsupportedOperationException(); }
	public int compareTo(ProfilerTiming other) { throw new UnsupportedOperationException(); }
	public int getColor() { throw new UnsupportedOperationException(); }
	public ProfilerTiming() {}
}
