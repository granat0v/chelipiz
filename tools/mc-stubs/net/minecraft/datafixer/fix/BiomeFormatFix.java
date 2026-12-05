package net.minecraft.datafixer.fix;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.DataFix;
import com.mojang.datafixers.OpticFinder;
import com.mojang.datafixers.TypeRewriteRule;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.Type;
import com.mojang.serialization.Dynamic;
import net.minecraft.datafixer.TypeReferences;
import java.util.Arrays;
import java.util.Optional;
import java.util.stream.IntStream;

public class BiomeFormatFix extends DataFix {
	private static int LEGACY_BIOME_ARRAY_SIZE;
	private static int NEW_BIOME_ARRAY_SIZE;
	private static int VERTICAL_COPY_COUNT;
	private static int BIOME_GRID_SIZE;
	public BiomeFormatFix(Schema schema, boolean changesType) { throw new UnsupportedOperationException(); }
	protected TypeRewriteRule makeRule() { throw new UnsupportedOperationException(); }
	private Dynamic<?> convertBiomes(Dynamic<?> level) { throw new UnsupportedOperationException(); }
	public BiomeFormatFix() {}
}
