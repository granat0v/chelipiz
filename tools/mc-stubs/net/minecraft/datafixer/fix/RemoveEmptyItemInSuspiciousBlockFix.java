package net.minecraft.datafixer.fix;

import com.mojang.datafixers.schemas.Schema;
import com.mojang.serialization.Dynamic;
import net.minecraft.datafixer.TypeReferences;
import net.minecraft.datafixer.schema.IdentifierNormalizingSchema;
import java.util.Optional;

public class RemoveEmptyItemInSuspiciousBlockFix extends ChoiceWriteReadFix {
	public RemoveEmptyItemInSuspiciousBlockFix(Schema outputSchema) { throw new UnsupportedOperationException(); }
	protected <T>Dynamic<T> transform(Dynamic<T> data) { throw new UnsupportedOperationException(); }
	private static boolean shouldRemoveItem(Dynamic<?> dynamic) { throw new UnsupportedOperationException(); }
	public RemoveEmptyItemInSuspiciousBlockFix() {}
}
