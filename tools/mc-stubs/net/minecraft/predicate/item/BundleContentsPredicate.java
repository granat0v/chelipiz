package net.minecraft.predicate.item;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.component.ComponentType;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.BundleContentsComponent;
import net.minecraft.item.ItemStack;
import net.minecraft.predicate.collection.CollectionPredicate;
import net.minecraft.predicate.component.ComponentSubPredicate;
import java.util.Optional;

public record BundleContentsPredicate(Optional<CollectionPredicate<ItemStack, ItemPredicate>> items) implements ComponentSubPredicate<BundleContentsComponent> {
	public static Codec<BundleContentsPredicate> CODEC;
	public ComponentType<BundleContentsComponent> getComponentType() { throw new UnsupportedOperationException(); }
	public boolean test(BundleContentsComponent component) { throw new UnsupportedOperationException(); }
}
