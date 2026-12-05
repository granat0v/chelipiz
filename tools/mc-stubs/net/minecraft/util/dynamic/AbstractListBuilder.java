package net.minecraft.util.dynamic;

import com.mojang.serialization.DataResult;
import com.mojang.serialization.DynamicOps;
import com.mojang.serialization.Lifecycle;
import com.mojang.serialization.ListBuilder;
import java.util.function.UnaryOperator;

abstract class AbstractListBuilder<T, B> implements ListBuilder<T> {
	private DynamicOps<T> ops;
	protected DataResult<B> builder;
	public AbstractListBuilder(DynamicOps<T> ops) { throw new UnsupportedOperationException(); }
	public DynamicOps<T> ops() { throw new UnsupportedOperationException(); }
	protected abstract B initBuilder();
	protected abstract B add(B builder, T value);
	protected abstract DataResult<T> build(B builder, T prefix);
	public ListBuilder<T> add(T value) { throw new UnsupportedOperationException(); }
	public ListBuilder<T> add(DataResult<T> value) { throw new UnsupportedOperationException(); }
	public ListBuilder<T> withErrorsFrom(DataResult<?> result) { throw new UnsupportedOperationException(); }
	public ListBuilder<T> mapError(UnaryOperator<String> onError) { throw new UnsupportedOperationException(); }
	public DataResult<T> build(T prefix) { throw new UnsupportedOperationException(); }
	public AbstractListBuilder() {}
}
