package net.minecraft.datafixer.fix;

import com.mojang.datafixers.*;
import com.mojang.datafixers.DSL.TypeReference;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.Type;
import com.mojang.serialization.Dynamic;
import net.minecraft.datafixer.FixUtil;
import net.minecraft.datafixer.TypeReferences;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

public class BlockPosFormatFix extends DataFix {
	private static List<String> PATROL_TARGET_ENTITY_IDS;
	public BlockPosFormatFix(Schema outputSchema) { throw new UnsupportedOperationException(); }
	private Typed<?> fixOldBlockPosFormat(Typed<?> typed, Map<String, String> oldToNewKey) { throw new UnsupportedOperationException(); }
	private <T>Dynamic<T> fixMapItemFrames(Dynamic<T> dynamic) { throw new UnsupportedOperationException(); }
	public TypeRewriteRule makeRule() { throw new UnsupportedOperationException(); }
	private void addEntityFixes(List<TypeRewriteRule> rules) { throw new UnsupportedOperationException(); }
	private void addBlockEntityFixes(List<TypeRewriteRule> rules) { throw new UnsupportedOperationException(); }
	private TypeRewriteRule createFixRule(TypeReference typeReference, String id, Map<String, String> oldToNewKey) { throw new UnsupportedOperationException(); }
	public BlockPosFormatFix() {}
}
