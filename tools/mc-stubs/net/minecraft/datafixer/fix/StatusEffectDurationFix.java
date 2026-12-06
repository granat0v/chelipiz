package net.minecraft.datafixer.fix;

import com.mojang.datafixers.*;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.Type;
import org.apache.commons.lang3.tuple.Pair;
import com.mojang.serialization.Dynamic;
import net.minecraft.datafixer.TypeReferences;
import net.minecraft.datafixer.schema.IdentifierNormalizingSchema;
import java.util.Optional;
import java.util.Set;

public class StatusEffectDurationFix extends DataFix {
	private static Set<String> POTION_ITEM_IDS;
	public StatusEffectDurationFix(Schema outputSchema) { throw new UnsupportedOperationException(); }
	protected TypeRewriteRule makeRule() { throw new UnsupportedOperationException(); }
	private Dynamic<?> fixPotionEffect(Dynamic<?> effectDynamic) { throw new UnsupportedOperationException(); }
	private Dynamic<?> fixPotionEffects(Dynamic<?> effectsDynamic) { throw new UnsupportedOperationException(); }
	private Dynamic<?> fixEntityStatusEffects(Dynamic<?> entityDynamic) { throw new UnsupportedOperationException(); }
	public StatusEffectDurationFix() {}
}
