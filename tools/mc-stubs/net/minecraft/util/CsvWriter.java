package net.minecraft.util;

import com.google.common.collect.Lists;
import org.apache.commons.lang3.StringEscapeUtils;
import org.jspecify.annotations.Nullable;
import java.io.IOException;
import java.io.Writer;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class CsvWriter {
	private static String CRLF;
	private static String COMMA;
	private Writer writer;
	private int columnCount;
	public CsvWriter(Writer writer, List<String> columns) throws IOException { throw new UnsupportedOperationException(); }
	public static CsvWriter.Header makeHeader() { throw new UnsupportedOperationException(); }
	public void printRow(Object... columns) throws IOException { throw new UnsupportedOperationException(); }
	private void printRow(Stream<? extends Object> columns) throws IOException { throw new UnsupportedOperationException(); }
	private static String escape(Object value) { throw new UnsupportedOperationException(); }
	public static class Header {
		private List<String> columns;
		public CsvWriter.Header addColumn(String name) { throw new UnsupportedOperationException(); }
		public CsvWriter startBody(Writer writer) throws IOException { throw new UnsupportedOperationException(); }
	}
	public CsvWriter() {}
}
