package net.minecraft.datafixer.fix;

import com.google.common.collect.ImmutableMap;
import com.mojang.datafixers.*;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.Type;
import com.mojang.serialization.Dynamic;
import net.minecraft.datafixer.TypeReferences;
import org.jspecify.annotations.Nullable;
import java.util.Map;

public class RenameScoreboardDisplaySlotFix extends DataFix {
	private static Map<String, String> OLD_TO_NEW_SLOT_NAMES;
	public RenameScoreboardDisplaySlotFix(Schema outputSchema) { throw new UnsupportedOperationException(); }
	private static String getUpdatedName(String oldName) { throw new UnsupportedOperationException(); }
	protected TypeRewriteRule makeRule() { throw new UnsupportedOperationException(); }
	public RenameScoreboardDisplaySlotFix() {}
}
