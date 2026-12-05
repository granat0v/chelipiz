package net.minecraft.util.crash;

import com.google.common.collect.Lists;
import net.minecraft.block.BlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkSectionPos;
import net.minecraft.world.HeightLimitView;
import org.jspecify.annotations.Nullable;
import java.util.List;
import java.util.Locale;

public class CrashReportSection {
	private static int STACK_FRAME_OFFSET;
	private static int BLOCK_COORD_MASK;
	private static int REGION_SHIFT;
	private static int CHUNK_SHIFT;
	private String title;
	private List<Element> elements;
	private StackTraceElement[] stackTrace;
	public CrashReportSection(String title) { throw new UnsupportedOperationException(); }
	public static String createPositionString(double x, double y, double z) { throw new UnsupportedOperationException(); }
	public static String createPositionString(HeightLimitView world, double x, double y, double z) { throw new UnsupportedOperationException(); }
	public static String createPositionString(HeightLimitView world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public static String createPositionString(HeightLimitView world, int x, int y, int z) { throw new UnsupportedOperationException(); }
	public CrashReportSection add(String name, CrashCallable<String> callable) { throw new UnsupportedOperationException(); }
	public CrashReportSection add(String name, Object detail) { throw new UnsupportedOperationException(); }
	public void add(String name, Throwable throwable) { throw new UnsupportedOperationException(); }
	public int initStackTrace(int ignoredCallCount) { throw new UnsupportedOperationException(); }
	public boolean shouldGenerateStackTrace(StackTraceElement prev, StackTraceElement next) { throw new UnsupportedOperationException(); }
	public void trimStackTraceEnd(int callCount) { throw new UnsupportedOperationException(); }
	public void addStackTrace(StringBuilder builder) { throw new UnsupportedOperationException(); }
	public StackTraceElement[] getStackTrace() { throw new UnsupportedOperationException(); }
	public static void addBlockInfo(CrashReportSection element, HeightLimitView world, BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	public static CrashReportSection addBlockLocation(CrashReportSection element, HeightLimitView world, BlockPos pos) { throw new UnsupportedOperationException(); }
	static class Element {
		private String name;
		private String detail;
		public Element(String name, Object detail) { throw new UnsupportedOperationException(); }
		public String getName() { throw new UnsupportedOperationException(); }
		public String getDetail() { throw new UnsupportedOperationException(); }
		public Element() {}
	}
	public CrashReportSection() {}
}
