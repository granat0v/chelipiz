package net.minecraft.entity.ai.brain;

import com.mojang.datafixers.kinds.Const;
import com.mojang.datafixers.kinds.Const.Mu;
import com.mojang.datafixers.kinds.IdF;
import com.mojang.datafixers.kinds.K1;
import com.mojang.datafixers.kinds.OptionalBox;
import com.mojang.datafixers.util.Unit;
import org.jspecify.annotations.Nullable;

public interface MemoryQuery<F, Val> {
	MemoryModuleType<Val> memory();
	MemoryModuleState getState();
	MemoryQueryResult<F, Val> toQueryResult(Brain<?> brain, java.util.Optional<Val> value);
	record Absent<V>(MemoryModuleType<V> memory) implements MemoryQuery<Mu<Unit>, V> {
		public MemoryModuleState getState() { throw new UnsupportedOperationException(); }
		public MemoryQueryResult<Mu<Unit>, V> toQueryResult(Brain<?> brain, java.util.Optional<V> value) { throw new UnsupportedOperationException(); }
	}
	record Optional<V>(MemoryModuleType<V> memory) implements MemoryQuery<OptionalBox.Mu, V> {
		public MemoryModuleState getState() { throw new UnsupportedOperationException(); }
		public MemoryQueryResult<OptionalBox.Mu, V> toQueryResult(Brain<?> brain, java.util.Optional<V> value) { throw new UnsupportedOperationException(); }
	}
	record MemoryValue<V>(MemoryModuleType<V> memory) implements MemoryQuery<IdF.Mu, V> {
		public MemoryModuleState getState() { throw new UnsupportedOperationException(); }
		public MemoryQueryResult<IdF.Mu, V> toQueryResult(Brain<?> brain, java.util.Optional<V> value) { throw new UnsupportedOperationException(); }
	}
}
