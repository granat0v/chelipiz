package net.minecraft.client.realms.util;

import com.google.common.annotations.VisibleForTesting;
import com.google.common.collect.Lists;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import org.jspecify.annotations.Nullable;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

public class TextRenderingUtils {
	public TextRenderingUtils() { throw new UnsupportedOperationException(); }
	protected static List<String> lineBreak(String text) { throw new UnsupportedOperationException(); }
	public static List<TextRenderingUtils.Line> decompose(String text, TextRenderingUtils.LineSegment... links) { throw new UnsupportedOperationException(); }
	private static List<TextRenderingUtils.Line> decompose(String text, List<TextRenderingUtils.LineSegment> links) { throw new UnsupportedOperationException(); }
	private static List<TextRenderingUtils.Line> insertLinks(List<String> lines, List<TextRenderingUtils.LineSegment> links) { throw new UnsupportedOperationException(); }
	public static List<String> split(String line, String delimiter) { throw new UnsupportedOperationException(); }
	public static class Line {
		public List<TextRenderingUtils.LineSegment> segments;
		public Line(TextRenderingUtils.LineSegment... segments) { throw new UnsupportedOperationException(); }
		public Line(List<TextRenderingUtils.LineSegment> segments) { throw new UnsupportedOperationException(); }
		public boolean equals(Object o) { throw new UnsupportedOperationException(); }
		public int hashCode() { throw new UnsupportedOperationException(); }
		public String toString() { throw new UnsupportedOperationException(); }
		public Line() {}
	}
	public static class LineSegment {
		private String fullText;
		private String linkTitle;
		private String linkUrl;
		public LineSegment(String fullText) { throw new UnsupportedOperationException(); }
		public LineSegment(String fullText, String linkTitle, String linkUrl) { throw new UnsupportedOperationException(); }
		public boolean equals(Object o) { throw new UnsupportedOperationException(); }
		public int hashCode() { throw new UnsupportedOperationException(); }
		public String toString() { throw new UnsupportedOperationException(); }
		public String renderedText() { throw new UnsupportedOperationException(); }
		public boolean isLink() { throw new UnsupportedOperationException(); }
		public String getLinkUrl() { throw new UnsupportedOperationException(); }
		public static TextRenderingUtils.LineSegment link(String linkTitle, String linkUrl) { throw new UnsupportedOperationException(); }
		protected static TextRenderingUtils.LineSegment text(String fullText) { throw new UnsupportedOperationException(); }
		public LineSegment() {}
	}
}
