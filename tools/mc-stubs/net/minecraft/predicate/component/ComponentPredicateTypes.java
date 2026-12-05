package net.minecraft.predicate.component;

import com.mojang.serialization.Codec;
import net.minecraft.predicate.item.*;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;

public class ComponentPredicateTypes {
	public static ComponentPredicate.Type<DamagePredicate> DAMAGE;
	public static ComponentPredicate.Type<EnchantmentsPredicate.Enchantments> ENCHANTMENTS;
	public static ComponentPredicate.Type<EnchantmentsPredicate.StoredEnchantments> STORED_ENCHANTMENTS;
	public static ComponentPredicate.Type<PotionContentsPredicate> POTION_CONTENTS;
	public static ComponentPredicate.Type<CustomDataPredicate> CUSTOM_DATA;
	public static ComponentPredicate.Type<ContainerPredicate> CONTAINER;
	public static ComponentPredicate.Type<BundleContentsPredicate> BUNDLE_CONTENTS;
	public static ComponentPredicate.Type<FireworkExplosionPredicate> FIREWORK_EXPLOSION;
	public static ComponentPredicate.Type<FireworksPredicate> FIREWORKS;
	public static ComponentPredicate.Type<WritableBookContentPredicate> WRITABLE_BOOK_CONTENT;
	public static ComponentPredicate.Type<WrittenBookContentPredicate> WRITTEN_BOOK_CONTENT;
	public static ComponentPredicate.Type<AttributeModifiersPredicate> ATTRIBUTE_MODIFIERS;
	public static ComponentPredicate.Type<TrimPredicate> TRIM;
	public static ComponentPredicate.Type<JukeboxPlayablePredicate> JUKEBOX_PLAYABLE;
	private static <T extends ComponentPredicate>ComponentPredicate.Type<T> register(String id, Codec<T> codec) { throw new UnsupportedOperationException(); }
	public static ComponentPredicate.Type<?> getDefault(Registry<ComponentPredicate.Type<?>> registry) { throw new UnsupportedOperationException(); }
}
