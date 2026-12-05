package net.minecraft.inventory;

import it.unimi.dsi.fastutil.ints.IntList;
import net.minecraft.loot.slot.ItemStream;
import org.jspecify.annotations.Nullable;
import java.util.List;
import java.util.Objects;

public interface StackReferenceGetter {
	StackReference getStackReference(int slot);
	default ItemStream getStackReferences(IntList slots) { throw new UnsupportedOperationException(); }
}
