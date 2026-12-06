package net.minecraft.datafixer.fix;

import com.google.common.collect.Lists;
import com.google.common.collect.Streams;
import com.mojang.datafixers.*;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.Type;
import com.mojang.datafixers.types.templates.List.ListType;
import com.mojang.datafixers.types.templates.TaggedChoice.TaggedChoiceType;
import org.apache.commons.lang3.tuple.Pair;
import com.mojang.serialization.Dynamic;
import net.minecraft.datafixer.TypeReferences;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.HashMap;

public class BedBlockEntityFix extends DataFix {
	private static int LEGACY_BED_BLOCK_ID_SHIFTED;
	private static short DEFAULT_BED_COLOR;
	public BedBlockEntityFix(Schema schema, boolean changesType) { throw new UnsupportedOperationException(); }
	public TypeRewriteRule makeRule() { throw new UnsupportedOperationException(); }
	private <TE>TypeRewriteRule fix(Type<?> levelType, ListType<TE> blockEntitiesType) { throw new UnsupportedOperationException(); }
	public BedBlockEntityFix() {}
}
