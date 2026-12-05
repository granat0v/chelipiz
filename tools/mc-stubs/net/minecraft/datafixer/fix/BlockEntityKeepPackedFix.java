package net.minecraft.datafixer.fix;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.Typed;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.serialization.Dynamic;
import net.minecraft.datafixer.TypeReferences;

public class BlockEntityKeepPackedFix extends ChoiceFix {
	public BlockEntityKeepPackedFix(Schema schema, boolean changesType) { throw new UnsupportedOperationException(); }
	private static Dynamic<?> keepPacked(Dynamic<?> dynamic) { throw new UnsupportedOperationException(); }
	protected Typed<?> transform(Typed<?> inputTyped) { throw new UnsupportedOperationException(); }
	public BlockEntityKeepPackedFix() {}
}
