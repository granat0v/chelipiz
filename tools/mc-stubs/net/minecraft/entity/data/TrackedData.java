package net.minecraft.entity.data;

public record TrackedData<T>(int id, TrackedDataHandler<T> dataType) {
	public boolean equals(Object o) { throw new UnsupportedOperationException(); }
	public int hashCode() { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
}
