package net.minecraft.datafixer.fix;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.DataFix;
import com.mojang.datafixers.TypeRewriteRule;
import com.mojang.datafixers.schemas.Schema;
import net.minecraft.datafixer.TypeReferences;
import java.util.stream.IntStream;

public class ChunkTicketUnpackPosFix extends DataFix {
	private static long COORD_MASK;
	private static int COORD_SHIFT;
	public ChunkTicketUnpackPosFix(Schema outputSchema) { throw new UnsupportedOperationException(); }
	protected TypeRewriteRule makeRule() { throw new UnsupportedOperationException(); }
	public ChunkTicketUnpackPosFix() {}
}
