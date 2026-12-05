package net.minecraft.datafixer.fix;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.DataFix;
import com.mojang.datafixers.OpticFinder;
import com.mojang.datafixers.TypeRewriteRule;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.Type;
import com.mojang.serialization.Dynamic;
import net.minecraft.datafixer.FixUtil;
import net.minecraft.datafixer.TypeReferences;
import net.minecraft.datafixer.schema.IdentifierNormalizingSchema;
import java.util.Optional;

public class BoatSplitFix extends DataFix {
	public BoatSplitFix(Schema outputSchema) { throw new UnsupportedOperationException(); }
	private static boolean isBoat(String id) { throw new UnsupportedOperationException(); }
	private static boolean isChestBoat(String id) { throw new UnsupportedOperationException(); }
	private static boolean isBoatOrChestBoat(String id) { throw new UnsupportedOperationException(); }
	private static String getNewBoatIdFromOldType(String woodType) { throw new UnsupportedOperationException(); }
	private static String getNewChestBoatIdFromOldType(String woodType) { throw new UnsupportedOperationException(); }
	public TypeRewriteRule makeRule() { throw new UnsupportedOperationException(); }
	public BoatSplitFix() {}
}
