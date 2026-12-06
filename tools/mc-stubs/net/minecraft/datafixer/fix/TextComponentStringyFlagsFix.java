package net.minecraft.datafixer.fix;

import com.mojang.datafixers.DataFix;
import com.mojang.datafixers.TypeRewriteRule;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.Type;
import com.mojang.datafixers.util.Either;
import org.apache.commons.lang3.tuple.Pair;
import com.mojang.serialization.Dynamic;
import net.minecraft.datafixer.TypeReferences;
import java.util.Optional;

public class TextComponentStringyFlagsFix extends DataFix {
	public TextComponentStringyFlagsFix(Schema outputSchema) { throw new UnsupportedOperationException(); }
	protected TypeRewriteRule makeRule() { throw new UnsupportedOperationException(); }
	private static <T>Dynamic<T> convertStringToBoolean(Dynamic<T> dynamic) { throw new UnsupportedOperationException(); }
	public TextComponentStringyFlagsFix() {}
}
