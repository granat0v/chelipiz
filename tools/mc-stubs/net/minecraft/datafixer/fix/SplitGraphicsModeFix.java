package net.minecraft.datafixer.fix;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.DataFix;
import com.mojang.datafixers.DataFixUtils;
import com.mojang.datafixers.TypeRewriteRule;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.serialization.Dynamic;
import net.minecraft.datafixer.TypeReferences;

public class SplitGraphicsModeFix extends DataFix {
	private String optionName;
	private String fastValue;
	private String fancyValue;
	private String fabulousValue;
	public SplitGraphicsModeFix(Schema schema, String optionName, String fastValue, String fancyValue, String fabulousValue) { throw new UnsupportedOperationException(); }
	public TypeRewriteRule makeRule() { throw new UnsupportedOperationException(); }
	private String getValueForMode(String graphicsMode) { throw new UnsupportedOperationException(); }
	public SplitGraphicsModeFix() {}
}
