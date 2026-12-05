package net.minecraft.datafixer.fix;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.Typed;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.serialization.Dynamic;
import net.minecraft.datafixer.TypeReferences;
import net.minecraft.datafixer.schema.IdentifierNormalizingSchema;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;

public class EntityPaintingMotiveFix extends ChoiceFix {
	private static Map<String, String> RENAMED_MOTIVES;
	public EntityPaintingMotiveFix(Schema outputSchema, boolean changesType) { throw new UnsupportedOperationException(); }
	protected Typed<?> transform(Typed<?> inputTyped) { throw new UnsupportedOperationException(); }
	private Dynamic<?> renameMotive(Dynamic<?> painting) { throw new UnsupportedOperationException(); }
	public EntityPaintingMotiveFix() {}
}
