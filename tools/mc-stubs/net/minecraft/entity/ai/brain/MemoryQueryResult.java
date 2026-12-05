package net.minecraft.entity.ai.brain;

import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.K1;
import java.util.Optional;

public final class MemoryQueryResult<F, Value> {
	private Brain<?> brain;
	private MemoryModuleType<Value> memory;
	private App<F, Value> value;
	public MemoryQueryResult(Brain<?> brain, MemoryModuleType<Value> memory, App<F, Value> value) { throw new UnsupportedOperationException(); }
	public App<F, Value> getValue() { throw new UnsupportedOperationException(); }
	public void remember(Value value) { throw new UnsupportedOperationException(); }
	public void remember(Optional<Value> value) { throw new UnsupportedOperationException(); }
	public void remember(Value value, long expiry) { throw new UnsupportedOperationException(); }
	public void forget() { throw new UnsupportedOperationException(); }
	public MemoryQueryResult() {}
}
