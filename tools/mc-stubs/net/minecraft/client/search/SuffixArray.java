package net.minecraft.client.search;

import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import com.mojang.logging.LogUtils;
import it.unimi.dsi.fastutil.Arrays;
import it.unimi.dsi.fastutil.Swapper;
import it.unimi.dsi.fastutil.ints.*;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import org.slf4j.Logger;
import java.util.Collections;
import java.util.List;
import java.util.Set;

public class SuffixArray<T> {
	private static boolean PRINT_COMPARISONS;
	private static boolean PRINT_ARRAY;
	private static Logger LOGGER;
	private static int UNSET_INDEX;
	private static int SENTINEL_INDEX;
	protected List<T> objects;
	private IntList characters;
	private IntList textStarts;
	private IntList suffixIndexToObjectIndex;
	private IntList offsetInText;
	private int maxTextLength;
	public void add(T object, String text) { throw new UnsupportedOperationException(); }
	public void build() { throw new UnsupportedOperationException(); }
	private void printArray() { throw new UnsupportedOperationException(); }
	private String getDebugString(int suffixIndex) { throw new UnsupportedOperationException(); }
	private int compare(String string, int suffixIndex) { throw new UnsupportedOperationException(); }
	public List<T> findAll(String text) { throw new UnsupportedOperationException(); }
}
