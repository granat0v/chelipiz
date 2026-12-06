package net.minecraft.datafixer.fix;

import com.google.common.collect.ImmutableMap;
import com.mojang.datafixers.DSL;
import com.mojang.datafixers.DataFix;
import com.mojang.datafixers.TypeRewriteRule;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.Type;
import org.apache.commons.lang3.tuple.Pair;
import com.mojang.serialization.Dynamic;
import net.minecraft.datafixer.TypeReferences;

public class ChunkStructuresTemplateRenameFix extends DataFix {
	private static ImmutableMap<String, Pair<String, ImmutableMap<String, String>>> STRUCTURES;
	public ChunkStructuresTemplateRenameFix(Schema schema, boolean changesType) { throw new UnsupportedOperationException(); }
	public TypeRewriteRule makeRule() { throw new UnsupportedOperationException(); }
	private Dynamic<?> fixChildren(Dynamic<?> structureFeature) { throw new UnsupportedOperationException(); }
	private Dynamic<?> fixChild(Dynamic<?> structureFeature, Dynamic<?> child) { throw new UnsupportedOperationException(); }
	public ChunkStructuresTemplateRenameFix() {}
}
