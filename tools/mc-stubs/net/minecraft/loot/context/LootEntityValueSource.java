package net.minecraft.loot.context;

import com.mojang.serialization.Codec;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.entity.Entity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.StringIdentifiable;
import net.minecraft.util.context.ContextParameter;
import net.minecraft.util.dynamic.Codecs;
import org.jspecify.annotations.Nullable;
import java.util.function.Function;
import java.util.function.UnaryOperator;

public interface LootEntityValueSource<R> {
	public static final Codec<LootEntityValueSource<Object>> ENTITY_OR_BLOCK_ENTITY_CODEC = null;
	R get(LootContext context);
	ContextParameter<?> contextParam();
	static <U>LootEntityValueSource<U> cast(LootEntityValueSource<? extends U> source) { throw new UnsupportedOperationException(); }
	static <R>Codec<LootEntityValueSource<R>> createCodec(UnaryOperator<LootEntityValueSource.Builder<R>> factory) { throw new UnsupportedOperationException(); }
	final class Builder<R> {
		private Codecs.IdMapper<String, LootEntityValueSource<R>> idMapper;
		public Builder() { throw new UnsupportedOperationException(); }
		public <T>LootEntityValueSource.Builder<R> addAll(T[] values, Function<T, String> idGetter, Function<T, ? extends LootEntityValueSource<R>> sourceGetter) { throw new UnsupportedOperationException(); }
		public <T extends StringIdentifiable>LootEntityValueSource.Builder<R> addEnum(T[] values, Function<T, ? extends LootEntityValueSource<R>> sourceGetter) { throw new UnsupportedOperationException(); }
		public <T extends StringIdentifiable & LootEntityValueSource<? extends R>>LootEntityValueSource.Builder<R> addEntityReferences(T[] values) { throw new UnsupportedOperationException(); }
		public LootEntityValueSource.Builder<R> forEntities(Function<? super ContextParameter<? extends Entity>, ? extends LootEntityValueSource<R>> sourceFactory) { throw new UnsupportedOperationException(); }
		public LootEntityValueSource.Builder<R> forBlockEntities(Function<? super ContextParameter<? extends BlockEntity>, ? extends LootEntityValueSource<R>> sourceFactory) { throw new UnsupportedOperationException(); }
		public LootEntityValueSource.Builder<R> forItemStacks(Function<? super ContextParameter<? extends ItemStack>, ? extends LootEntityValueSource<R>> sourceFactory) { throw new UnsupportedOperationException(); }
		Codec<LootEntityValueSource<R>> getCodec() { throw new UnsupportedOperationException(); }
	}
	interface ContextBased<T> extends LootEntityValueSource<T> {
		ContextParameter<? extends T> contextParam();
		default T get(LootContext context) { throw new UnsupportedOperationException(); }
	}
	interface ContextComponentBased<T, R> extends LootEntityValueSource<R> {
		R get(T contextValue);
		ContextParameter<? extends T> contextParam();
		default R get(LootContext context) { throw new UnsupportedOperationException(); }
	}
}
