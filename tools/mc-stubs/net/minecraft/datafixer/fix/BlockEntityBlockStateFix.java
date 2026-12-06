package net.minecraft.datafixer.fix;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.OpticFinder;
import com.mojang.datafixers.Typed;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.Type;
import org.apache.commons.lang3.tuple.Pair;
import com.mojang.serialization.Dynamic;
import net.minecraft.datafixer.TypeReferences;

public class BlockEntityBlockStateFix extends ChoiceFix {
	private static int BLOCK_DATA_MASK;
	public BlockEntityBlockStateFix(Schema schema, boolean changesType) { throw new UnsupportedOperationException(); }
	protected Typed<?> transform(Typed<?> inputTyped) { throw new UnsupportedOperationException(); }
	public BlockEntityBlockStateFix() {}
}
