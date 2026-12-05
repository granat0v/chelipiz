package net.minecraft.block;

import net.minecraft.component.type.SuspiciousStewEffectsComponent;
import net.minecraft.item.BlockItem;
import net.minecraft.item.ItemConvertible;
import net.minecraft.registry.Registries;
import org.jspecify.annotations.Nullable;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public interface SuspiciousStewIngredient {
	SuspiciousStewEffectsComponent getStewEffects();
	static List<SuspiciousStewIngredient> getAll() { throw new UnsupportedOperationException(); }
	static SuspiciousStewIngredient of(ItemConvertible item) { throw new UnsupportedOperationException(); }
}
