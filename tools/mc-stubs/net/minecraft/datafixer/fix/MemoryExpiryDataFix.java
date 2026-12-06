package net.minecraft.datafixer.fix;

import com.google.common.collect.ImmutableMap;
import com.mojang.datafixers.DSL;
import com.mojang.datafixers.Typed;
import com.mojang.datafixers.schemas.Schema;
import org.apache.commons.lang3.tuple.Pair;
import com.mojang.serialization.Dynamic;
import net.minecraft.datafixer.TypeReferences;

public class MemoryExpiryDataFix extends ChoiceFix {
	public MemoryExpiryDataFix(Schema outputSchema, String choiceName) { throw new UnsupportedOperationException(); }
	protected Typed<?> transform(Typed<?> inputTyped) { throw new UnsupportedOperationException(); }
	public Dynamic<?> updateBrain(Dynamic<?> entityDynamic) { throw new UnsupportedOperationException(); }
	private Dynamic<?> updateMemories(Dynamic<?> brainDynamic) { throw new UnsupportedOperationException(); }
	private Dynamic<?> updateMemoryMap(Dynamic<?> memoriesDynamic) { throw new UnsupportedOperationException(); }
	private Pair<Dynamic<?>, Dynamic<?>> updateMemoryMapValues(Pair<Dynamic<?>, Dynamic<?>> memoryKv) { throw new UnsupportedOperationException(); }
	private Dynamic<?> updateMemoryMapValueEntry(Dynamic<?> memoryValue) { throw new UnsupportedOperationException(); }
	public MemoryExpiryDataFix() {}
}
