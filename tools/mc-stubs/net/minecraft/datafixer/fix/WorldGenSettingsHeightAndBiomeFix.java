package net.minecraft.datafixer.fix;

import com.google.common.collect.ImmutableMap;
import com.mojang.datafixers.DSL;
import com.mojang.datafixers.DataFix;
import com.mojang.datafixers.OpticFinder;
import com.mojang.datafixers.TypeRewriteRule;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.Type;
import com.mojang.serialization.Dynamic;
import com.mojang.serialization.OptionalDynamic;
import net.minecraft.datafixer.TypeReferences;
import net.minecraft.util.Util;
import org.apache.commons.lang3.mutable.MutableBoolean;
import java.util.stream.Stream;

public class WorldGenSettingsHeightAndBiomeFix extends DataFix {
	private static String NAME;
	public static String HAS_INCREASED_HEIGHT_ALREADY_KEY;
	public WorldGenSettingsHeightAndBiomeFix(Schema outputSchema) { throw new UnsupportedOperationException(); }
	protected TypeRewriteRule makeRule() { throw new UnsupportedOperationException(); }
	private static Dynamic<?> fillWithAir(Dynamic<?> dynamic) { throw new UnsupportedOperationException(); }
	public WorldGenSettingsHeightAndBiomeFix() {}
}
