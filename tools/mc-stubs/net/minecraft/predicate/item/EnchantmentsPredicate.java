package net.minecraft.predicate.item;

import com.mojang.serialization.Codec;
import net.minecraft.component.ComponentType;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.ItemEnchantmentsComponent;
import net.minecraft.predicate.component.ComponentSubPredicate;
import java.util.List;
import java.util.function.Function;

public abstract class EnchantmentsPredicate implements ComponentSubPredicate<ItemEnchantmentsComponent> {
	private List<EnchantmentPredicate> enchantments;
	public EnchantmentsPredicate(List<EnchantmentPredicate> enchantments) { throw new UnsupportedOperationException(); }
	public static <T extends EnchantmentsPredicate>Codec<T> createCodec(Function<List<EnchantmentPredicate>, T> factory) { throw new UnsupportedOperationException(); }
	public static EnchantmentsPredicate.Enchantments enchantments(List<EnchantmentPredicate> enchantments) { throw new UnsupportedOperationException(); }
	public static EnchantmentsPredicate.StoredEnchantments storedEnchantments(List<EnchantmentPredicate> storedEnchantments) { throw new UnsupportedOperationException(); }
	protected List<EnchantmentPredicate> getEnchantments() { throw new UnsupportedOperationException(); }
	public boolean test(ItemEnchantmentsComponent component) { throw new UnsupportedOperationException(); }
	public static class Enchantments extends EnchantmentsPredicate {
		public static Codec<EnchantmentsPredicate.Enchantments> CODEC;
		public Enchantments(List<EnchantmentPredicate> enchantments) { throw new UnsupportedOperationException(); }
		public ComponentType<ItemEnchantmentsComponent> getComponentType() { throw new UnsupportedOperationException(); }
		public Enchantments() {}
	}
	public static class StoredEnchantments extends EnchantmentsPredicate {
		public static Codec<EnchantmentsPredicate.StoredEnchantments> CODEC;
		public StoredEnchantments(List<EnchantmentPredicate> enchantments) { throw new UnsupportedOperationException(); }
		public ComponentType<ItemEnchantmentsComponent> getComponentType() { throw new UnsupportedOperationException(); }
		public StoredEnchantments() {}
	}
	public EnchantmentsPredicate() {}
}
