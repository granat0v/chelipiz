package net.minecraft.block.pattern;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import it.unimi.dsi.fastutil.chars.CharOpenHashSet;
import it.unimi.dsi.fastutil.chars.CharSet;
import org.apache.commons.lang3.ArrayUtils;
import org.apache.commons.lang3.StringUtils;
import org.jspecify.annotations.Nullable;
import java.lang.reflect.Array;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;

public class BlockPatternBuilder {
	private List<String[]> aisles;
	private Map<Character, Predicate< CachedBlockPosition>> charMap;
	private int height;
	private int width;
	private CharSet keysMissingPredicates;
	public BlockPatternBuilder() { throw new UnsupportedOperationException(); }
	public BlockPatternBuilder aisle(String... pattern) { throw new UnsupportedOperationException(); }
	public static BlockPatternBuilder start() { throw new UnsupportedOperationException(); }
	public BlockPatternBuilder where(char key, Predicate< CachedBlockPosition> predicate) { throw new UnsupportedOperationException(); }
	public BlockPattern build() { throw new UnsupportedOperationException(); }
	private Predicate<CachedBlockPosition>[][][] bakePredicates() { throw new UnsupportedOperationException(); }
}
