package net.minecraft.datafixer.fix;

import com.mojang.datafixers.*;
import com.mojang.datafixers.DSL.TypeReference;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.Type;
import org.apache.commons.lang3.tuple.Pair;
import com.mojang.serialization.Dynamic;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import net.minecraft.datafixer.TypeReferences;
import net.minecraft.datafixer.schema.IdentifierNormalizingSchema;
import java.util.Optional;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Stream;

public class StatusEffectFix extends DataFix {
	private static Int2ObjectMap<String> OLD_TO_NEW_IDS;
	private static Set<String> POTION_ITEM_IDS;
	public StatusEffectFix(Schema outputSchema) { throw new UnsupportedOperationException(); }
	private static <T>Optional<Dynamic<T>> updateId(Dynamic<T> dynamic, String idKey) { throw new UnsupportedOperationException(); }
	private static <T>Dynamic<T> renameKeyAndUpdateId(Dynamic<T> dynamic, String oldKey, Dynamic<T> dynamic2, String newKey) { throw new UnsupportedOperationException(); }
	private static <T>Dynamic<T> renameKeyAndUpdateId(Dynamic<T> dynamic, String oldKey, String newKey) { throw new UnsupportedOperationException(); }
	private static <T>Dynamic<T> fixEffect(Dynamic<T> effectDynamic) { throw new UnsupportedOperationException(); }
	private static <T>Dynamic<T> fixEffectList(Dynamic<T> dynamic, String oldEffectListKey, String newEffectListKey) { throw new UnsupportedOperationException(); }
	private static <T>Dynamic<T> fixSuspiciousStewEffect(Dynamic<T> effectDynamicIn, Dynamic<T> effectDynamicOut) { throw new UnsupportedOperationException(); }
	private static <T>Dynamic<T> fixSuspiciousStewEffect(Dynamic<T> effectDynamic) { throw new UnsupportedOperationException(); }
	private Typed<?> fixEntityEffects(Typed<?> entityTyped, TypeReference entityTypeReference, String entityId, Function<Dynamic<?>, Dynamic<?>> effectsFixer) { throw new UnsupportedOperationException(); }
	private TypeRewriteRule makeBlockEntitiesRule() { throw new UnsupportedOperationException(); }
	private static <T>Dynamic<T> fixStewEffectsKey(Dynamic<T> dynamic) { throw new UnsupportedOperationException(); }
	private static <T>Dynamic<T> fixCustomPotionEffectsKey(Dynamic<T> dynamic) { throw new UnsupportedOperationException(); }
	private static <T>Dynamic<T> fixEffectsKey(Dynamic<T> dynamic) { throw new UnsupportedOperationException(); }
	private static Dynamic<?> fixActiveEffectsKey(Dynamic<?> dynamic) { throw new UnsupportedOperationException(); }
	private TypeRewriteRule makeEntitiesRule() { throw new UnsupportedOperationException(); }
	private TypeRewriteRule makePlayersRule() { throw new UnsupportedOperationException(); }
	private static <T>Dynamic<T> fixSuspiciousStewEffects(Dynamic<T> tagTyped) { throw new UnsupportedOperationException(); }
	private TypeRewriteRule makeItemStacksRule() { throw new UnsupportedOperationException(); }
	protected TypeRewriteRule makeRule() { throw new UnsupportedOperationException(); }
	private static Int2ObjectMap<String> buildOldToNewIdsMap() { throw new UnsupportedOperationException(); }
	public StatusEffectFix() {}
}
