package net.minecraft.datafixer.fix;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.Typed;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.serialization.Dynamic;
import net.minecraft.datafixer.TypeReferences;

public class RemoveGolemGossipFix extends ChoiceFix {
	public RemoveGolemGossipFix(Schema schema, boolean bl) { throw new UnsupportedOperationException(); }
	protected Typed<?> transform(Typed<?> inputTyped) { throw new UnsupportedOperationException(); }
	private static Dynamic<?> updateGossipsList(Dynamic<?> villagerData) { throw new UnsupportedOperationException(); }
	public RemoveGolemGossipFix() {}
}
