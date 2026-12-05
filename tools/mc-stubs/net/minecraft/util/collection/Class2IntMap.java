package net.minecraft.util.collection;

import it.unimi.dsi.fastutil.objects.Object2IntMap;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import net.minecraft.util.Util;

public class Class2IntMap {
	public static int MISSING;
	private Object2IntMap<Class<?>> backingMap;
	public int get(Class<?> clazz) { throw new UnsupportedOperationException(); }
	public int getNext(Class<?> clazz) { throw new UnsupportedOperationException(); }
	public int put(Class<?> clazz) { throw new UnsupportedOperationException(); }
}
