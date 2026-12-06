package net.minecraft.datafixer.fix;

import com.mojang.datafixers.*;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.Type;
import com.mojang.datafixers.types.templates.TaggedChoice.TaggedChoiceType;
import org.apache.commons.lang3.tuple.Pair;
import com.mojang.serialization.Dynamic;
import net.minecraft.datafixer.TypeReferences;
import net.minecraft.util.Util;
import java.util.Map;
import java.util.Optional;

public class BannerCustomNameToItemNameFix extends DataFix {
	private static String OMINOUS_BANNER_TRANSLATION_KEY;
	public BannerCustomNameToItemNameFix(Schema outputSchema) { throw new UnsupportedOperationException(); }
	public TypeRewriteRule makeRule() { throw new UnsupportedOperationException(); }
	private Typed<?> fix(Typed<?> typed, OpticFinder<Pair<String, String>> textComponentFinder, OpticFinder<String> customNameFinder) { throw new UnsupportedOperationException(); }
	public BannerCustomNameToItemNameFix() {}
}
