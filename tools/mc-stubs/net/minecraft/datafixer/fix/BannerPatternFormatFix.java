package net.minecraft.datafixer.fix;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.DataFixUtils;
import com.mojang.datafixers.Typed;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.serialization.Dynamic;
import net.minecraft.datafixer.FixUtil;
import net.minecraft.datafixer.TypeReferences;
import java.util.Map;

public class BannerPatternFormatFix extends ChoiceFix {
	private static Map<String, String> OLD_TO_NEW_PATTERNS;
	public BannerPatternFormatFix(Schema outputSchema) { throw new UnsupportedOperationException(); }
	protected Typed<?> transform(Typed<?> inputTyped) { throw new UnsupportedOperationException(); }
	private static Dynamic<?> replacePatterns(Dynamic<?> dynamic) { throw new UnsupportedOperationException(); }
	private static Dynamic<?> replacePatternAndColor(Dynamic<?> dynamic) { throw new UnsupportedOperationException(); }
	public BannerPatternFormatFix() {}
}
