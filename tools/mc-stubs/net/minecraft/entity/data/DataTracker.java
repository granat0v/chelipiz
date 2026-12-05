package net.minecraft.entity.data;

import com.mojang.logging.LogUtils;
import io.netty.handler.codec.DecoderException;
import io.netty.handler.codec.EncoderException;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.util.collection.Class2IntMap;
import org.apache.commons.lang3.ObjectUtils;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Objects;

public class DataTracker {
	private static Logger LOGGER;
	private static int MAX_DATA_VALUE_ID;
	static Class2IntMap CLASS_TO_LAST_ID;
	private DataTracked trackedEntity;
	private DataTracker.Entry<?>[] entries;
	private boolean dirty;
	public DataTracker(DataTracked trackedEntity, DataTracker.Entry<?>[] entries) { throw new UnsupportedOperationException(); }
	public static <T>TrackedData<T> registerData(Class<? extends DataTracked> entityClass, TrackedDataHandler<T> dataHandler) { throw new UnsupportedOperationException(); }
	private <T>DataTracker.Entry<T> getEntry(TrackedData<T> key) { throw new UnsupportedOperationException(); }
	public <T>T get(TrackedData<T> data) { throw new UnsupportedOperationException(); }
	public <T>void set(TrackedData<T> key, T value) { throw new UnsupportedOperationException(); }
	public <T>void set(TrackedData<T> key, T value, boolean force) { throw new UnsupportedOperationException(); }
	public boolean isDirty() { throw new UnsupportedOperationException(); }
	public List<DataTracker.SerializedEntry<?>> getDirtyEntries() { throw new UnsupportedOperationException(); }
	public List<DataTracker.SerializedEntry<?>> getChangedEntries() { throw new UnsupportedOperationException(); }
	public void writeUpdatedEntries(List<DataTracker.SerializedEntry<?>> entries) { throw new UnsupportedOperationException(); }
	private <T>void copyToFrom(DataTracker.Entry<T> to, DataTracker.SerializedEntry<?> from) { throw new UnsupportedOperationException(); }
	public static class Builder {
		private DataTracked entity;
		private DataTracker.Entry<?>[] entries;
		public Builder(DataTracked entity) { throw new UnsupportedOperationException(); }
		public <T>DataTracker.Builder add(TrackedData<T> data, T value) { throw new UnsupportedOperationException(); }
		public DataTracker build() { throw new UnsupportedOperationException(); }
		public Builder() {}
	}
	public static class Entry<T> {
		public TrackedData<T> data;
		public T value;
		private T initialValue;
		private boolean dirty;
		public Entry(TrackedData<T> data, T value) { throw new UnsupportedOperationException(); }
		public TrackedData<T> getData() { throw new UnsupportedOperationException(); }
		public void set(T value) { throw new UnsupportedOperationException(); }
		public T get() { throw new UnsupportedOperationException(); }
		public boolean isDirty() { throw new UnsupportedOperationException(); }
		public void setDirty(boolean dirty) { throw new UnsupportedOperationException(); }
		public boolean isUnchanged() { throw new UnsupportedOperationException(); }
		public DataTracker.SerializedEntry<T> toSerialized() { throw new UnsupportedOperationException(); }
		public Entry() {}
	}
	public record SerializedEntry<T>(int id, TrackedDataHandler<T> handler, T value) {
		public static <T>DataTracker.SerializedEntry<T> of(TrackedData<T> data, T value) { throw new UnsupportedOperationException(); }
		public void write(RegistryByteBuf buf) { throw new UnsupportedOperationException(); }
		public static DataTracker.SerializedEntry<?> fromBuf(RegistryByteBuf buf, int id) { throw new UnsupportedOperationException(); }
		private static <T>DataTracker.SerializedEntry<T> fromBuf(RegistryByteBuf buf, int id, TrackedDataHandler<T> handler) { throw new UnsupportedOperationException(); }
	}
	public DataTracker() {}
}
