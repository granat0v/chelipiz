package net.minecraft.datafixer.fix;

import com.google.common.collect.ImmutableMap;
import com.mojang.datafixers.DSL;
import com.mojang.datafixers.DataFixUtils;
import com.mojang.datafixers.Typed;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.serialization.Dynamic;
import net.minecraft.datafixer.TypeReferences;
import java.util.Map;

public class VillagerProfessionFix extends ChoiceFix {
	public VillagerProfessionFix(Schema outputSchema, String entity) { throw new UnsupportedOperationException(); }
	protected Typed<?> transform(Typed<?> inputTyped) { throw new UnsupportedOperationException(); }
	private static String convertProfessionId(int professionId, int careerId) { throw new UnsupportedOperationException(); }
	public VillagerProfessionFix() {}
}
