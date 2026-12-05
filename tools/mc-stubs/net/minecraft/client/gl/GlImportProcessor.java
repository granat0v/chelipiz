package net.minecraft.client.gl;

import com.google.common.base.Strings;
import com.google.common.collect.Lists;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.util.StringHelper;
import net.minecraft.util.path.PathUtil;
import org.jspecify.annotations.Nullable;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public abstract class GlImportProcessor {
	private static String MULTI_LINE_COMMENT_PATTERN;
	private static String SINGLE_LINE_COMMENT_PATTERN;
	private static Pattern MOJ_IMPORT_PATTERN;
	private static Pattern IMPORT_VERSION_PATTERN;
	private static Pattern TRAILING_WHITESPACE_PATTERN;
	public List<String> readSource(String source) { throw new UnsupportedOperationException(); }
	public abstract String loadImport(boolean inline, String name);
	public static String addDefines(String source, Defines defines) { throw new UnsupportedOperationException(); }
	private List<String> parseImports(String source, Context context, String basePath) { throw new UnsupportedOperationException(); }
	private String extractVersion(String line, Context context) { throw new UnsupportedOperationException(); }
	private String readImport(String line, int maxVersion) { throw new UnsupportedOperationException(); }
	private static boolean isLineValid(String line, Matcher matcher) { throw new UnsupportedOperationException(); }
	private static boolean hasBogusString(String source, Matcher matcher, int searchFrom) { throw new UnsupportedOperationException(); }
	static final class Context {
		public int column;
		public int line;
	}
}
