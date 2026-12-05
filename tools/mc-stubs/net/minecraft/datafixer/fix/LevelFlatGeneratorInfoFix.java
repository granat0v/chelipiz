package net.minecraft.datafixer.fix;

import com.google.common.annotations.VisibleForTesting;
import com.google.common.base.Splitter;
import com.mojang.datafixers.DSL;
import com.mojang.datafixers.DataFix;
import com.mojang.datafixers.DataFixUtils;
import com.mojang.datafixers.TypeRewriteRule;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.serialization.Dynamic;
import net.minecraft.datafixer.TypeReferences;
import org.apache.commons.lang3.math.NumberUtils;
import java.util.Iterator;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

public class LevelFlatGeneratorInfoFix extends DataFix {
	private static String GENERATOR_OPTIONS_KEY;
	static String SUPERFLAT_PRESET;
	private static Splitter SPLIT_ON_SEMICOLON;
	private static Splitter SPLIT_ON_COMMA;
	private static Splitter SPLIT_ON_LOWER_X;
	private static Splitter SPLIT_ON_ASTERISK;
	private static Splitter SPLIT_ON_COLON;
	public LevelFlatGeneratorInfoFix(Schema schema, boolean bl) { throw new UnsupportedOperationException(); }
	public TypeRewriteRule makeRule() { throw new UnsupportedOperationException(); }
	private Dynamic<?> fixGeneratorOptions(Dynamic<?> levelDynamic) { throw new UnsupportedOperationException(); }
	String fixFlatGeneratorOptions(String generatorOptions) { throw new UnsupportedOperationException(); }
	public LevelFlatGeneratorInfoFix() {}
}
