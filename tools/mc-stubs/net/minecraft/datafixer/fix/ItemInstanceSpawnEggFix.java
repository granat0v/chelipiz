package net.minecraft.datafixer.fix;

import com.mojang.datafixers.*;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.Type;
import org.apache.commons.lang3.tuple.Pair;
import net.minecraft.datafixer.TypeReferences;
import net.minecraft.datafixer.schema.IdentifierNormalizingSchema;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

public class ItemInstanceSpawnEggFix extends DataFix {
	private String spawnEggId;
	private static Map<String, String> ENTITY_SPAWN_EGGS;
	public ItemInstanceSpawnEggFix(Schema outputSchema, boolean changesType, String spawnEggId) { throw new UnsupportedOperationException(); }
	public TypeRewriteRule makeRule() { throw new UnsupportedOperationException(); }
	public ItemInstanceSpawnEggFix() {}
}
