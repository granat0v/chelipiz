package net.minecraft.client.world;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import org.jspecify.annotations.Nullable;
import java.util.function.Function;

public class DataCache<C, D> {
	private Function<C, D> dataFunction;
	private C context;
	private D data;
	public DataCache(Function<C, D> dataFunction) { throw new UnsupportedOperationException(); }
	public D compute(C context) { throw new UnsupportedOperationException(); }
	public void clean() { throw new UnsupportedOperationException(); }
	public interface CacheContext<C> {
		void registerForCleaning(DataCache<C, ?> dataCache);
	}
	public DataCache() {}
}
