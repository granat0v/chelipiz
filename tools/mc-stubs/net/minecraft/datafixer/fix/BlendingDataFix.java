package net.minecraft.datafixer.fix;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.DataFix;
import com.mojang.datafixers.TypeRewriteRule;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.Type;
import com.mojang.serialization.Dynamic;
import com.mojang.serialization.OptionalDynamic;
import net.minecraft.datafixer.TypeReferences;
import net.minecraft.datafixer.schema.IdentifierNormalizingSchema;
import net.minecraft.util.math.ChunkSectionPos;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

public class BlendingDataFix extends DataFix {
	private static Set<String> SKIP_BLENDING_STATUSES;
	private static String OVERWORLD_DIMENSION;
	private static int OVERWORLD_HEIGHT;
	private static int OVERWORLD_MIN_Y;
	private static int LEGACY_HEIGHT;
	private static int LEGACY_MIN_Y;
	private String name;
	public BlendingDataFix(Schema outputSchema) { throw new UnsupportedOperationException(); }
	protected TypeRewriteRule makeRule() { throw new UnsupportedOperationException(); }
	private static Dynamic<?> update(Dynamic<?> chunk, OptionalDynamic<?> context) { throw new UnsupportedOperationException(); }
	private static Dynamic<?> setSections(Dynamic<?> dynamic, int height, int minY) { throw new UnsupportedOperationException(); }
	public BlendingDataFix() {}
}
